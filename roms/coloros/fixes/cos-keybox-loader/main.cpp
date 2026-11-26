#include <android/log.h>
#include <jni.h>

#include <cstring>

#include "zygisk.hpp"

#define TAG "CosKeyboxLoader"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, TAG, __VA_ARGS__)

static bool g_load = false;

static bool clearException(JNIEnv *env) {
    if (env->ExceptionCheck()) {
        env->ExceptionDescribe();
        env->ExceptionClear();
        return true;
    }
    return false;
}

static bool wantProcess(const char *name) {
    if (!name) return false;
    const char *keys[] = {
        "gms", "vending", "phonepe", "gpay", "googlepay", "paytm",
        "bhim", "upi", "icici", "hdfc", "axis", "sbi", "yono",
        "amazon", "cred", "jar", "mobikwik"
    };
    for (auto k : keys) if (strstr(name, k)) return true;
    return false;
}

static void installKeyStoreCompatHook(JNIEnv *env) {
    LOGI("installKeyStoreCompatHook: begin");

    // 1) Reflectively install the AndroidKeyStore provider so Security.getProvider() is non-null.
    const char *provClasses[] = {
        "android.security.keystore2.AndroidKeyStoreProvider",
        "android.security.keystore.AndroidKeyStoreProvider"
    };
    for (const char *cls : provClasses) {
        jclass c = env->FindClass(cls);
        if (clearException(env) || !c) { continue; }
        jmethodID mid = env->GetStaticMethodID(c, "install", "()V");
        if (clearException(env) || !mid) { continue; }
        env->CallStaticVoidMethod(c, mid);
        bool e = clearException(env);
        LOGI("AndroidKeyStoreProvider.install() via %s -> ok=%d", cls, e ? 0 : 1);
        break;
    }

    // 2) Check provider presence.
    jclass secCls = env->FindClass("java/security/Security");
    jmethodID getProv = env->GetStaticMethodID(secCls, "getProvider",
        "(Ljava/lang/String;)Ljava/security/Provider;");
    jstring keyName = env->NewStringUTF("AndroidKeyStore");
    jobject prov = env->CallStaticObjectMethod(secCls, getProv, keyName);
    LOGI("Security.getProvider(AndroidKeyStore) -> %s", prov ? "present" : "NULL");
    clearException(env);

    // 3) Load and run the OTA hook.
    jstring jar = env->NewStringUTF("/system/framework/cos-keybox.jar");
    jclass dclCls = env->FindClass("dalvik/system/DexClassLoader");
    if (clearException(env) || !dclCls) { LOGE("DexClassLoader not found"); return; }
    jmethodID ctor = env->GetMethodID(dclCls, "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;)V");
    if (clearException(env) || !ctor) { LOGE("ctor missing"); return; }
    jclass clsLoaderCls = env->FindClass("java/lang/ClassLoader");
    jmethodID getSysCl = env->GetStaticMethodID(clsLoaderCls, "getSystemClassLoader",
        "()Ljava/lang/ClassLoader;");
    jobject sysCl = env->CallStaticObjectMethod(clsLoaderCls, getSysCl);
    if (clearException(env) || !sysCl) { LOGE("sysCL null"); return; }
    jobject loader = env->NewObject(dclCls, ctor, jar, nullptr, nullptr, sysCl);
    if (clearException(env) || !loader) { LOGE("DexClassLoader create failed"); return; }
    jmethodID loadCl = env->GetMethodID(clsLoaderCls, "loadClass",
        "(Ljava/lang/String;)Ljava/lang/Class;");
    jstring className = env->NewStringUTF("com.oplus.port.compat.KeyStoreCompatHook");
    jclass hookCls = (jclass) env->CallObjectMethod(loader, loadCl, className);
    if (clearException(env) || !hookCls) { LOGE("KeyStoreCompatHook load failed"); return; }
    jmethodID install = env->GetStaticMethodID(hookCls, "install", "(Z)V");
    if (clearException(env) || !install) { LOGE("install method missing"); return; }
    env->CallStaticVoidMethod(hookCls, install, JNI_TRUE);
    bool e2 = clearException(env);
    LOGI("KeyStoreCompatHook.install(true) -> threw=%d", e2 ? 1 : 0);
}

class KeyboxLoaderModule : public zygisk::ModuleBase {
public:
    void onLoad(zygisk::Api *api, JNIEnv *env) override {
        this->api = api; this->env = env;
        LOGI("onLoad: module loaded");
    }
    void preAppSpecialize(zygisk::AppSpecializeArgs *args) override {
        if (!args->nice_name) { g_load = false; return; }
        const char *name = env->GetStringUTFChars(args->nice_name, nullptr);
        g_load = wantProcess(name);
        LOGI("preAppSpecialize: %s -> target=%d", name ? name : "?", g_load ? 1 : 0);
        if (name) env->ReleaseStringUTFChars(args->nice_name, name);
    }
    void postAppSpecialize(const zygisk::AppSpecializeArgs *) override {
        if (g_load) installKeyStoreCompatHook(env);
    }
private:
    zygisk::Api *api;
    JNIEnv *env;
};

REGISTER_ZYGISK_MODULE(KeyboxLoaderModule)
