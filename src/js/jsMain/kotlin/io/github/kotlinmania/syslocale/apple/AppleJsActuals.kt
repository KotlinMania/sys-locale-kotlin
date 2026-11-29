@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.apple

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAddon

internal actual fun cFArrayGetCount(theArray: CFArrayRef): CFIndex =
    if (sysLocaleNapiAddon != null) {
        (sysLocaleNapiAddon.syslocaleAppleCFArrayGetCount(theArray.rawAddress.toString()) as String).toLong()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

internal actual fun cFArrayGetValueAtIndex(
    theArray: CFArrayRef,
    idx: CFIndex,
): ConstPtr =
    if (sysLocaleNapiAddon != null) {
        ConstPtr(
            (
                sysLocaleNapiAddon.syslocaleAppleCFArrayGetValueAtIndex(
                    theArray.rawAddress.toString(),
                    idx.toString(),
                ) as String
            ).toLong(),
        )
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

internal actual fun cFStringGetLength(theString: CFStringRef): CFIndex =
    if (sysLocaleNapiAddon != null) {
        (sysLocaleNapiAddon.syslocaleAppleCFStringGetLength(theString.rawAddress.toString()) as String).toLong()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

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
    if (sysLocaleNapiAddon != null) {
        (
            sysLocaleNapiAddon.syslocaleAppleCFStringGetBytes(
                theString.rawAddress.toString(),
                range.location.toString(),
                range.length.toString(),
                encoding.toInt(),
                lossByte.toInt(),
                isExternalRepresentation.toInt(),
                buffer.rawAddress.toString(),
                maxBufLen.toString(),
                usedBufLen.rawAddress.toString(),
            ) as String
        ).toLong()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

internal actual fun cFStringGetCString(
    theString: CFStringRef,
    buffer: MutPtr,
    bufferSize: CFIndex,
    encoding: CFStringEncoding,
): Boolean =
    if (sysLocaleNapiAddon != null) {
        (
            sysLocaleNapiAddon.syslocaleAppleCFStringGetCString(
                theString.rawAddress.toString(),
                buffer.rawAddress.toString(),
                bufferSize.toString(),
                encoding.toInt(),
            ) as Int
        ).toUByte()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

internal actual fun cFRelease(cf: CFTypeRef) {
    if (sysLocaleNapiAddon != null) {
        sysLocaleNapiAddon.syslocaleAppleCFRelease(cf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

internal actual fun cFLocaleCopyPreferredLanguages(): CFArrayRef =
    if (sysLocaleNapiAddon != null) {
        ConstPtr(
            (sysLocaleNapiAddon.syslocaleAppleCFLocaleCopyPreferredLanguages() as String).toLong(),
        )
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
