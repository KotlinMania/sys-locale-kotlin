package io.github.kotlinmania.syslocale.android

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.SysLocaleJniBridge

internal actual fun systemPropertyGet(
    name: ConstPtr,
    value: MutPtr,
): Int = SysLocaleJniBridge.syslocaleAndroidSystemPropertyGet(name.rawAddress, value.rawAddress)
