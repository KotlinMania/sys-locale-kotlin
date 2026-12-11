@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.apple

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.SysLocaleJniBridge

internal actual fun cFArrayGetCount(theArray: CFArrayRef): CFIndex =
    SysLocaleJniBridge.syslocaleAppleCFArrayGetCount(theArray.rawAddress)

internal actual fun cFArrayGetValueAtIndex(
    theArray: CFArrayRef,
    idx: CFIndex,
): ConstPtr = ConstPtr(SysLocaleJniBridge.syslocaleAppleCFArrayGetValueAtIndex(theArray.rawAddress, idx))

internal actual fun cFStringGetLength(theString: CFStringRef): CFIndex =
    SysLocaleJniBridge.syslocaleAppleCFStringGetLength(theString.rawAddress)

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
    SysLocaleJniBridge.syslocaleAppleCFStringGetBytes(
        theString.rawAddress,
        range.location,
        range.length,
        encoding.toInt(),
        lossByte.toByte(),
        isExternalRepresentation.toByte(),
        buffer.rawAddress,
        maxBufLen,
        usedBufLen.rawAddress,
    )

internal actual fun cFStringGetCString(
    theString: CFStringRef,
    buffer: MutPtr,
    bufferSize: CFIndex,
    encoding: CFStringEncoding,
): Boolean =
    SysLocaleJniBridge
        .syslocaleAppleCFStringGetCString(
            theString.rawAddress,
            buffer.rawAddress,
            bufferSize,
            encoding.toInt(),
        ).toUByte()

internal actual fun cFRelease(cf: CFTypeRef) {
    SysLocaleJniBridge.syslocaleAppleCFRelease(cf.rawAddress)
}

internal actual fun cFLocaleCopyPreferredLanguages(): CFArrayRef =
    ConstPtr(SysLocaleJniBridge.syslocaleAppleCFLocaleCopyPreferredLanguages())
