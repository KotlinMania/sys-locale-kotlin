package io.github.kotlinmania.syslocale.unix

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

internal actual fun sysLocaleHostKind(): Int = 0

internal actual fun unixGetenv(name: ConstPtr): ConstPtr = ConstPtr(0L)
