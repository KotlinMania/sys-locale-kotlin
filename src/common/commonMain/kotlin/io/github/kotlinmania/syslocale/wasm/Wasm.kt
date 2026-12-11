// port-lint: source wasm.rs
package io.github.kotlinmania.syslocale.wasm

internal sealed class GlobalType {
    internal data class Window(
        internal val window: List<String>,
    ) : GlobalType()

    internal data class Worker(
        internal val worker: List<String>,
    ) : GlobalType()
}

internal expect fun globalExternGetWindow(): List<String>?

internal expect fun globalExternGetSelf(): List<String>?

/**
 * Returns a handle to the global scope object (`Window` or `WorkerGlobalScope`).
 *
 * Simplified version of https://github.com/rustwasm/wasm-bindgen/blob/main/crates/js-sys/src/lib.rs,
 * retaining which global scope was resolved so `navigator.languages` (and `Intl.DateTimeFormat`
 * fallback) can be queried faithfully.
 */
internal fun global(): GlobalType? {
    val windowLangs = globalExternGetWindow()
    if (windowLangs != null) {
        return GlobalType.Window(windowLangs)
    }
    val workerLangs = globalExternGetSelf()
    if (workerLangs != null) {
        return GlobalType.Worker(workerLangs)
    }
    return null
}

internal fun get(): Iterator<String> {
    val languages =
        when (val resolved = global()) {
            is GlobalType.Window -> resolved.window
            is GlobalType.Worker -> resolved.worker
            null -> emptyList()
        }
    return languages.filter { it.isNotEmpty() }.iterator()
}
