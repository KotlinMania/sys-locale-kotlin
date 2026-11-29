#ifndef SYSLOCALE_WRAPPER_H
#define SYSLOCALE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t syslocaleHostKind(void);

void* syslocaleAppleCFLocaleCopyPreferredLanguages(void);
int64_t syslocaleAppleCFArrayGetCount(void* theArray);
void* syslocaleAppleCFArrayGetValueAtIndex(void* theArray, int64_t idx);
int64_t syslocaleAppleCFStringGetLength(void* theString);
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
);
uint8_t syslocaleAppleCFStringGetCString(
    void* theString,
    void* buffer,
    int64_t bufferSize,
    uint32_t encoding
);
void syslocaleAppleCFRelease(void* cf);

int32_t syslocaleAndroidSystemPropertyGet(const void* name, void* value);

const void* syslocaleUnixGetenv(const void* name);

int32_t syslocaleWindowsGetUserPreferredUILanguages(
    uint32_t dwFlags,
    void* pulNumLanguages,
    void* pwszLanguagesBuffer,
    void* pcchLanguagesBuffer
);
int32_t syslocaleWindowsGetUserDefaultLocaleName(
    void* lpLocaleName,
    int32_t cchLocaleName
);

#ifdef __cplusplus
}
#endif

#endif /* SYSLOCALE_WRAPPER_H */
