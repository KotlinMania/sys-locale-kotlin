// port-lint: source windows.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.windows

import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.windowssys.LOCALE_NAME_MAX_LENGTH
import io.github.kotlinmania.syslocale.windowssys.MUI_LANGUAGE_NAME
import io.github.kotlinmania.syslocale.windowssys.TRUE
import io.github.kotlinmania.syslocale.windowssys.getUserDefaultLocaleName
import io.github.kotlinmania.syslocale.windowssys.getUserPreferredUILanguages

internal fun get(): Iterator<String> {
    val numLanguagesLocal = AddressableLocal(0u, PrimitiveLayouts.U32)
    var numLanguages by numLanguagesLocal
    val bufferLengthLocal = AddressableLocal(0u, PrimitiveLayouts.U32)
    var bufferLength by bufferLengthLocal

    // Calling this with null buffer retrieves the required UTF-16 code-unit buffer length.
    val initialSuccess =
        getUserPreferredUILanguages(
            MUI_LANGUAGE_NAME,
            numLanguagesLocal.asMutPtr(),
            MutPtr(0L),
            bufferLengthLocal.asMutPtr(),
        ) == TRUE

    val result = ArrayList<String>()
    if (initialSuccess && bufferLength > 0u) {
        val codeUnitCount = bufferLength.toInt()
        val allocBytes = codeUnitCount.toLong() * 2L
        val bufferAddr = kmAllocZeroed(allocBytes, 2L)
        if (bufferAddr != 0L) {
            try {
                // Now that we have an appropriate buffer, query the preferred UI language names.
                val secondSuccess =
                    getUserPreferredUILanguages(
                        MUI_LANGUAGE_NAME,
                        numLanguagesLocal.asMutPtr(),
                        MutPtr(bufferAddr),
                        bufferLengthLocal.asMutPtr(),
                    ) == TRUE
                if (secondSuccess) {
                    // The buffer contains UTF-16 names split by NUL (0), ending with double NUL (0, 0).
                    val writtenUnits = bufferLength.toInt().coerceAtMost(codeUnitCount)
                    var segmentStart = 0
                    for (idx in 0 until writtenUnits) {
                        val unit = PrimitiveLayouts.U16.readNative(bufferAddr + idx.toLong() * 2L)
                        if (unit == 0u.toUShort()) {
                            if (idx > segmentStart) {
                                decodeUtf16Segment(bufferAddr, segmentStart, idx)?.let { locale ->
                                    if (locale.isNotEmpty()) {
                                        result.add(locale)
                                    }
                                }
                            }
                            segmentStart = idx + 1
                        }
                    }
                }
            } finally {
                kmDealloc(bufferAddr, allocBytes, 2L)
            }
        }
    }

    if (result.isEmpty()) {
        val fallbackBytes = LOCALE_NAME_MAX_LENGTH.toLong() * 2L
        val fallbackAddr = kmAllocZeroed(fallbackBytes, 2L)
        if (fallbackAddr != 0L) {
            try {
                val written = getUserDefaultLocaleName(MutPtr(fallbackAddr), LOCALE_NAME_MAX_LENGTH)
                if (written > 1) {
                    val charCount = (written - 1).coerceAtMost(LOCALE_NAME_MAX_LENGTH - 1)
                    decodeUtf16Segment(fallbackAddr, 0, charCount)?.let { locale ->
                        if (locale.isNotEmpty()) {
                            result.add(locale)
                        }
                    }
                }
            } finally {
                kmDealloc(fallbackAddr, fallbackBytes, 2L)
            }
        }
    }

    return result.iterator()
}

private fun decodeUtf16Segment(
    baseAddr: Long,
    startIndex: Int,
    endExclusive: Int,
): String? {
    val len = endExclusive - startIndex
    if (len <= 0) {
        return null
    }
    val chars = CharArray(len)
    var i = 0
    while (i < len) {
        val unit = PrimitiveLayouts.U16.readNative(baseAddr + (startIndex + i).toLong() * 2L).toInt()
        if (unit in 0xD800..0xDBFF) {
            if (i + 1 >= len) {
                return null
            }
            val low = PrimitiveLayouts.U16.readNative(baseAddr + (startIndex + i + 1).toLong() * 2L).toInt()
            if (low !in 0xDC00..0xDFFF) {
                return null
            }
            chars[i] = unit.toChar()
            chars[i + 1] = low.toChar()
            i += 2
        } else if (unit in 0xDC00..0xDFFF) {
            return null
        } else {
            chars[i] = unit.toChar()
            i += 1
        }
    }
    return chars.concatToString()
}
