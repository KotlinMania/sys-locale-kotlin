package io.github.kotlinmania.syslocale.android

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

internal actual fun systemPropertyGet(
    name: ConstPtr,
    value: MutPtr,
): Int = 0
