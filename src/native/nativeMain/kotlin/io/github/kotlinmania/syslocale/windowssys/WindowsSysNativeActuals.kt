@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.windowssys

import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.cinterop.syslocaleWindowsGetUserDefaultLocaleName
import io.github.kotlinmania.syslocale.cinterop.syslocaleWindowsGetUserPreferredUILanguages
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal actual fun getUserPreferredUILanguages(
    dwflags: UInt,
    pulnumlanguages: MutPtr,
    pwszlanguagesbuffer: Pwstr,
    pcchlanguagesbuffer: MutPtr,
): Bool =
    syslocaleWindowsGetUserPreferredUILanguages(
        dwflags,
        pulnumlanguages.rawAddress.toCPointer<ByteVar>(),
        pwszlanguagesbuffer.rawAddress.toCPointer<ByteVar>(),
        pcchlanguagesbuffer.rawAddress.toCPointer<ByteVar>(),
    )

internal actual fun getUserDefaultLocaleName(
    lpLocaleName: Pwstr,
    cchLocaleName: Int,
): Int =
    syslocaleWindowsGetUserDefaultLocaleName(
        lpLocaleName.rawAddress.toCPointer<ByteVar>(),
        cchLocaleName,
    )
