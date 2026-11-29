@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.apple

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.cinterop.syslocaleAppleCFArrayGetCount
import io.github.kotlinmania.syslocale.cinterop.syslocaleAppleCFArrayGetValueAtIndex
import io.github.kotlinmania.syslocale.cinterop.syslocaleAppleCFLocaleCopyPreferredLanguages
import io.github.kotlinmania.syslocale.cinterop.syslocaleAppleCFRelease
import io.github.kotlinmania.syslocale.cinterop.syslocaleAppleCFStringGetBytes
import io.github.kotlinmania.syslocale.cinterop.syslocaleAppleCFStringGetCString
import io.github.kotlinmania.syslocale.cinterop.syslocaleAppleCFStringGetLength
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal actual fun cFArrayGetCount(theArray: CFArrayRef): CFIndex =
    syslocaleAppleCFArrayGetCount(theArray.rawAddress.toCPointer<ByteVar>())

internal actual fun cFArrayGetValueAtIndex(
    theArray: CFArrayRef,
    idx: CFIndex,
): ConstPtr =
    ConstPtr(
        syslocaleAppleCFArrayGetValueAtIndex(theArray.rawAddress.toCPointer<ByteVar>(), idx)?.toLong() ?: 0L,
    )

internal actual fun cFStringGetLength(theString: CFStringRef): CFIndex =
    syslocaleAppleCFStringGetLength(theString.rawAddress.toCPointer<ByteVar>())

internal actual fun cFStringGetBytes(
    theString: CFStringRef,
    range: CFRange,
    encoding: CFStringEncoding,
    lossByte: UByte,
    isExternalRepresentation: Boolean,
    buffer: MutPtr,
    maxBufLen: CFIndex,
    usedBufLen: MutPtr,
): CFIndex =
    syslocaleAppleCFStringGetBytes(
        theString.rawAddress.toCPointer<ByteVar>(),
        range.location,
        range.length,
        encoding,
        lossByte,
        isExternalRepresentation,
        buffer.rawAddress.toCPointer<ByteVar>(),
        maxBufLen,
        usedBufLen.rawAddress.toCPointer<ByteVar>(),
    )

internal actual fun cFStringGetCString(
    theString: CFStringRef,
    buffer: MutPtr,
    bufferSize: CFIndex,
    encoding: CFStringEncoding,
): Boolean =
    syslocaleAppleCFStringGetCString(
        theString.rawAddress.toCPointer<ByteVar>(),
        buffer.rawAddress.toCPointer<ByteVar>(),
        bufferSize,
        encoding,
    )

internal actual fun cFRelease(cf: CFTypeRef) {
    syslocaleAppleCFRelease(cf.rawAddress.toCPointer<ByteVar>())
}

internal actual fun cFLocaleCopyPreferredLanguages(): CFArrayRef =
    ConstPtr(syslocaleAppleCFLocaleCopyPreferredLanguages()?.toLong() ?: 0L)
