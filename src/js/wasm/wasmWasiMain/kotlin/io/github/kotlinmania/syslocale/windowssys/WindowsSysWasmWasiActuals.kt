@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.windowssys

import io.github.kotlinmania.rustlang.core.ptr.MutPtr

internal actual fun getUserPreferredUILanguages(
    dwflags: UInt,
    pulnumlanguages: MutPtr,
    pwszlanguagesbuffer: Pwstr,
    pcchlanguagesbuffer: MutPtr,
): Bool = 0

internal actual fun getUserDefaultLocaleName(
    lpLocaleName: Pwstr,
    cchLocaleName: Int,
): Int = 0
