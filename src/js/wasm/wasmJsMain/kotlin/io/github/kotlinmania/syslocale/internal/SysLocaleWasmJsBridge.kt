@file:OptIn(ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.syslocale.internal

// Hide Node.js `require` from webpack's static browser scanner (AGENTS.md §10).
@JsFun(
    "() => { if (typeof globalThis.__km_napi_syslocale !== 'undefined') return globalThis.__km_napi_syslocale !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_syslocale = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_syslocale = null; return false; } try { globalThis.__km_napi_syslocale = req('@kotlinmania/syslocale-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['syslocale_native.node', 'build/node-ffi/syslocale_native.node', 'build/node-ffi/release/syslocale_native.node', 'build/node-ffi/debug/syslocale_native.node', 'src/js/node-syslocale/build/Release/syslocale_native.node', 'src/js/node-syslocale/build/Debug/syslocale_native.node', 'src/js/node-syslocale/dist/build/Release/syslocale_native.node', 'src/js/node-syslocale/dist/build/Debug/syslocale_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_syslocale = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_syslocale = null; return false; }",
)
private external fun initSysLocaleNapiAddon(): Boolean

@JsFun("() => typeof globalThis !== 'undefined' && globalThis.kmCoreNapiV2 != null")
internal external fun wasmIsKmCoreNapiActive(): Boolean

internal val sysLocaleNapiAvailable: Boolean = initSysLocaleNapiAddon()

@JsFun("() => globalThis.__km_napi_syslocale.syslocaleHostKind()")
internal external fun wasmSyslocaleHostKind(): Int

@JsFun("() => globalThis.__km_napi_syslocale.syslocaleAppleCFLocaleCopyPreferredLanguages()")
internal external fun wasmSyslocaleAppleCFLocaleCopyPreferredLanguages(): String

@JsFun("(p0) => globalThis.__km_napi_syslocale.syslocaleAppleCFArrayGetCount(p0)")
internal external fun wasmSyslocaleAppleCFArrayGetCount(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_syslocale.syslocaleAppleCFArrayGetValueAtIndex(p0, p1)")
internal external fun wasmSyslocaleAppleCFArrayGetValueAtIndex(
    p0: String,
    p1: String,
): String

@JsFun("(p0) => globalThis.__km_napi_syslocale.syslocaleAppleCFStringGetLength(p0)")
internal external fun wasmSyslocaleAppleCFStringGetLength(p0: String): String

@JsFun("(p0, p1, p2, p3, p4, p5, p6, p7, p8) => globalThis.__km_napi_syslocale.syslocaleAppleCFStringGetBytes(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
internal external fun wasmSyslocaleAppleCFStringGetBytes(
    p0: String,
    p1: String,
    p2: String,
    p3: Int,
    p4: Int,
    p5: Int,
    p6: String,
    p7: String,
    p8: String,
): String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_syslocale.syslocaleAppleCFStringGetCString(p0, p1, p2, p3)")
internal external fun wasmSyslocaleAppleCFStringGetCString(
    p0: String,
    p1: String,
    p2: String,
    p3: Int,
): Int

@JsFun("(p0) => globalThis.__km_napi_syslocale.syslocaleAppleCFRelease(p0)")
internal external fun wasmSyslocaleAppleCFRelease(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_syslocale.syslocaleAndroidSystemPropertyGet(p0, p1)")
internal external fun wasmSyslocaleAndroidSystemPropertyGet(
    p0: String,
    p1: String,
): Int

@JsFun("(p0) => globalThis.__km_napi_syslocale.syslocaleUnixGetenv(p0)")
internal external fun wasmSyslocaleUnixGetenv(p0: String): String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_syslocale.syslocaleWindowsGetUserPreferredUILanguages(p0, p1, p2, p3)")
internal external fun wasmSyslocaleWindowsGetUserPreferredUILanguages(
    p0: Int,
    p1: String,
    p2: String,
    p3: String,
): Int

@JsFun("(p0, p1) => globalThis.__km_napi_syslocale.syslocaleWindowsGetUserDefaultLocaleName(p0, p1)")
internal external fun wasmSyslocaleWindowsGetUserDefaultLocaleName(
    p0: String,
    p1: Int,
): Int
