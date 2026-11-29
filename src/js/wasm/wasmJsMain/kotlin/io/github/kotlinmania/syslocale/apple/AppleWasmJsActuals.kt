@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.apple

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAvailable
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAppleCFArrayGetCount
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAppleCFArrayGetValueAtIndex
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAppleCFLocaleCopyPreferredLanguages
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAppleCFRelease
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAppleCFStringGetBytes
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAppleCFStringGetCString
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAppleCFStringGetLength

internal actual fun cFArrayGetCount(theArray: CFArrayRef): CFIndex =
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleAppleCFArrayGetCount(theArray.rawAddress.toString()).toLong()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

internal actual fun cFArrayGetValueAtIndex(
    theArray: CFArrayRef,
    idx: CFIndex,
): ConstPtr =
    if (sysLocaleNapiAvailable) {
        ConstPtr(
            wasmSyslocaleAppleCFArrayGetValueAtIndex(
                theArray.rawAddress.toString(),
                idx.toString(),
            ).toLong(),
        )
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

internal actual fun cFStringGetLength(theString: CFStringRef): CFIndex =
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleAppleCFStringGetLength(theString.rawAddress.toString()).toLong()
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
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleAppleCFStringGetBytes(
            theString.rawAddress.toString(),
            range.location.toString(),
            range.length.toString(),
            encoding.toInt(),
            lossByte.toInt(),
            isExternalRepresentation.toInt(),
            buffer.rawAddress.toString(),
            maxBufLen.toString(),
            usedBufLen.rawAddress.toString(),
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
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleAppleCFStringGetCString(
            theString.rawAddress.toString(),
            buffer.rawAddress.toString(),
            bufferSize.toString(),
            encoding.toInt(),
        ).toUByte()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }

internal actual fun cFRelease(cf: CFTypeRef) {
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleAppleCFRelease(cf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

internal actual fun cFLocaleCopyPreferredLanguages(): CFArrayRef =
    if (sysLocaleNapiAvailable) {
        ConstPtr(wasmSyslocaleAppleCFLocaleCopyPreferredLanguages().toLong())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
