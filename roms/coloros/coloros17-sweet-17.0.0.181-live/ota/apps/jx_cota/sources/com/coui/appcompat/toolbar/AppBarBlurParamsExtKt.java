package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final class AppBarBlurParamsExtKt {
    private static final AppBarBlurParams appBarBlurParamsDefault = new AppBarBlurParams(25.0f, 0.0f, 3.0f, 0.0f, 0.3f, 1.0f, 0.0f, 0.4f, 1.0f);

    public static final AppBarBlurParams get(AppBarBlurParams.Companion companion) {
        ka.i.e(companion, "<this>");
        return appBarBlurParamsDefault;
    }

    public static /* synthetic */ AppBarBlurParams get$default(AppBarBlurParams.Companion companion, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(AppBarBlurParams appBarBlurParams, Object obj, ja.l lVar) {
        ka.i.e(appBarBlurParams, "<this>");
        ka.i.e(obj, "owner");
        ka.i.e(lVar, "listener");
    }

    public static final AppBarBlurParams get(AppBarBlurParams.Companion companion, String str, String str2) {
        ka.i.e(companion, "<this>");
        ka.i.e(str, "instanceKey");
        return appBarBlurParamsDefault;
    }
}
