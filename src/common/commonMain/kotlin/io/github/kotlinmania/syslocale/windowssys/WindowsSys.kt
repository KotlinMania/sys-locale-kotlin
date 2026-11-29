// port-lint: source windows_sys.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.windowssys

import io.github.kotlinmania.rustlang.core.ptr.MutPtr

internal expect fun getUserPreferredUILanguages(
    dwflags: UInt,
    pulnumlanguages: MutPtr,
    pwszlanguagesbuffer: Pwstr,
    pcchlanguagesbuffer: MutPtr,
): Bool

internal expect fun getUserDefaultLocaleName(
    lpLocaleName: Pwstr,
    cchLocaleName: Int,
): Int

internal typealias Bool = Int

internal const val MUI_LANGUAGE_NAME: UInt = 8u

internal const val LOCALE_NAME_MAX_LENGTH: Int = 85

internal typealias Pwstr = MutPtr

internal const val TRUE: Bool = 1
