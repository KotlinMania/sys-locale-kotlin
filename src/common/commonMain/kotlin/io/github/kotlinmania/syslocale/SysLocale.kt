package io.github.kotlinmania.syslocale

import io.github.kotlinmania.syslocale.unix.sysLocaleHostKind
import io.github.kotlinmania.syslocale.android.get as androidGet
import io.github.kotlinmania.syslocale.apple.get as appleGet
import io.github.kotlinmania.syslocale.unix.get as unixGet
import io.github.kotlinmania.syslocale.wasm.get as wasmGet
import io.github.kotlinmania.syslocale.windows.get as windowsGet

/**
 * A library to safely and easily obtain the current locale on the system or for an application.
 *
 * This library currently supports the following platforms:
 * - Android
 * - iOS (and derivatives such as watchOS, tvOS, and visionOS)
 * - macOS
 * - Linux, BSD, and other UNIX variations
 * - WebAssembly and JavaScript on the web
 * - Windows
 */

/**
 * Returns the most preferred locale for the system or application.
 *
 * This is equivalent to taking the first entry of [getLocales].
 *
 * # Returns
 *
 * Returns a non-null `String` with a BCP 47 language tag inside.
 * If the locale could not be obtained, `null` is returned instead.
 *
 * # Example
 *
 * ```kotlin
 * val currentLocale = getLocale() ?: "en-US"
 * println("The locale is $currentLocale")
 * ```
 */
public fun getLocale(): String? {
    val locales = getLocales()
    return if (locales.hasNext()) locales.next() else null
}

/**
 * Returns the preferred locales for the system or application, in descending order of preference.
 *
 * # Returns
 *
 * Returns an [Iterator] with any number of BCP 47 language tags inside.
 * If no locale preferences could be obtained, the iterator will be empty.
 *
 * # Example
 *
 * ```kotlin
 * val locales = getLocales()
 * val preferred = if (locales.hasNext()) locales.next() else "en-US"
 * println("The most preferred locale is $preferred")
 * ```
 */
public fun getLocales(): Iterator<String> =
    when (sysLocaleHostKind()) {
        1 -> appleGet()
        2 -> androidGet()
        3 -> unixGet()
        4 -> windowsGet()
        5 -> wasmGet()
        else -> emptyList<String>().iterator()
    }
