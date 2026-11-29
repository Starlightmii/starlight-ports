package com.coui.responsiveui.config;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UIConfig$WindowType {
    public static final UIConfig$WindowType LARGE;
    public static final UIConfig$WindowType MEDIUM;
    public static final UIConfig$WindowType SMALL;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UIConfig$WindowType[] f4901a;

    static {
        UIConfig$WindowType uIConfig$WindowType = new UIConfig$WindowType("SMALL", 0);
        SMALL = uIConfig$WindowType;
        UIConfig$WindowType uIConfig$WindowType2 = new UIConfig$WindowType("MEDIUM", 1);
        MEDIUM = uIConfig$WindowType2;
        UIConfig$WindowType uIConfig$WindowType3 = new UIConfig$WindowType("LARGE", 2);
        LARGE = uIConfig$WindowType3;
        f4901a = new UIConfig$WindowType[]{uIConfig$WindowType, uIConfig$WindowType2, uIConfig$WindowType3};
    }

    public static UIConfig$WindowType valueOf(String str) {
        return (UIConfig$WindowType) Enum.valueOf(UIConfig$WindowType.class, str);
    }

    public static UIConfig$WindowType[] values() {
        return (UIConfig$WindowType[]) f4901a.clone();
    }
}
