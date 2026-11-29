package com.coui.appcompat.poplist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class MenuRotationHelper$PhysicalHAlign {
    public static final MenuRotationHelper$PhysicalHAlign CENTER;
    public static final MenuRotationHelper$PhysicalHAlign LEFT;
    public static final MenuRotationHelper$PhysicalHAlign RIGHT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ MenuRotationHelper$PhysicalHAlign[] f3874a;

    static {
        MenuRotationHelper$PhysicalHAlign menuRotationHelper$PhysicalHAlign = new MenuRotationHelper$PhysicalHAlign("LEFT", 0);
        LEFT = menuRotationHelper$PhysicalHAlign;
        MenuRotationHelper$PhysicalHAlign menuRotationHelper$PhysicalHAlign2 = new MenuRotationHelper$PhysicalHAlign("CENTER", 1);
        CENTER = menuRotationHelper$PhysicalHAlign2;
        MenuRotationHelper$PhysicalHAlign menuRotationHelper$PhysicalHAlign3 = new MenuRotationHelper$PhysicalHAlign("RIGHT", 2);
        RIGHT = menuRotationHelper$PhysicalHAlign3;
        f3874a = new MenuRotationHelper$PhysicalHAlign[]{menuRotationHelper$PhysicalHAlign, menuRotationHelper$PhysicalHAlign2, menuRotationHelper$PhysicalHAlign3};
    }

    public static MenuRotationHelper$PhysicalHAlign valueOf(String str) {
        return (MenuRotationHelper$PhysicalHAlign) Enum.valueOf(MenuRotationHelper$PhysicalHAlign.class, str);
    }

    public static MenuRotationHelper$PhysicalHAlign[] values() {
        return (MenuRotationHelper$PhysicalHAlign[]) f3874a.clone();
    }
}
