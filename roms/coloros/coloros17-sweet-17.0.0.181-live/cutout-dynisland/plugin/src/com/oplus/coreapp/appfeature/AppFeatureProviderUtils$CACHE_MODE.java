package com.oplus.coreapp.appfeature;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AppFeatureProviderUtils$CACHE_MODE {
    public static final AppFeatureProviderUtils$CACHE_MODE b;
    public static final AppFeatureProviderUtils$CACHE_MODE c;
    public static final /* synthetic */ AppFeatureProviderUtils$CACHE_MODE[] d;

    static {
        AppFeatureProviderUtils$CACHE_MODE appFeatureProviderUtils$CACHE_MODE = new AppFeatureProviderUtils$CACHE_MODE("CACHE_ONLY", 0);
        b = appFeatureProviderUtils$CACHE_MODE;
        AppFeatureProviderUtils$CACHE_MODE appFeatureProviderUtils$CACHE_MODE2 = new AppFeatureProviderUtils$CACHE_MODE("CACHE_AND_DB", 1);
        c = appFeatureProviderUtils$CACHE_MODE2;
        d = new AppFeatureProviderUtils$CACHE_MODE[]{appFeatureProviderUtils$CACHE_MODE, appFeatureProviderUtils$CACHE_MODE2};
    }

    public static AppFeatureProviderUtils$CACHE_MODE valueOf(String str) {
        return (AppFeatureProviderUtils$CACHE_MODE) Enum.valueOf(AppFeatureProviderUtils$CACHE_MODE.class, str);
    }

    public static AppFeatureProviderUtils$CACHE_MODE[] values() {
        return (AppFeatureProviderUtils$CACHE_MODE[]) d.clone();
    }
}
