@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.windowssys

import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAvailable
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleWindowsGetUserDefaultLocaleName
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleWindowsGetUserPreferredUILanguages

internal actual fun getUserPreferredUILanguages(
    dwflags: UInt,
    pulnumlanguages: MutPtr,
    pwszlanguagesbuffer: Pwstr,
    pcchlanguagesbuffer: MutPtr,
): Bool =
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleWindowsGetUserPreferredUILanguages(
            dwflags.toInt(),
            pulnumlanguages.rawAddress.toString(),
            pwszlanguagesbuffer.rawAddress.toString(),
            pcchlanguagesbuffer.rawAddress.toString(),
        )
    } else {
        0
    }

internal actual fun getUserDefaultLocaleName(
    lpLocaleName: Pwstr,
    cchLocaleName: Int,
): Int =
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleWindowsGetUserDefaultLocaleName(lpLocaleName.rawAddress.toString(), cchLocaleName)
    } else {
        0
    }
