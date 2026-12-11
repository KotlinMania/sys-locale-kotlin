package io.github.kotlinmania.syslocale.internal

import java.io.File

internal object SysLocaleJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val mapped = System.mapLibraryName("syslocale_jni")
        val pathSep = System.getProperty("path.separator") ?: ":"
        val libPathProp = System.getProperty("java.library.path") ?: ""
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) {
                continue
            }
            val candidate = File(dirEntry, mapped)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        System.loadLibrary("syslocale_jni")
    }

    @JvmStatic
    external fun syslocaleHostKind(): Int

    @JvmStatic
    external fun syslocaleAppleCFLocaleCopyPreferredLanguages(): Long

    @JvmStatic
    external fun syslocaleAppleCFArrayGetCount(theArray: Long): Long

    @JvmStatic
    external fun syslocaleAppleCFArrayGetValueAtIndex(
        theArray: Long,
        idx: Long,
    ): Long

    @JvmStatic
    external fun syslocaleAppleCFStringGetLength(theString: Long): Long

    @JvmStatic
    external fun syslocaleAppleCFStringGetBytes(
        theString: Long,
        rangeLocation: Long,
        rangeLength: Long,
        encoding: Int,
        lossByte: Byte,
        isExternalRepresentation: Byte,
        buffer: Long,
        maxBufLen: Long,
        usedBufLen: Long,
    ): Long

    @JvmStatic
    external fun syslocaleAppleCFStringGetCString(
        theString: Long,
        buffer: Long,
        bufferSize: Long,
        encoding: Int,
    ): Byte

    @JvmStatic
    external fun syslocaleAppleCFRelease(cf: Long)

    @JvmStatic
    external fun syslocaleAndroidSystemPropertyGet(
        name: Long,
        value: Long,
    ): Int

    @JvmStatic
    external fun syslocaleUnixGetenv(name: Long): Long

    @JvmStatic
    external fun syslocaleWindowsGetUserPreferredUILanguages(
        dwFlags: Int,
        pulNumLanguages: Long,
        pwszLanguagesBuffer: Long,
        pcchLanguagesBuffer: Long,
    ): Int

    @JvmStatic
    external fun syslocaleWindowsGetUserDefaultLocaleName(
        lpLocaleName: Long,
        cchLocaleName: Int,
    ): Int
}
