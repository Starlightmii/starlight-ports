package com.coui.appcompat.effect;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/coui/appcompat/effect/COUIMaterialThemeBlurEffect$ThemeBlurEffectType", "", "Lcom/coui/appcompat/effect/COUIMaterialThemeBlurEffect$ThemeBlurEffectType;", "TYPE_NO_EFFECT", "TYPE_FRAMEWORK_FAB", "TYPE_FRAMEWORK_DISABLED_FAB", "TYPE_CONTENT_PRIMARY_BUTTON", "TYPE_CONTENT_DISABLED_PRIMARY_BUTTON", "coui-support-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class COUIMaterialThemeBlurEffect$ThemeBlurEffectType {
    public static final COUIMaterialThemeBlurEffect$ThemeBlurEffectType TYPE_CONTENT_DISABLED_PRIMARY_BUTTON;
    public static final COUIMaterialThemeBlurEffect$ThemeBlurEffectType TYPE_CONTENT_PRIMARY_BUTTON;
    public static final COUIMaterialThemeBlurEffect$ThemeBlurEffectType TYPE_FRAMEWORK_DISABLED_FAB;
    public static final COUIMaterialThemeBlurEffect$ThemeBlurEffectType TYPE_FRAMEWORK_FAB;
    public static final COUIMaterialThemeBlurEffect$ThemeBlurEffectType TYPE_NO_EFFECT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ COUIMaterialThemeBlurEffect$ThemeBlurEffectType[] f3598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f3599b;

    static {
        COUIMaterialThemeBlurEffect$ThemeBlurEffectType cOUIMaterialThemeBlurEffect$ThemeBlurEffectType = new COUIMaterialThemeBlurEffect$ThemeBlurEffectType("TYPE_NO_EFFECT", 0);
        TYPE_NO_EFFECT = cOUIMaterialThemeBlurEffect$ThemeBlurEffectType;
        COUIMaterialThemeBlurEffect$ThemeBlurEffectType cOUIMaterialThemeBlurEffect$ThemeBlurEffectType2 = new COUIMaterialThemeBlurEffect$ThemeBlurEffectType("TYPE_FRAMEWORK_FAB", 1);
        TYPE_FRAMEWORK_FAB = cOUIMaterialThemeBlurEffect$ThemeBlurEffectType2;
        COUIMaterialThemeBlurEffect$ThemeBlurEffectType cOUIMaterialThemeBlurEffect$ThemeBlurEffectType3 = new COUIMaterialThemeBlurEffect$ThemeBlurEffectType("TYPE_FRAMEWORK_DISABLED_FAB", 2);
        TYPE_FRAMEWORK_DISABLED_FAB = cOUIMaterialThemeBlurEffect$ThemeBlurEffectType3;
        COUIMaterialThemeBlurEffect$ThemeBlurEffectType cOUIMaterialThemeBlurEffect$ThemeBlurEffectType4 = new COUIMaterialThemeBlurEffect$ThemeBlurEffectType("TYPE_CONTENT_PRIMARY_BUTTON", 3);
        TYPE_CONTENT_PRIMARY_BUTTON = cOUIMaterialThemeBlurEffect$ThemeBlurEffectType4;
        COUIMaterialThemeBlurEffect$ThemeBlurEffectType cOUIMaterialThemeBlurEffect$ThemeBlurEffectType5 = new COUIMaterialThemeBlurEffect$ThemeBlurEffectType("TYPE_CONTENT_DISABLED_PRIMARY_BUTTON", 4);
        TYPE_CONTENT_DISABLED_PRIMARY_BUTTON = cOUIMaterialThemeBlurEffect$ThemeBlurEffectType5;
        COUIMaterialThemeBlurEffect$ThemeBlurEffectType[] cOUIMaterialThemeBlurEffect$ThemeBlurEffectTypeArr = {cOUIMaterialThemeBlurEffect$ThemeBlurEffectType, cOUIMaterialThemeBlurEffect$ThemeBlurEffectType2, cOUIMaterialThemeBlurEffect$ThemeBlurEffectType3, cOUIMaterialThemeBlurEffect$ThemeBlurEffectType4, cOUIMaterialThemeBlurEffect$ThemeBlurEffectType5};
        f3598a = cOUIMaterialThemeBlurEffect$ThemeBlurEffectTypeArr;
        f3599b = b.a(cOUIMaterialThemeBlurEffect$ThemeBlurEffectTypeArr);
    }

    public static a getEntries() {
        return f3599b;
    }

    public static COUIMaterialThemeBlurEffect$ThemeBlurEffectType valueOf(String str) {
        return (COUIMaterialThemeBlurEffect$ThemeBlurEffectType) Enum.valueOf(COUIMaterialThemeBlurEffect$ThemeBlurEffectType.class, str);
    }

    public static COUIMaterialThemeBlurEffect$ThemeBlurEffectType[] values() {
        return (COUIMaterialThemeBlurEffect$ThemeBlurEffectType[]) f3598a.clone();
    }
}
