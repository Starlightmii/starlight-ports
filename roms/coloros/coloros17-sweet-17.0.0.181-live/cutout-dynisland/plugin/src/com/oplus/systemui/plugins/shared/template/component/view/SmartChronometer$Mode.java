package com.oplus.systemui.plugins.shared.template.component.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SmartChronometer$Mode {
    public static final SmartChronometer$Mode b;
    public static final SmartChronometer$Mode c;
    public static final SmartChronometer$Mode d;
    public static final /* synthetic */ SmartChronometer$Mode[] e;

    static {
        SmartChronometer$Mode smartChronometer$Mode = new SmartChronometer$Mode("PLAIN_TEXT", 0);
        b = smartChronometer$Mode;
        SmartChronometer$Mode smartChronometer$Mode2 = new SmartChronometer$Mode("COUNT_UP", 1);
        c = smartChronometer$Mode2;
        SmartChronometer$Mode smartChronometer$Mode3 = new SmartChronometer$Mode("COUNT_DOWN", 2);
        d = smartChronometer$Mode3;
        SmartChronometer$Mode[] smartChronometer$ModeArr = {smartChronometer$Mode, smartChronometer$Mode2, smartChronometer$Mode3};
        e = smartChronometer$ModeArr;
        kotlin.enums.a.a(smartChronometer$ModeArr);
    }

    public static SmartChronometer$Mode valueOf(String str) {
        return (SmartChronometer$Mode) Enum.valueOf(SmartChronometer$Mode.class, str);
    }

    public static SmartChronometer$Mode[] values() {
        return (SmartChronometer$Mode[]) e.clone();
    }
}
