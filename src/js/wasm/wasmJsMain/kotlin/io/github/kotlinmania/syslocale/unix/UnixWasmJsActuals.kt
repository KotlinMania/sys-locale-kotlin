package io.github.kotlinmania.syslocale.unix

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAvailable
import io.github.kotlinmania.syslocale.internal.wasmIsKmCoreNapiActive
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleHostKind
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleUnixGetenv

internal actual fun sysLocaleHostKind(): Int =
    if (sysLocaleNapiAvailable && wasmIsKmCoreNapiActive()) {
        wasmSyslocaleHostKind()
    } else {
        5
    }

internal actual fun unixGetenv(name: ConstPtr): ConstPtr =
    if (sysLocaleNapiAvailable && wasmIsKmCoreNapiActive()) {
        ConstPtr(wasmSyslocaleUnixGetenv(name.rawAddress.toString()).toLong())
    } else {
        ConstPtr(0L)
    }
