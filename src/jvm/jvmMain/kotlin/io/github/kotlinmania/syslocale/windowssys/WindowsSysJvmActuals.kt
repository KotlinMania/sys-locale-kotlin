@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.windowssys

import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.SysLocaleJniBridge

internal actual fun getUserPreferredUILanguages(
    dwflags: UInt,
    pulnumlanguages: MutPtr,
    pwszlanguagesbuffer: Pwstr,
    pcchlanguagesbuffer: MutPtr,
): Bool =
    SysLocaleJniBridge.syslocaleWindowsGetUserPreferredUILanguages(
        dwflags.toInt(),
        pulnumlanguages.rawAddress,
        pwszlanguagesbuffer.rawAddress,
        pcchlanguagesbuffer.rawAddress,
    )

internal actual fun getUserDefaultLocaleName(
    lpLocaleName: Pwstr,
    cchLocaleName: Int,
): Int = SysLocaleJniBridge.syslocaleWindowsGetUserDefaultLocaleName(lpLocaleName.rawAddress, cchLocaleName)
