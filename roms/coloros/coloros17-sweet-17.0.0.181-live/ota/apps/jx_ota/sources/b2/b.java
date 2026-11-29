package b2;

import com.coui.appcompat.effect.COUIMaterialThemeBlurEffect$ThemeBlurEffectType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[COUIMaterialThemeBlurEffect$ThemeBlurEffectType.values().length];
        try {
            iArr[COUIMaterialThemeBlurEffect$ThemeBlurEffectType.TYPE_FRAMEWORK_FAB.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[COUIMaterialThemeBlurEffect$ThemeBlurEffectType.TYPE_CONTENT_PRIMARY_BUTTON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[COUIMaterialThemeBlurEffect$ThemeBlurEffectType.TYPE_FRAMEWORK_DISABLED_FAB.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[COUIMaterialThemeBlurEffect$ThemeBlurEffectType.TYPE_CONTENT_DISABLED_PRIMARY_BUTTON.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[COUIMaterialThemeBlurEffect$ThemeBlurEffectType.TYPE_NO_EFFECT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
