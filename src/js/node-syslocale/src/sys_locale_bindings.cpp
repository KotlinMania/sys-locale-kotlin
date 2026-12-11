#ifndef _GNU_SOURCE
#define _GNU_SOURCE
#endif
#include <napi.h>
#include <cstdint>
#include <cstdlib>
#include <string>
#include "sys_locale_impl.h"

struct KmNapiRegistrarNode {
    void (*register_fn)(Napi::Env, Napi::Object);
    KmNapiRegistrarNode* next;
};
#if defined(__GNUC__) || defined(__clang__)
__attribute__((visibility("hidden")))
#endif
extern KmNapiRegistrarNode* km_napi_registrar_head;

namespace {

static inline int64_t km_napi_arg_i64(const Napi::Value& v) {
    if (v.IsNull() || v.IsUndefined()) return 0;
    if (v.IsString()) {
        std::string s = v.As<Napi::String>().Utf8Value();
        return static_cast<int64_t>(std::strtoll(s.c_str(), nullptr, 10));
    }
    if (v.IsNumber()) return v.As<Napi::Number>().Int64Value();
    return 0;
}

static inline uint64_t km_napi_arg_u64(const Napi::Value& v) {
    if (v.IsNull() || v.IsUndefined()) return 0;
    if (v.IsString()) {
        std::string s = v.As<Napi::String>().Utf8Value();
        return static_cast<uint64_t>(std::strtoull(s.c_str(), nullptr, 10));
    }
    if (v.IsNumber()) return static_cast<uint64_t>(v.As<Napi::Number>().Int64Value());
    return 0;
}

static inline Napi::Value km_napi_ret_ptr(Napi::Env env, const void* ptr) {
    return Napi::String::New(env, std::to_string(static_cast<int64_t>(reinterpret_cast<uintptr_t>(ptr))));
}

static inline Napi::Value km_napi_ret_i64(Napi::Env env, int64_t val) {
    return Napi::String::New(env, std::to_string(val));
}

static Napi::Value syslocaleHostKind_napi(const Napi::CallbackInfo& info) {
    return Napi::Number::New(info.Env(), km_syslocale_host_kind());
}

static Napi::Value syslocaleAppleCFLocaleCopyPreferredLanguages_napi(const Napi::CallbackInfo& info) {
    return km_napi_ret_ptr(info.Env(), km_syslocale_cf_locale_copy_preferred_languages());
}

static Napi::Value syslocaleAppleCFArrayGetCount_napi(const Napi::CallbackInfo& info) {
    void* theArray = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    return km_napi_ret_i64(info.Env(), km_syslocale_cf_array_get_count(theArray));
}

static Napi::Value syslocaleAppleCFArrayGetValueAtIndex_napi(const Napi::CallbackInfo& info) {
    void* theArray = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    int64_t idx = info.Length() > 1 ? km_napi_arg_i64(info[1]) : 0;
    return km_napi_ret_ptr(info.Env(), km_syslocale_cf_array_get_value_at_index(theArray, idx));
}

static Napi::Value syslocaleAppleCFStringGetLength_napi(const Napi::CallbackInfo& info) {
    void* theString = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    return km_napi_ret_i64(info.Env(), km_syslocale_cf_string_get_length(theString));
}

static Napi::Value syslocaleAppleCFStringGetBytes_napi(const Napi::CallbackInfo& info) {
    void* theString = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    int64_t rangeLocation = info.Length() > 1 ? km_napi_arg_i64(info[1]) : 0;
    int64_t rangeLength = info.Length() > 2 ? km_napi_arg_i64(info[2]) : 0;
    uint32_t encoding = static_cast<uint32_t>(info.Length() > 3 ? info[3].ToNumber().Int32Value() : 0);
    uint8_t lossByte = static_cast<uint8_t>(info.Length() > 4 ? info[4].ToNumber().Int32Value() : 0);
    uint8_t isExternal = static_cast<uint8_t>(info.Length() > 5 ? info[5].ToNumber().Int32Value() : 0);
    void* buffer = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 6 ? km_napi_arg_u64(info[6]) : 0));
    int64_t maxBufLen = info.Length() > 7 ? km_napi_arg_i64(info[7]) : 0;
    void* usedBufLen = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 8 ? km_napi_arg_u64(info[8]) : 0));
    return km_napi_ret_i64(
        info.Env(),
        km_syslocale_cf_string_get_bytes(
            theString,
            rangeLocation,
            rangeLength,
            encoding,
            lossByte,
            isExternal,
            buffer,
            maxBufLen,
            usedBufLen
        )
    );
}

static Napi::Value syslocaleAppleCFStringGetCString_napi(const Napi::CallbackInfo& info) {
    void* theString = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    void* buffer = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 1 ? km_napi_arg_u64(info[1]) : 0));
    int64_t bufferSize = info.Length() > 2 ? km_napi_arg_i64(info[2]) : 0;
    uint32_t encoding = static_cast<uint32_t>(info.Length() > 3 ? info[3].ToNumber().Int32Value() : 0);
    return Napi::Number::New(
        info.Env(),
        static_cast<int32_t>(km_syslocale_cf_string_get_cstring(theString, buffer, bufferSize, encoding))
    );
}

