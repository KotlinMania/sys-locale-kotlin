package io.github.kotlinmania.syslocale.internal

import java.io.File
import java.nio.file.Files

internal object SysLocaleJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val osRaw = System.getProperty("os.name", "").lowercase()
        val archRaw = System.getProperty("os.arch", "").lowercase()
        val hostPlatform =
            when {
                osRaw.contains("win") -> "windows"
                osRaw.contains("mac") || osRaw.contains("darwin") -> "macos"
                else -> "linux"
            }
        val hostArch =
            when {
                archRaw == "aarch64" || archRaw == "arm64" -> "aarch64"
                archRaw == "amd64" || archRaw == "x86_64" -> "x86_64"
                else -> archRaw
            }
        val libFileName =
            when (hostPlatform) {
                "windows" -> "syslocale_jni.dll"
                "macos" -> "libsyslocale_jni.dylib"
                else -> "libsyslocale_jni.so"
            }
        val pathSep = System.getProperty("path.separator", ":")
        val libPathProp = System.getProperty("java.library.path", "")
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) {
                continue
            }
            val candidate = File(dirEntry, libFileName)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        val resourcePath = "io/github/kotlinmania/syslocale/native/$hostPlatform-$hostArch/$libFileName"
        val stream = SysLocaleJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
        if (stream != null) {
            val suffix = "." + libFileName.substringAfterLast('.')
            val extracted = Files.createTempFile("syslocale_jni-", suffix).toFile()
            extracted.deleteOnExit()
            stream.use { input ->
                extracted.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            System.load(extracted.absolutePath)
            return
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
