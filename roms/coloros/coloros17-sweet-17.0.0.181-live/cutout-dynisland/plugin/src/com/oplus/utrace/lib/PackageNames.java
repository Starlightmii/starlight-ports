package com.oplus.utrace.lib;

/* JADX INFO: loaded from: classes.dex */
public final class PackageNames {
    public static final String UMS = "com.oplus.pantanal.ums";
    public static final String UTRACE_APP = "com.oplus.utrace";
    public static final PackageNames INSTANCE = new PackageNames();
    public static final String UTRACE_MGR = "com.oplus.utrace.agent";
    private static final String[] CORE_APPS = {UTRACE_MGR, "com.oplus.pantanal.ums"};
    private static final String[] UTRACE_DEMO_APPS = {"com.oplus.utrace", UTRACE_MGR};
    public static final String SCENE_SERVICE = "com.coloros.sceneservice";
    public static final String METIS = "com.oplus.metis";
    public static final String LAUNCHER = "com.android.launcher";
    public static final String ASSISTANT_SCREEN = "com.coloros.assistantscreen";
    public static final String SYSTEM_UI = "com.android.systemui";
    public static final String SECONDARY_HOME = "com.oplus.secondaryhome";
    private static final String[] KEY_APPS = {"com.oplus.utrace", UTRACE_MGR, "com.oplus.pantanal.ums", SCENE_SERVICE, METIS, LAUNCHER, ASSISTANT_SCREEN, SYSTEM_UI, SECONDARY_HOME};
    private static final String[] KEY_NEED_PROXY_APP = {UTRACE_MGR, LAUNCHER, ASSISTANT_SCREEN, SYSTEM_UI, SECONDARY_HOME};

    private PackageNames() {
    }

    public final String[] getCORE_APPS() {
        return CORE_APPS;
    }

    public final String[] getKEY_APPS() {
        return KEY_APPS;
    }

    public final String[] getKEY_NEED_PROXY_APP() {
        return KEY_NEED_PROXY_APP;
    }

    public final String[] getUTRACE_DEMO_APPS() {
        return UTRACE_DEMO_APPS;
    }
}
