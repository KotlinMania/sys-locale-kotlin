package io.github.kotlinmania.syslocale.android

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAvailable
import io.github.kotlinmania.syslocale.internal.wasmSyslocaleAndroidSystemPropertyGet

internal actual fun systemPropertyGet(
    name: ConstPtr,
    value: MutPtr,
): Int =
    if (sysLocaleNapiAvailable) {
        wasmSyslocaleAndroidSystemPropertyGet(name.rawAddress.toString(), value.rawAddress.toString())
    } else {
        0
    }
