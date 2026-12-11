// port-lint: source android.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.android

import io.github.kotlinmania.libc.unix.linuxlike.android.PROP_VALUE_MAX
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.str.converts.fromUtf8

internal expect fun systemPropertyGet(
    name: ConstPtr,
    value: MutPtr,
): Int

internal fun getProperty(name: List<UByte>): String? {
    if (name.isEmpty()) {
        return null
    }
    val nameLen = name.size.toLong()
    val maxValLen = PROP_VALUE_MAX.toLong()
    val nameAddr = kmAllocZeroed(nameLen, 1L)
    if (nameAddr == 0L) {
        return null
    }
    val valueAddr = kmAllocZeroed(maxValLen, 1L)
    if (valueAddr == 0L) {
        kmDealloc(nameAddr, nameLen, 1L)
        return null
    }
    try {
        for (i in name.indices) {
            PrimitiveLayouts.U8.writeNative(nameAddr + i.toLong(), name[i])
        }
        // `name` is valid to read from and `value` is valid to write to.
        val len = systemPropertyGet(ConstPtr(nameAddr), MutPtr(valueAddr))
        if (len <= 0 || len > PROP_VALUE_MAX) {
            return null
        }
        // Remove excess bytes and the NUL terminator.
        val bytes = ArrayList<UByte>(len)
        for (i in 0 until len) {
            bytes.add(PrimitiveLayouts.U8.readNative(valueAddr + i.toLong()))
        }
        return when (val decoded = fromUtf8(bytes)) {
            is Result.Ok -> decoded.okValue()
            is Result.Err -> null
        }
    } finally {
        kmDealloc(valueAddr, maxValLen, 1L)
        kmDealloc(nameAddr, nameLen, 1L)
    }
}

internal val LOCALE_KEY: List<UByte> =
    "persist.sys.locale\u0000".encodeToByteArray().map { it.toUByte() }

internal val PRODUCT_LOCALE_KEY: List<UByte> =
    "ro.product.locale\u0000".encodeToByteArray().map { it.toUByte() }

internal val PRODUCT_LANGUAGE_KEY: List<UByte> =
    "ro.product.locale.language\u0000".encodeToByteArray().map { it.toUByte() }

internal val PRODUCT_REGION_KEY: List<UByte> =
    "ro.product.locale.region\u0000".encodeToByteArray().map { it.toUByte() }

// Android 4.0 and below
internal val LANG_KEY: List<UByte> =
    "persist.sys.language\u0000".encodeToByteArray().map { it.toUByte() }

internal val COUNTRY_KEY: List<UByte> =
    "persist.sys.country\u0000".encodeToByteArray().map { it.toUByte() }

internal val LOCALEVAR_KEY: List<UByte> =
    "persist.sys.localevar\u0000".encodeToByteArray().map { it.toUByte() }

// Ported from https://android.googlesource.com/platform/frameworks/base/+/refs/heads/master/core/jni/AndroidRuntime.cpp#431
internal fun readLocale(): String? {
    val locale = getProperty(LOCALE_KEY)
    if (locale != null) {
        return locale
    }

    // Android 4.0 and below
    val language = getProperty(LANG_KEY)
    if (language != null) {
        // Adapted best effort from the original AndroidRuntime implementation.
        val country = getProperty(COUNTRY_KEY)
        if (country != null) {
            return "$language-$country"
        }
        val variant = getProperty(LOCALEVAR_KEY)
        if (variant != null) {
            return "$language-$variant"
        }
        return language
    }

    val productLocale = getProperty(PRODUCT_LOCALE_KEY)
    if (productLocale != null) {
        return productLocale
    }

    val productLanguage = getProperty(PRODUCT_LANGUAGE_KEY)
    val productRegion = getProperty(PRODUCT_REGION_KEY)
    return if (productLanguage != null && productRegion != null) {
        "$productLanguage-$productRegion"
    } else {
        null
    }
}

internal fun get(): Iterator<String> = listOfNotNull(readLocale()).iterator()
