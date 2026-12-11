#ifndef _GNU_SOURCE
#define _GNU_SOURCE
#endif
#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#if defined(__has_include)
#  if __has_include(<jni.h>)
#    include <jni.h>
#    define KM_HAS_JNI_H 1
#  endif
#endif
#ifndef KM_HAS_JNI_H
typedef uint8_t jboolean;
typedef int8_t jbyte;
typedef uint16_t jchar;
typedef int16_t jshort;
typedef int32_t jint;
typedef int64_t jlong;
typedef float jfloat;
typedef double jdouble;
typedef jint jsize;
typedef void* jobject;
typedef jobject jclass;
typedef jobject jstring;
typedef jobject jthrowable;
typedef jobject jarray;
typedef jarray jbyteArray;
struct JNINativeInterface_;
typedef const struct JNINativeInterface_* JNIEnv;
struct JNINativeInterface_ {
    const char* (*GetStringUTFChars)(JNIEnv*, jstring, jboolean*);
    void (*ReleaseStringUTFChars)(JNIEnv*, jstring, const char*);
};
#ifdef _WIN32
#  define JNIEXPORT __declspec(dllexport)
#  define JNICALL __stdcall
#else
#  define JNIEXPORT __attribute__((visibility("default")))
#  define JNICALL
#endif
#endif

#include "sys_locale_impl.h"

#define KM_SYSLOCALE_JNI(Name) Java_io_github_kotlinmania_syslocale_internal_SysLocaleJniBridge_##Name

JNIEXPORT jint JNICALL KM_SYSLOCALE_JNI(syslocaleHostKind)(JNIEnv* env, jclass clazz) {
    (void)env;
    (void)clazz;
    return (jint)km_syslocale_host_kind();
}

JNIEXPORT jlong JNICALL KM_SYSLOCALE_JNI(syslocaleAppleCFLocaleCopyPreferredLanguages)(
    JNIEnv* env,
    jclass clazz
) {
    (void)env;
    (void)clazz;
    return (jlong)(uintptr_t)km_syslocale_cf_locale_copy_preferred_languages();
}

JNIEXPORT jlong JNICALL KM_SYSLOCALE_JNI(syslocaleAppleCFArrayGetCount)(
    JNIEnv* env,
    jclass clazz,
    jlong theArray
) {
    (void)env;
    (void)clazz;
    return (jlong)km_syslocale_cf_array_get_count((void*)(uintptr_t)theArray);
}

JNIEXPORT jlong JNICALL KM_SYSLOCALE_JNI(syslocaleAppleCFArrayGetValueAtIndex)(
    JNIEnv* env,
    jclass clazz,
    jlong theArray,
    jlong idx
) {
    (void)env;
    (void)clazz;
    return (jlong)(uintptr_t)km_syslocale_cf_array_get_value_at_index(
        (void*)(uintptr_t)theArray,
        (int64_t)idx
    );
}

JNIEXPORT jlong JNICALL KM_SYSLOCALE_JNI(syslocaleAppleCFStringGetLength)(
    JNIEnv* env,
    jclass clazz,
    jlong theString
) {
    (void)env;
    (void)clazz;
    return (jlong)km_syslocale_cf_string_get_length((void*)(uintptr_t)theString);
}

JNIEXPORT jlong JNICALL KM_SYSLOCALE_JNI(syslocaleAppleCFStringGetBytes)(
    JNIEnv* env,
    jclass clazz,
    jlong theString,
    jlong rangeLocation,
    jlong rangeLength,
    jint encoding,
    jbyte lossByte,
    jbyte isExternalRepresentation,
    jlong buffer,
    jlong maxBufLen,
    jlong usedBufLen
) {
    (void)env;
    (void)clazz;
    return (jlong)km_syslocale_cf_string_get_bytes(
        (void*)(uintptr_t)theString,
        (int64_t)rangeLocation,
        (int64_t)rangeLength,
        (uint32_t)encoding,
        (uint8_t)lossByte,
        (uint8_t)isExternalRepresentation,
        (void*)(uintptr_t)buffer,
        (int64_t)maxBufLen,
        (void*)(uintptr_t)usedBufLen
    );
}

JNIEXPORT jbyte JNICALL KM_SYSLOCALE_JNI(syslocaleAppleCFStringGetCString)(
    JNIEnv* env,
    jclass clazz,
    jlong theString,
    jlong buffer,
    jlong bufferSize,
    jint encoding
) {
    (void)env;
    (void)clazz;
    return (jbyte)km_syslocale_cf_string_get_cstring(
        (void*)(uintptr_t)theString,
        (void*)(uintptr_t)buffer,
        (int64_t)bufferSize,
        (uint32_t)encoding
    );
}

JNIEXPORT void JNICALL KM_SYSLOCALE_JNI(syslocaleAppleCFRelease)(
    JNIEnv* env,
    jclass clazz,
    jlong cf
) {
    (void)env;
    (void)clazz;
    km_syslocale_cf_release((void*)(uintptr_t)cf);
}

JNIEXPORT jint JNICALL KM_SYSLOCALE_JNI(syslocaleAndroidSystemPropertyGet)(
    JNIEnv* env,
    jclass clazz,
    jlong name,
    jlong value
) {
    (void)env;
    (void)clazz;
    return (jint)km_syslocale_android_system_property_get(
        (const void*)(uintptr_t)name,
        (void*)(uintptr_t)value
    );
}

JNIEXPORT jlong JNICALL KM_SYSLOCALE_JNI(syslocaleUnixGetenv)(
    JNIEnv* env,
    jclass clazz,
    jlong name
) {
    (void)env;
    (void)clazz;
    return (jlong)(uintptr_t)km_syslocale_unix_getenv((const void*)(uintptr_t)name);
}

JNIEXPORT jint JNICALL KM_SYSLOCALE_JNI(syslocaleWindowsGetUserPreferredUILanguages)(
    JNIEnv* env,
    jclass clazz,
    jint dwFlags,
    jlong pulNumLanguages,
    jlong pwszLanguagesBuffer,
    jlong pcchLanguagesBuffer
) {
    (void)env;
    (void)clazz;
    return (jint)km_syslocale_windows_get_user_preferred_ui_languages(
        (uint32_t)dwFlags,
        (void*)(uintptr_t)pulNumLanguages,
        (void*)(uintptr_t)pwszLanguagesBuffer,
        (void*)(uintptr_t)pcchLanguagesBuffer
    );
}

JNIEXPORT jint JNICALL KM_SYSLOCALE_JNI(syslocaleWindowsGetUserDefaultLocaleName)(
    JNIEnv* env,
    jclass clazz,
    jlong lpLocaleName,
    jint cchLocaleName
) {
    (void)env;
    (void)clazz;
    return (jint)km_syslocale_windows_get_user_default_locale_name(
        (void*)(uintptr_t)lpLocaleName,
        (int32_t)cchLocaleName
    );
}
