package io.github.kotlinmania.syslocale.unix

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.syslocale.internal.isKmCoreNapiActive
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAddon

internal actual fun sysLocaleHostKind(): Int =
    if (sysLocaleNapiAddon != null && isKmCoreNapiActive()) {
        sysLocaleNapiAddon.syslocaleHostKind() as Int
    } else {
        5
    }

internal actual fun unixGetenv(name: ConstPtr): ConstPtr =
    if (sysLocaleNapiAddon != null && isKmCoreNapiActive()) {
        ConstPtr((sysLocaleNapiAddon.syslocaleUnixGetenv(name.rawAddress.toString()) as String).toLong())
    } else {
        ConstPtr(0L)
    }
