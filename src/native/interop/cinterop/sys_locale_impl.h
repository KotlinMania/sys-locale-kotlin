#ifndef SYSLOCALE_IMPL_H
#define SYSLOCALE_IMPL_H

#include <errno.h>
#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>
#include <stdlib.h>

#ifdef __APPLE__
#include <TargetConditionals.h>
#endif

#ifdef __ANDROID__
#include <sys/system_properties.h>
#endif

#ifdef _WIN32
#ifndef WIN32_LEAN_AND_MEAN
#define WIN32_LEAN_AND_MEAN
#endif
#include <windows.h>
#else
#include <dlfcn.h>
#ifndef RTLD_DEFAULT
#define RTLD_DEFAULT ((void*)0)
#endif
#endif

#if !defined(_WIN32) && defined(__APPLE__)
static inline void* km_syslocale_open_core_foundation(void) {
    static void* handle = NULL;
    static bool initialized = false;
    if (!initialized) {
        initialized = true;
        handle = dlopen(
            "/System/Library/Frameworks/CoreFoundation.framework/CoreFoundation",
            RTLD_LAZY | RTLD_LOCAL
        );
    }
    return handle;
}

typedef struct {
    int64_t location;
    int64_t length;
} km_syslocale_cf_range_t;
#endif

static inline int32_t km_syslocale_host_kind(void) {
#if defined(_WIN32)
    return 4;
#elif defined(__APPLE__)
    return 1;
#elif defined(__ANDROID__)
    return 2;
#elif defined(__unix__) || defined(__unix) || defined(__linux__) || defined(__FreeBSD__) || defined(__OpenBSD__) || defined(__NetBSD__) || defined(__DragonFly__) || defined(__sun)
    return 3;
#else
    return 0;
#endif
}

static inline void* km_syslocale_cf_locale_copy_preferred_languages(void) {
#if !defined(_WIN32) && defined(__APPLE__)
    typedef void* (*km_fn_t)(void);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "CFLocaleCopyPreferredLanguages");
        if (fn_ptr == NULL) {
            void* cf = km_syslocale_open_core_foundation();
            if (cf != NULL) {
                fn_ptr = (km_fn_t)dlsym(cf, "CFLocaleCopyPreferredLanguages");
            }
        }
    }
    if (fn_ptr != NULL) {
        return fn_ptr();
    }
#endif
    errno = ENOSYS;
    return NULL;
}

static inline int64_t km_syslocale_cf_array_get_count(void* theArray) {
    (void)theArray;
#if !defined(_WIN32) && defined(__APPLE__)
    if (theArray == NULL) {
        return 0;
    }
    typedef int64_t (*km_fn_t)(void*);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "CFArrayGetCount");
        if (fn_ptr == NULL) {
            void* cf = km_syslocale_open_core_foundation();
            if (cf != NULL) {
                fn_ptr = (km_fn_t)dlsym(cf, "CFArrayGetCount");
            }
        }
    }
    if (fn_ptr != NULL) {
        return fn_ptr(theArray);
    }
#endif
    errno = ENOSYS;
    return 0;
}

static inline void* km_syslocale_cf_array_get_value_at_index(void* theArray, int64_t idx) {
    (void)theArray;
    (void)idx;
#if !defined(_WIN32) && defined(__APPLE__)
    if (theArray == NULL) {
        return NULL;
    }
    typedef void* (*km_fn_t)(void*, int64_t);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "CFArrayGetValueAtIndex");
        if (fn_ptr == NULL) {
            void* cf = km_syslocale_open_core_foundation();
            if (cf != NULL) {
                fn_ptr = (km_fn_t)dlsym(cf, "CFArrayGetValueAtIndex");
            }
        }
    }
    if (fn_ptr != NULL) {
        return fn_ptr(theArray, idx);
    }
#endif
    errno = ENOSYS;
    return NULL;
}

static inline int64_t km_syslocale_cf_string_get_length(void* theString) {
    (void)theString;
#if !defined(_WIN32) && defined(__APPLE__)
    if (theString == NULL) {
        return 0;
    }
    typedef int64_t (*km_fn_t)(void*);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "CFStringGetLength");
        if (fn_ptr == NULL) {
            void* cf = km_syslocale_open_core_foundation();
            if (cf != NULL) {
                fn_ptr = (km_fn_t)dlsym(cf, "CFStringGetLength");
            }
        }
    }
    if (fn_ptr != NULL) {
        return fn_ptr(theString);
    }
#endif
    errno = ENOSYS;
    return 0;
}

