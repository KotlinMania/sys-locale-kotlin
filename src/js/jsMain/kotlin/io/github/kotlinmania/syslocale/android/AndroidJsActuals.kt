package io.github.kotlinmania.syslocale.android

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.internal.sysLocaleNapiAddon

internal actual fun systemPropertyGet(
    name: ConstPtr,
    value: MutPtr,
): Int =
    if (sysLocaleNapiAddon != null) {
        sysLocaleNapiAddon.syslocaleAndroidSystemPropertyGet(
            name.rawAddress.toString(),
            value.rawAddress.toString(),
        ) as Int
    } else {
        0
    }
