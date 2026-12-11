// port-lint: source apple.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.apple

import io.github.kotlinmania.rustlang.core.ffi.CVoid
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.str.converts.fromUtf8

internal typealias CFIndex = Long

internal typealias Boolean = UByte

internal typealias CFStringEncoding = UInt

internal const val K_CF_STRING_ENCODING_UTF8: CFStringEncoding = 0x08000100u

internal class CFRange(
    internal var location: CFIndex,
    internal var length: CFIndex,
) {
    internal fun clone(): CFRange = CFRange(location, length)

    internal companion object {
        internal fun typeLayout(): TypeLayout<CFRange> =
            object : TypeLayout<CFRange> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L

                override fun readNative(addr: Long): CFRange =
                    CFRange(
                        PrimitiveLayouts.I64.readNative(addr),
                        PrimitiveLayouts.I64.readNative(addr + 8L),
                    )

                override fun writeNative(
                    addr: Long,
                    value: CFRange,
                ) {
                    PrimitiveLayouts.I64.writeNative(addr, value.location)
                    PrimitiveLayouts.I64.writeNative(addr + 8L, value.length)
                }

                override fun readBytes(
                    buf: ByteArray,
                    offset: Int,
                ): CFRange =
                    CFRange(
                        PrimitiveLayouts.I64.readBytes(buf, offset),
                        PrimitiveLayouts.I64.readBytes(buf, offset + 8),
                    )

                override fun writeBytes(
                    buf: ByteArray,
                    offset: Int,
                    value: CFRange,
                ) {
                    PrimitiveLayouts.I64.writeBytes(buf, offset, value.location)
                    PrimitiveLayouts.I64.writeBytes(buf, offset + 8, value.length)
                }
            }
    }
}

internal typealias CFTypeRef = ConstPtr

internal class OpaqueCFArray(
    internal var value: CVoid,
)

internal typealias CFArrayRef = ConstPtr

internal class OpaqueCFString(
    internal var value: CVoid,
)

internal typealias CFStringRef = ConstPtr

// CoreFoundation definitions used directly so this crate stays independent of larger wrapper crates.
internal expect fun cFArrayGetCount(theArray: CFArrayRef): CFIndex

internal expect fun cFArrayGetValueAtIndex(
    theArray: CFArrayRef,
    idx: CFIndex,
): ConstPtr

internal expect fun cFStringGetLength(theString: CFStringRef): CFIndex

internal expect fun cFStringGetBytes(
    theString: CFStringRef,
    range: CFRange,
    encoding: CFStringEncoding,
    lossByte: UByte,
    isExternalRepresentation: Boolean,
    buffer: MutPtr,
    maxBufLen: CFIndex,
    usedBufLen: MutPtr,
): CFIndex

internal expect fun cFStringGetCString(
    theString: CFStringRef,
    buffer: MutPtr,
    bufferSize: CFIndex,
    encoding: CFStringEncoding,
): Boolean

internal expect fun cFRelease(cf: CFTypeRef)

internal expect fun cFLocaleCopyPreferredLanguages(): CFArrayRef

internal fun get(): Iterator<String> {
    val preferredLangs = getLanguages() ?: return emptyList<String>().iterator()
    val (langs, numLangs) = preferredLangs
    val collected = ArrayList<String>(numLangs.toInt().coerceAtLeast(0))
    langs.use { array ->
        var idx = 0L
        // 0 to N-1 inclusive
        while (idx < numLangs) {
            // The current index has been checked that it is still within bounds of the array.
            // We do not retain the strings because we have total ownership of the backing array.
            val rawValue = cFArrayGetValueAtIndex(array.value, idx)
            idx += 1L
            if (rawValue.isNull()) {
                continue
            }
            val locale: CFStringRef = rawValue.cast()

            // `locale` is a valid CFString pointer because the array contains valid entries.
            val strLen = cFStringGetLength(locale)
            val range = CFRange(location = 0L, length = strLen)

            val capacityLocal = AddressableLocal(0L, PrimitiveLayouts.I64)
            val capacity by capacityLocal
            // Passing NULL and 0 is correct for the buffer to query the encoded UTF-8 byte length.
            cFStringGetBytes(
                locale,
                range,
                K_CF_STRING_ENCODING_UTF8,
                0u,
                0u,
                MutPtr(0L),
                0L,
                capacityLocal.asMutPtr(),
            )

            // Guard against a zero-sized allocation, if that were to somehow occur.
            if (capacity <= 0L) {
                continue
            }

            // This is the number of UTF-8 bytes written to the buffer, not the codepoint count.
            val bufAddr = kmAllocZeroed(capacity, 1L)
            if (bufAddr == 0L) {
                continue
            }
            try {
                val outLenLocal = AddressableLocal(0L, PrimitiveLayouts.I64)
                val outLen by outLenLocal
                cFStringGetBytes(
                    locale,
                    range,
                    K_CF_STRING_ENCODING_UTF8,
                    0u,
                    0u,
                    MutPtr(bufAddr),
                    capacity,
                    outLenLocal.asMutPtr(),
                )

                // Sanity check that both calls to CFStringGetBytes were consistent.
                check(outLen <= capacity)

                if (outLen > 0L) {
                    val lenInt = outLen.toInt()
                    val bytes = ArrayList<UByte>(lenInt)
                    for (offset in 0 until lenInt) {
                        bytes.add(PrimitiveLayouts.U8.readNative(bufAddr + offset.toLong()))
                    }
                    when (val decoded = fromUtf8(bytes)) {
                        is Result.Ok -> collected.add(decoded.okValue())
                        is Result.Err -> {}
                    }
                }
            } finally {
                kmDealloc(bufAddr, capacity, 1L)
            }
        }
    }
    return collected.iterator()
}

internal fun getLanguages(): Pair<CFArray, CFIndex>? {
    // This function is safe to call and has no invariants. Any value inside the array is owned by us.
    val langs = cFLocaleCopyPreferredLanguages()
    return if (!langs.isNull()) {
        val wrapped = CFArray(langs)
        val count = cFArrayGetCount(wrapped.value)
        if (count != 0L) {
            Pair(wrapped, count)
        } else {
            wrapped.close()
            null
        }
    } else {
        null
    }
}

internal class CFArray(
    internal val value: CFArrayRef,
) : AutoCloseable {
    private var released: kotlin.Boolean = false

    override fun close() {
        drop()
    }

    internal fun drop() {
        if (!released) {
            released = true
            cFRelease(value.cast())
        }
    }

    internal companion object {
        internal fun typeLayout(): TypeLayout<CFArray> =
            object : TypeLayout<CFArray> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L

                override fun readNative(addr: Long): CFArray =
                    CFArray(PrimitiveLayouts.constPtrLayout(64).readNative(addr))

                override fun writeNative(
                    addr: Long,
                    value: CFArray,
                ) {
                    PrimitiveLayouts.constPtrLayout(64).writeNative(addr, value.value)
                }

                override fun readBytes(
                    buf: ByteArray,
                    offset: Int,
                ): CFArray = CFArray(PrimitiveLayouts.constPtrLayout(64).readBytes(buf, offset))

                override fun writeBytes(
                    buf: ByteArray,
                    offset: Int,
                    value: CFArray,
                ) {
                    PrimitiveLayouts.constPtrLayout(64).writeBytes(buf, offset, value.value)
                }
            }
    }
}
