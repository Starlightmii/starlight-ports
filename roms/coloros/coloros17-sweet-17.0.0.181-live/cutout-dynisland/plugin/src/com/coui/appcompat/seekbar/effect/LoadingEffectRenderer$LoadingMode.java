package com.coui.appcompat.seekbar.effect;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LoadingEffectRenderer$LoadingMode {
    public static final LoadingEffectRenderer$LoadingMode b;
    public static final LoadingEffectRenderer$LoadingMode c;
    public static final LoadingEffectRenderer$LoadingMode d;
    public static final /* synthetic */ LoadingEffectRenderer$LoadingMode[] e;

    static {
        LoadingEffectRenderer$LoadingMode loadingEffectRenderer$LoadingMode = new LoadingEffectRenderer$LoadingMode("NONE", 0);
        b = loadingEffectRenderer$LoadingMode;
        LoadingEffectRenderer$LoadingMode loadingEffectRenderer$LoadingMode2 = new LoadingEffectRenderer$LoadingMode("INITIAL", 1);
        c = loadingEffectRenderer$LoadingMode2;
        LoadingEffectRenderer$LoadingMode loadingEffectRenderer$LoadingMode3 = new LoadingEffectRenderer$LoadingMode("BUFFERING", 2);
        d = loadingEffectRenderer$LoadingMode3;
        LoadingEffectRenderer$LoadingMode[] loadingEffectRenderer$LoadingModeArr = {loadingEffectRenderer$LoadingMode, loadingEffectRenderer$LoadingMode2, loadingEffectRenderer$LoadingMode3};
        e = loadingEffectRenderer$LoadingModeArr;
        a.a(loadingEffectRenderer$LoadingModeArr);
    }

    public static LoadingEffectRenderer$LoadingMode valueOf(String str) {
        return (LoadingEffectRenderer$LoadingMode) Enum.valueOf(LoadingEffectRenderer$LoadingMode.class, str);
    }

    public static LoadingEffectRenderer$LoadingMode[] values() {
        return (LoadingEffectRenderer$LoadingMode[]) e.clone();
    }
}
