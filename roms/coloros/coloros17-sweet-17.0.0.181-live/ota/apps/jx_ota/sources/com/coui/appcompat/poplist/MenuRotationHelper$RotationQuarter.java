package com.coui.appcompat.poplist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class MenuRotationHelper$RotationQuarter {
    public static final MenuRotationHelper$RotationQuarter DEG_270;
    public static final MenuRotationHelper$RotationQuarter DEG_90;
    public static final MenuRotationHelper$RotationQuarter NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ MenuRotationHelper$RotationQuarter[] f3875a;

    static {
        MenuRotationHelper$RotationQuarter menuRotationHelper$RotationQuarter = new MenuRotationHelper$RotationQuarter("NONE", 0);
        NONE = menuRotationHelper$RotationQuarter;
        MenuRotationHelper$RotationQuarter menuRotationHelper$RotationQuarter2 = new MenuRotationHelper$RotationQuarter("DEG_90", 1);
        DEG_90 = menuRotationHelper$RotationQuarter2;
        MenuRotationHelper$RotationQuarter menuRotationHelper$RotationQuarter3 = new MenuRotationHelper$RotationQuarter("DEG_270", 2);
        DEG_270 = menuRotationHelper$RotationQuarter3;
        f3875a = new MenuRotationHelper$RotationQuarter[]{menuRotationHelper$RotationQuarter, menuRotationHelper$RotationQuarter2, menuRotationHelper$RotationQuarter3};
    }

    public static MenuRotationHelper$RotationQuarter tryParseQuarter(float f3) {
        if (Float.isFinite(f3)) {
            float f10 = ((f3 % 360.0f) + 360.0f) % 360.0f;
            float f11 = f10 % 90.0f;
            if (f11 < 0.05f || f11 > 89.95f) {
                if (!Float.isFinite(f3)) {
                    f10 = 0.0f;
                } else if (f10 > 180.0f) {
                    f10 -= 360.0f;
                }
                if (Math.abs(f10) <= 0.05f) {
                    return NONE;
                }
                if (Math.abs(Math.abs(f10) - 90.0f) < 1.0f) {
                    return f10 > 0.0f ? DEG_90 : DEG_270;
                }
            }
        }
        return null;
    }

    public static MenuRotationHelper$RotationQuarter valueOf(String str) {
        return (MenuRotationHelper$RotationQuarter) Enum.valueOf(MenuRotationHelper$RotationQuarter.class, str);
    }

    public static MenuRotationHelper$RotationQuarter[] values() {
        return (MenuRotationHelper$RotationQuarter[]) f3875a.clone();
    }

    public boolean allowsExpandableSubMenu() {
        return this == NONE;
    }

    public boolean isNonZeroRotation() {
        return this != NONE;
    }

    public boolean isOrthogonalForLocate() {
        return this == DEG_90 || this == DEG_270;
    }

    public int toDisplayDegrees() {
        int iOrdinal = ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? 0 : 270;
        }
        return 90;
    }
}
