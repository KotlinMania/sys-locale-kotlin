#ifndef _GNU_SOURCE
#define _GNU_SOURCE
#endif
#include "sys_locale_wrapper.h"
#include "sys_locale_impl.h"

int32_t syslocaleHostKind(void) {
    return km_syslocale_host_kind();
}

void* syslocaleAppleCFLocaleCopyPreferredLanguages(void) {
    return km_syslocale_cf_locale_copy_preferred_languages();
}

int64_t syslocaleAppleCFArrayGetCount(void* theArray) {
    return km_syslocale_cf_array_get_count(theArray);
}

void* syslocaleAppleCFArrayGetValueAtIndex(void* theArray, int64_t idx) {
    return km_syslocale_cf_array_get_value_at_index(theArray, idx);
}

int64_t syslocaleAppleCFStringGetLength(void* theString) {
    return km_syslocale_cf_string_get_length(theString);
}

int64_t syslocaleAppleCFStringGetBytes(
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
    return km_syslocale_cf_string_get_bytes(
        theString,
        rangeLocation,
        rangeLength,
        encoding,
        lossByte,
        isExternalRepresentation,
        buffer,
        maxBufLen,
        usedBufLen
    );
}

uint8_t syslocaleAppleCFStringGetCString(
    void* theString,
    void* buffer,
    int64_t bufferSize,
    uint32_t encoding
) {
    return km_syslocale_cf_string_get_cstring(theString, buffer, bufferSize, encoding);
}

void syslocaleAppleCFRelease(void* cf) {
    km_syslocale_cf_release(cf);
}

int32_t syslocaleAndroidSystemPropertyGet(const void* name, void* value) {
    return km_syslocale_android_system_property_get(name, value);
}

const void* syslocaleUnixGetenv(const void* name) {
    return km_syslocale_unix_getenv(name);
}

int32_t syslocaleWindowsGetUserPreferredUILanguages(
    uint32_t dwFlags,
    void* pulNumLanguages,
    void* pwszLanguagesBuffer,
    void* pcchLanguagesBuffer
) {
    return km_syslocale_windows_get_user_preferred_ui_languages(
        dwFlags,
        pulNumLanguages,
        pwszLanguagesBuffer,
        pcchLanguagesBuffer
    );
}

int32_t syslocaleWindowsGetUserDefaultLocaleName(
    void* lpLocaleName,
    int32_t cchLocaleName
) {
    return km_syslocale_windows_get_user_default_locale_name(lpLocaleName, cchLocaleName);
}
