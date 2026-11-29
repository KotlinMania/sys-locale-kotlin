package io.github.kotlinmania.syslocale.wasm

private const val JOIN_SEPARATOR: Char = '\u0001'

private fun jsWindowLanguagesJoined(): String? =
    js(
        "(function() { if (typeof window === 'undefined' || !window) return null; var nav = window.navigator; if (nav && nav.languages && typeof nav.languages.length === 'number' && nav.languages.length > 0) { var out = []; for (var i = 0; i < nav.languages.length; i++) { if (typeof nav.languages[i] === 'string' && nav.languages[i].length > 0) out.push(nav.languages[i]); } if (out.length > 0) return out.join('\\u0001'); } if (nav && typeof nav.language === 'string' && nav.language.length > 0) return nav.language; try { if (typeof Intl !== 'undefined' && Intl.DateTimeFormat) { var loc = Intl.DateTimeFormat().resolvedOptions().locale; if (typeof loc === 'string' && loc.length > 0) return loc; } } catch (_) {} return ''; })()",
    ) as String?

private fun jsSelfLanguagesJoined(): String? =
    js(
        "(function() { var scope = (typeof self !== 'undefined' && self) ? self : ((typeof globalThis !== 'undefined' && globalThis) ? globalThis : null); if (!scope) return null; var nav = scope.navigator; if (nav && nav.languages && typeof nav.languages.length === 'number' && nav.languages.length > 0) { var out = []; for (var i = 0; i < nav.languages.length; i++) { if (typeof nav.languages[i] === 'string' && nav.languages[i].length > 0) out.push(nav.languages[i]); } if (out.length > 0) return out.join('\\u0001'); } if (nav && typeof nav.language === 'string' && nav.language.length > 0) return nav.language; try { if (typeof Intl !== 'undefined' && Intl.DateTimeFormat) { var loc = Intl.DateTimeFormat().resolvedOptions().locale; if (typeof loc === 'string' && loc.length > 0) return loc; } } catch (_) {} return ''; })()",
    ) as String?

internal actual fun globalExternGetWindow(): List<String>? {
    val joined = jsWindowLanguagesJoined() ?: return null
    if (joined.isEmpty()) {
        return emptyList()
    }
    return joined.split(JOIN_SEPARATOR).filter { it.isNotEmpty() }
}

internal actual fun globalExternGetSelf(): List<String>? {
    val joined = jsSelfLanguagesJoined() ?: return null
    if (joined.isEmpty()) {
        return emptyList()
    }
    return joined.split(JOIN_SEPARATOR).filter { it.isNotEmpty() }
}
