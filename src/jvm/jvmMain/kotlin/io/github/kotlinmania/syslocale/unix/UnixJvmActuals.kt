package io.github.kotlinmania.syslocale.unix

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.syslocale.internal.SysLocaleJniBridge

internal actual fun sysLocaleHostKind(): Int = SysLocaleJniBridge.syslocaleHostKind()

internal actual fun unixGetenv(name: ConstPtr): ConstPtr =
    ConstPtr(SysLocaleJniBridge.syslocaleUnixGetenv(name.rawAddress))
