@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.apple

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

internal actual fun cFArrayGetCount(theArray: CFArrayRef): CFIndex = 0L

internal actual fun cFArrayGetValueAtIndex(
    theArray: CFArrayRef,
    idx: CFIndex,
): ConstPtr = ConstPtr(0L)

internal actual fun cFStringGetLength(theString: CFStringRef): CFIndex = 0L

internal actual fun cFStringGetBytes(
    theString: CFStringRef,
    range: CFRange,
    encoding: CFStringEncoding,
    lossByte: UByte,
    isExternalRepresentation: Boolean,
    buffer: MutPtr,
    maxBufLen: CFIndex,
    usedBufLen: MutPtr,
): CFIndex = 0L

internal actual fun cFStringGetCString(
    theString: CFStringRef,
    buffer: MutPtr,
    bufferSize: CFIndex,
    encoding: CFStringEncoding,
): Boolean = 0u

internal actual fun cFRelease(cf: CFTypeRef) = Unit

internal actual fun cFLocaleCopyPreferredLanguages(): CFArrayRef = ConstPtr(0L)
