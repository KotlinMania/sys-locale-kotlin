@file:OptIn(ExperimentalForeignApi::class)

package io.github.kotlinmania.syslocale.unix

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.syslocale.cinterop.syslocaleHostKind
import io.github.kotlinmania.syslocale.cinterop.syslocaleUnixGetenv
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal actual fun sysLocaleHostKind(): Int = syslocaleHostKind()

internal actual fun unixGetenv(name: ConstPtr): ConstPtr =
    ConstPtr(syslocaleUnixGetenv(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
