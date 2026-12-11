@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.windowssys

import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAddon

internal actual fun getUserPreferredUILanguages(
    dwflags: UInt,
    pulnumlanguages: MutPtr,
    pwszlanguagesbuffer: Pwstr,
    pcchlanguagesbuffer: MutPtr,
): Bool =
    if (sysLocaleNapiAddon != null) {
        sysLocaleNapiAddon.syslocaleWindowsGetUserPreferredUILanguages(
            dwflags.toInt(),
            pulnumlanguages.rawAddress.toString(),
            pwszlanguagesbuffer.rawAddress.toString(),
            pcchlanguagesbuffer.rawAddress.toString(),
        ) as Int
    } else {
        0
    }

internal actual fun getUserDefaultLocaleName(
    lpLocaleName: Pwstr,
    cchLocaleName: Int,
): Int =
    if (sysLocaleNapiAddon != null) {
        sysLocaleNapiAddon.syslocaleWindowsGetUserDefaultLocaleName(
            lpLocaleName.rawAddress.toString(),
            cchLocaleName,
        ) as Int
    } else {
        0
    }
