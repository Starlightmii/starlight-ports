package com.oplus.coreapp.appfeature;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AppFeatureCache$CACHE_MODE {
    public static final AppFeatureCache$CACHE_MODE CACHE_AND_DB;
    public static final AppFeatureCache$CACHE_MODE CACHE_INVAILD;
    public static final AppFeatureCache$CACHE_MODE CACHE_ONLY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AppFeatureCache$CACHE_MODE[] f7371a;

    static {
        AppFeatureCache$CACHE_MODE appFeatureCache$CACHE_MODE = new AppFeatureCache$CACHE_MODE("CACHE_ONLY", 0);
        CACHE_ONLY = appFeatureCache$CACHE_MODE;
        AppFeatureCache$CACHE_MODE appFeatureCache$CACHE_MODE2 = new AppFeatureCache$CACHE_MODE("CACHE_AND_DB", 1);
        CACHE_AND_DB = appFeatureCache$CACHE_MODE2;
        AppFeatureCache$CACHE_MODE appFeatureCache$CACHE_MODE3 = new AppFeatureCache$CACHE_MODE("CACHE_INVAILD", 2);
        CACHE_INVAILD = appFeatureCache$CACHE_MODE3;
        f7371a = new AppFeatureCache$CACHE_MODE[]{appFeatureCache$CACHE_MODE, appFeatureCache$CACHE_MODE2, appFeatureCache$CACHE_MODE3};
    }

    public static AppFeatureCache$CACHE_MODE valueOf(String str) {
        return (AppFeatureCache$CACHE_MODE) Enum.valueOf(AppFeatureCache$CACHE_MODE.class, str);
    }

    public static AppFeatureCache$CACHE_MODE[] values() {
        return (AppFeatureCache$CACHE_MODE[]) f7371a.clone();
    }
}
