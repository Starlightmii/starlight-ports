package com.coui.appcompat.seekbar.effect;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ConicLightEffectRenderer$ConicLightMode {
    public static final ConicLightEffectRenderer$ConicLightMode b;
    public static final ConicLightEffectRenderer$ConicLightMode c;
    public static final ConicLightEffectRenderer$ConicLightMode d;
    public static final /* synthetic */ ConicLightEffectRenderer$ConicLightMode[] e;

    static {
        ConicLightEffectRenderer$ConicLightMode conicLightEffectRenderer$ConicLightMode = new ConicLightEffectRenderer$ConicLightMode("OFF", 0);
        b = conicLightEffectRenderer$ConicLightMode;
        ConicLightEffectRenderer$ConicLightMode conicLightEffectRenderer$ConicLightMode2 = new ConicLightEffectRenderer$ConicLightMode("PLAYING", 1);
        c = conicLightEffectRenderer$ConicLightMode2;
        ConicLightEffectRenderer$ConicLightMode conicLightEffectRenderer$ConicLightMode3 = new ConicLightEffectRenderer$ConicLightMode("DRAGGING", 2);
        d = conicLightEffectRenderer$ConicLightMode3;
        ConicLightEffectRenderer$ConicLightMode[] conicLightEffectRenderer$ConicLightModeArr = {conicLightEffectRenderer$ConicLightMode, conicLightEffectRenderer$ConicLightMode2, conicLightEffectRenderer$ConicLightMode3};
        e = conicLightEffectRenderer$ConicLightModeArr;
        a.a(conicLightEffectRenderer$ConicLightModeArr);
    }

    public static ConicLightEffectRenderer$ConicLightMode valueOf(String str) {
        return (ConicLightEffectRenderer$ConicLightMode) Enum.valueOf(ConicLightEffectRenderer$ConicLightMode.class, str);
    }

    public static ConicLightEffectRenderer$ConicLightMode[] values() {
        return (ConicLightEffectRenderer$ConicLightMode[]) e.clone();
    }
}
