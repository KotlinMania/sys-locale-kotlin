// port-lint: source unix.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.syslocale.unix

import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.result.Result

internal const val LANGUAGE: String = "LANGUAGE"

internal const val LC_ALL: String = "LC_ALL"

internal const val LC_MESSAGES: String = "LC_MESSAGES"

internal const val LANG: String = "LANG"

internal expect fun sysLocaleHostKind(): Int

internal expect fun unixGetenv(name: ConstPtr): ConstPtr

/**
 * Environment variable access abstraction to allow testing without
 * mutating environment variables.
 *
 * Use [StdEnv] to query the process environment.
 */
internal interface EnvAccess {
    /**
     * Queries the environment variable identified by [key].
     */
    fun get(key: String): String?
}

/**
 * Proxy to the process environment via native `getenv`.
 */
internal object StdEnv : EnvAccess {
    override fun get(key: String): String? {
        if (key.isEmpty() || key.indexOf('\u0000') >= 0) {
            return null
        }
        val utf8 = key.encodeToByteArray()
        val allocLen = (utf8.size + 1).toLong()
        val rawAddr = kmAllocZeroed(allocLen, 1L)
        if (rawAddr == 0L) {
            return null
        }
        try {
            for (i in utf8.indices) {
                PrimitiveLayouts.U8.writeNative(rawAddr + i.toLong(), utf8[i].toUByte())
            }
            PrimitiveLayouts.U8.writeNative(rawAddr + utf8.size.toLong(), 0u)
            val valPtr = unixGetenv(ConstPtr(rawAddr))
            if (valPtr.isNull()) {
                return null
            }
            return when (val decoded = CStr.fromPtr(valPtr).toStr()) {
                is Result.Ok -> decoded.okValue()
                is Result.Err -> null
            }
        } finally {
            kmDealloc(rawAddr, allocLen, 1L)
        }
    }
}

internal fun get(): Iterator<String> = get(StdEnv)

/**
 * Retrieves a list of unique locales by checking specific environment variables
 * in a predefined order: `LANGUAGE`, `LC_ALL`, `LC_MESSAGES`, and `LANG`.
 *
 * The function first checks the `LANGUAGE` environment variable, which can contain
 * one or more locales separated by a colon (`:`). It then splits these values,
 * converts them from POSIX locale format to [BCP 47](https://www.ietf.org/rfc/bcp/bcp47.html)
 * format, and adds them to the list of locales if they are not already included.
 *
 * Next, the function checks the `LC_ALL`, `LC_MESSAGES`, and `LANG` environment
 * variables. Each of these variables contains a single locale. If a locale is found,
 * and it is not empty, it is converted to BCP 47 format and added to the list if
 * it is not already included.
 *
 * For more information check this issue: https://github.com/1Password/sys-locale/issues/14.
 *
 * The function ensures that locales are returned in the order of precedence
 * and without duplicates. The final list of locales is returned as an iterator.
 *
 * # Returns
 *
 * An iterator over the unique locales found in the environment variables.
 *
 * # Environment Variables Checked
 *
 * 1. `LANGUAGE` - Can contain multiple locales, each separated by a colon (`:`), highest priority.
 * 2. `LC_ALL` - Contains a single locale, high priority.
 * 3. `LC_MESSAGES` - Contains a single locale, medium priority.
 * 4. `LANG` - Contains a single locale, low priority.
 *
 * # Example
 *
 * ```kotlin
 * val locales = get(env).asSequence().toList()
 * for (locale in locales) {
 *     println("User preferred locale: $locale")
 * }
 * ```
 */
internal fun get(env: EnvAccess): Iterator<String> {
    val locales = ArrayList<String>()

    // LANGUAGE contains one or multiple locales separated by colon (':')
    val languageVal = env.get(LANGUAGE)?.takeIf { it.isNotEmpty() }
    if (languageVal != null) {
        for (part in languageVal.split(':')) {
            val locale = posixToBcp47(part)
            if (locale.isNotEmpty() && !locales.contains(locale)) {
                locales.add(locale)
            }
        }
    }

    // LC_ALL, LC_MESSAGES and LANG contain one locale
    for (variable in listOf(LC_ALL, LC_MESSAGES, LANG)) {
        val value = env.get(variable)?.takeIf { it.isNotEmpty() }
        if (value != null) {
            val locale = posixToBcp47(value)
            if (locale.isNotEmpty() && !locales.contains(locale)) {
                locales.add(locale)
            }
        }
    }

    return locales.iterator()
}

/**
 * Converts a POSIX locale string to a BCP 47 locale string.
 *
 * This function processes the input code by removing any character encoding
 * (the part after the `.` character) and any modifiers (the part after the `@` character).
 * It replaces underscores (`-` target) to conform to BCP 47 formatting.
 *
 * If the locale is already in the BCP 47 format, no changes are made.
 *
 * Useful links:
 * - POSIX Locale and Environment Variables specifications (Open Group Base Specifications Issue 8)
 * - [BCP 47 specification](https://www.ietf.org/rfc/bcp/bcp47.html)
 *
 * # Examples
 *
 * ```kotlin
 * val alreadyBcp47 = posixToBcp47("en-US")
 * val fromPosix = posixToBcp47("en-US")
 * val strippedEncoding = posixToBcp47("ru-RU.UTF-8")
 * val strippedModifier = posixToBcp47("fr-FR@dict")
 * val strippedBoth = posixToBcp47("de-DE.UTF-8@euro")
 * ```
 *
 * # Future Work
 *
 * 1. Implement POSIX to BCP 47 modifier conversion (see https://github.com/1Password/sys-locale/issues/32).
 * 2. Optimize to avoid creating a new buffer (see https://github.com/1Password/sys-locale/pull/33).
 */
internal fun posixToBcp47(locale: String): String {
    val out = StringBuilder(locale.length)
    for (c in locale) {
        if (c == '.' || c == '@') {
            break
        }
        out.append(if (c == '_') '-' else c)
    }
    return out.toString()
}
