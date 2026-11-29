@file:OptIn(ExperimentalForeignApi::class)

package io.github.kotlinmania.syslocale.android

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.syslocale.cinterop.syslocaleAndroidSystemPropertyGet
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal actual fun systemPropertyGet(
    name: ConstPtr,
    value: MutPtr,
): Int =
    syslocaleAndroidSystemPropertyGet(
        name.rawAddress.toCPointer<ByteVar>(),
        value.rawAddress.toCPointer<ByteVar>(),
    )
