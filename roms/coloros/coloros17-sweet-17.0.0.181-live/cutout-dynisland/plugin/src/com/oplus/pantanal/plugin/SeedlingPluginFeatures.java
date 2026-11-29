package com.oplus.pantanal.plugin;

/* JADX INFO: loaded from: classes2.dex */
public final class SeedlingPluginFeatures {
    public static final int FEATURE_INIT_SDK_WITH_USER_CONTEXT = 1;
    public static final int FEATURE_PLUGIN_EXCHANGE_GIT_COMMIT_HASH = 2;
    public static final int FEATURE_PLUGIN_FOR_TEST = 10000;
    public static final int FEATURE_PLUGIN_INIT_IN_CHILD_THREAD = 4;
    public static final int FEATURE_PLUGIN_SUPPORT_NOTIFY_GAS_BLUR = 3;
    public static final int FEATURE_SDK_INTERNAL_INIT_CALLBACK = 0;
    public static final SeedlingPluginFeatures INSTANCE = new SeedlingPluginFeatures();

    private SeedlingPluginFeatures() {
    }
}
