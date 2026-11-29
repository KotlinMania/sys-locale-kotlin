package io.github.kotlinmania.syslocale

import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.syslocale.apple.CFRange
import io.github.kotlinmania.syslocale.unix.sysLocaleHostKind
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class SysLocaleTest {
    @Test
    fun canObtainLocale() {
        val hostKind = sysLocaleHostKind()
        val locale = getLocale()
        if (hostKind == 1 || hostKind == 4 || hostKind == 5) {
            assertNotNull(locale, "no locales were returned")
        }
        if (locale != null) {
            assertFalse(locale.isEmpty(), "locale string was empty")
            assertFalse(locale.endsWith('\u0000'), "locale contained trailing NUL")
        }
        val locales = getLocales()
        var index = 0
        var firstFromIter: String? = null
        while (locales.hasNext()) {
            val current = locales.next()
            if (index == 0) {
                firstFromIter = current
            }
            assertFalse(current.isEmpty(), "locale string $index was empty")
            assertFalse(current.endsWith('\u0000'), "locale $index contained trailing NUL")
            index += 1
        }
        if (locale != null && firstFromIter != null) {
            assertEquals(locale, firstFromIter)
        }
        val secondPass = getLocales().asSequence().toList()
        if (locale != null) {
            assertTrue(secondPass.isNotEmpty())
            assertEquals(locale, secondPass.first())
        }
    }

    @Test
    fun cfRangeLayoutRoundTripsNativeMemory() {
        val layout = CFRange.typeLayout()
        assertEquals(16L, layout.sizeBytes)
        assertEquals(8L, layout.alignBytes)
        val addr = kmAllocZeroed(layout.sizeBytes, layout.alignBytes)
        assertTrue(addr != 0L)
        try {
            val original = CFRange(location = 3L, length = 11L)
            layout.writeNative(addr, original.clone())
            val restored = layout.readNative(addr)
            assertEquals(3L, restored.location)
            assertEquals(11L, restored.length)
        } finally {
            kmDealloc(addr, layout.sizeBytes, layout.alignBytes)
        }
    }
}