static inline int64_t km_syslocale_cf_string_get_bytes(
    void* theString,
    int64_t rangeLocation,
    int64_t rangeLength,
    uint32_t encoding,
    uint8_t lossByte,
    uint8_t isExternalRepresentation,
    void* buffer,
    int64_t maxBufLen,
    void* usedBufLen
) {
    (void)theString;
    (void)rangeLocation;
    (void)rangeLength;
    (void)encoding;
    (void)lossByte;
    (void)isExternalRepresentation;
    (void)buffer;
    (void)maxBufLen;
    (void)usedBufLen;
#if !defined(_WIN32) && defined(__APPLE__)
    if (theString == NULL) {
        return 0;
    }
    typedef int64_t (*km_fn_t)(
        void*,
        km_syslocale_cf_range_t,
        uint32_t,
        uint8_t,
        uint8_t,
        void*,
        int64_t,
        int64_t*
    );
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "CFStringGetBytes");
        if (fn_ptr == NULL) {
            void* cf = km_syslocale_open_core_foundation();
            if (cf != NULL) {
                fn_ptr = (km_fn_t)dlsym(cf, "CFStringGetBytes");
            }
        }
    }
    if (fn_ptr != NULL) {
        km_syslocale_cf_range_t range;
        range.location = rangeLocation;
        range.length = rangeLength;
        return fn_ptr(
            theString,
            range,
            encoding,
            lossByte,
            isExternalRepresentation,
            buffer,
            maxBufLen,
            (int64_t*)usedBufLen
        );
    }
#endif
    errno = ENOSYS;
    return 0;
}

static inline uint8_t km_syslocale_cf_string_get_cstring(
    void* theString,
    void* buffer,
    int64_t bufferSize,
    uint32_t encoding
) {
    (void)theString;
    (void)buffer;
    (void)bufferSize;
    (void)encoding;
#if !defined(_WIN32) && defined(__APPLE__)
    if (theString == NULL || buffer == NULL || bufferSize <= 0) {
        return 0;
    }
    typedef uint8_t (*km_fn_t)(void*, char*, int64_t, uint32_t);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "CFStringGetCString");
        if (fn_ptr == NULL) {
            void* cf = km_syslocale_open_core_foundation();
            if (cf != NULL) {
                fn_ptr = (km_fn_t)dlsym(cf, "CFStringGetCString");
            }
        }
    }
    if (fn_ptr != NULL) {
        return fn_ptr(theString, (char*)buffer, bufferSize, encoding);
    }
#endif
    errno = ENOSYS;
    return 0;
}

static inline void km_syslocale_cf_release(void* cf) {
    (void)cf;
#if !defined(_WIN32) && defined(__APPLE__)
    if (cf == NULL) {
        return;
    }
    typedef void (*km_fn_t)(void*);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "CFRelease");
        if (fn_ptr == NULL) {
            void* cf_handle = km_syslocale_open_core_foundation();
            if (cf_handle != NULL) {
                fn_ptr = (km_fn_t)dlsym(cf_handle, "CFRelease");
            }
        }
    }
    if (fn_ptr != NULL) {
        fn_ptr(cf);
        return;
    }
#endif
    errno = ENOSYS;
}

static inline int32_t km_syslocale_android_system_property_get(const void* name, void* value) {
    (void)name;
    (void)value;
#if defined(__ANDROID__)
    if (name == NULL || value == NULL) {
        return 0;
    }
    return (int32_t)__system_property_get((const char*)name, (char*)value);
#else
    errno = ENOSYS;
    return 0;
#endif
}

static inline const void* km_syslocale_unix_getenv(const void* name) {
    if (name == NULL) {
        return NULL;
    }
    return (const void*)getenv((const char*)name);
}

static inline int32_t km_syslocale_windows_get_user_preferred_ui_languages(
    uint32_t dwFlags,
    void* pulNumLanguages,
    void* pwszLanguagesBuffer,
    void* pcchLanguagesBuffer
) {
    (void)dwFlags;
    (void)pulNumLanguages;
    (void)pwszLanguagesBuffer;
    (void)pcchLanguagesBuffer;
#ifdef _WIN32
    typedef int32_t (__stdcall *km_fn_t)(uint32_t, void*, void*, void*);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        HMODULE mod = GetModuleHandleA("kernel32.dll");
        if (mod == NULL) {
            mod = LoadLibraryA("kernel32.dll");
        }
        if (mod != NULL) {
            fn_ptr = (km_fn_t)(void*)GetProcAddress(mod, "GetUserPreferredUILanguages");
        }
    }
    if (fn_ptr != NULL) {
        return fn_ptr(dwFlags, pulNumLanguages, pwszLanguagesBuffer, pcchLanguagesBuffer);
    }
    SetLastError(ERROR_PROC_NOT_FOUND);
    return 0;
#else
    errno = ENOSYS;
    return 0;
#endif
}

static inline int32_t km_syslocale_windows_get_user_default_locale_name(
    void* lpLocaleName,
    int32_t cchLocaleName
) {
    (void)lpLocaleName;
    (void)cchLocaleName;
#ifdef _WIN32
    typedef int32_t (__stdcall *km_fn_t)(void*, int32_t);
    static km_fn_t fn_ptr = NULL;
    if (fn_ptr == NULL) {
        HMODULE mod = GetModuleHandleA("kernel32.dll");
        if (mod == NULL) {
            mod = LoadLibraryA("kernel32.dll");
        }
        if (mod != NULL) {
            fn_ptr = (km_fn_t)(void*)GetProcAddress(mod, "GetUserDefaultLocaleName");
        }
    }
    if (fn_ptr != NULL) {
        return fn_ptr(lpLocaleName, cchLocaleName);
    }
    SetLastError(ERROR_PROC_NOT_FOUND);
    return 0;
#else
    errno = ENOSYS;
    return 0;
#endif
}

#endif /* SYSLOCALE_IMPL_H */