static Napi::Value syslocaleAppleCFRelease_napi(const Napi::CallbackInfo& info) {
    void* cf = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    km_syslocale_cf_release(cf);
    return info.Env().Undefined();
}

static Napi::Value syslocaleAndroidSystemPropertyGet_napi(const Napi::CallbackInfo& info) {
    const void* name = reinterpret_cast<const void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    void* value = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 1 ? km_napi_arg_u64(info[1]) : 0));
    return Napi::Number::New(info.Env(), km_syslocale_android_system_property_get(name, value));
}

static Napi::Value syslocaleUnixGetenv_napi(const Napi::CallbackInfo& info) {
    const void* name = reinterpret_cast<const void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    return km_napi_ret_ptr(info.Env(), km_syslocale_unix_getenv(name));
}

static Napi::Value syslocaleWindowsGetUserPreferredUILanguages_napi(const Napi::CallbackInfo& info) {
    uint32_t dwFlags = static_cast<uint32_t>(info.Length() > 0 ? info[0].ToNumber().Int32Value() : 0);
    void* pulNum = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 1 ? km_napi_arg_u64(info[1]) : 0));
    void* pwszBuf = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 2 ? km_napi_arg_u64(info[2]) : 0));
    void* pcchBuf = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 3 ? km_napi_arg_u64(info[3]) : 0));
    return Napi::Number::New(
        info.Env(),
        km_syslocale_windows_get_user_preferred_ui_languages(dwFlags, pulNum, pwszBuf, pcchBuf)
    );
}

static Napi::Value syslocaleWindowsGetUserDefaultLocaleName_napi(const Napi::CallbackInfo& info) {
    void* lpLocaleName = reinterpret_cast<void*>(static_cast<uintptr_t>(info.Length() > 0 ? km_napi_arg_u64(info[0]) : 0));
    int32_t cchLocaleName = info.Length() > 1 ? info[1].ToNumber().Int32Value() : 0;
    return Napi::Number::New(
        info.Env(),
        km_syslocale_windows_get_user_default_locale_name(lpLocaleName, cchLocaleName)
    );
}

static void register_syslocale_napi(Napi::Env env, Napi::Object exports) {
    exports.Set("syslocaleHostKind", Napi::Function::New(env, syslocaleHostKind_napi));
    exports.Set("syslocaleAppleCFLocaleCopyPreferredLanguages", Napi::Function::New(env, syslocaleAppleCFLocaleCopyPreferredLanguages_napi));
    exports.Set("syslocaleAppleCFArrayGetCount", Napi::Function::New(env, syslocaleAppleCFArrayGetCount_napi));
    exports.Set("syslocaleAppleCFArrayGetValueAtIndex", Napi::Function::New(env, syslocaleAppleCFArrayGetValueAtIndex_napi));
    exports.Set("syslocaleAppleCFStringGetLength", Napi::Function::New(env, syslocaleAppleCFStringGetLength_napi));
    exports.Set("syslocaleAppleCFStringGetBytes", Napi::Function::New(env, syslocaleAppleCFStringGetBytes_napi));
    exports.Set("syslocaleAppleCFStringGetCString", Napi::Function::New(env, syslocaleAppleCFStringGetCString_napi));
    exports.Set("syslocaleAppleCFRelease", Napi::Function::New(env, syslocaleAppleCFRelease_napi));
    exports.Set("syslocaleAndroidSystemPropertyGet", Napi::Function::New(env, syslocaleAndroidSystemPropertyGet_napi));
    exports.Set("syslocaleUnixGetenv", Napi::Function::New(env, syslocaleUnixGetenv_napi));
    exports.Set("syslocaleWindowsGetUserPreferredUILanguages", Napi::Function::New(env, syslocaleWindowsGetUserPreferredUILanguages_napi));
    exports.Set("syslocaleWindowsGetUserDefaultLocaleName", Napi::Function::New(env, syslocaleWindowsGetUserDefaultLocaleName_napi));
}

static KmNapiRegistrarNode registrar_node = { &register_syslocale_napi, nullptr };
struct KmNapiAutoRegister {
    KmNapiAutoRegister() {
        registrar_node.next = km_napi_registrar_head;
        km_napi_registrar_head = &registrar_node;
    }
};
static KmNapiAutoRegister auto_register_instance;

} // namespace

#ifdef KM_NAPI_STANDALONE_MODULE
#if defined(__GNUC__) || defined(__clang__)
__attribute__((visibility("hidden")))
#endif
KmNapiRegistrarNode* km_napi_registrar_head = nullptr;
static Napi::Object KmNapiStandaloneInit(Napi::Env env, Napi::Object exports) {
    for (KmNapiRegistrarNode* cur = km_napi_registrar_head; cur != nullptr; cur = cur->next) {
        cur->register_fn(env, exports);
    }
    return exports;
}
NODE_API_MODULE(NODE_GYP_MODULE_NAME, KmNapiStandaloneInit)
#endif
