package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ButtonListModel$LayoutMode {
    public static final ButtonListModel$LayoutMode b;
    public static final ButtonListModel$LayoutMode c;
    public static final ButtonListModel$LayoutMode d;
    public static final ButtonListModel$LayoutMode e;
    public static final /* synthetic */ ButtonListModel$LayoutMode[] f;

    static {
        ButtonListModel$LayoutMode buttonListModel$LayoutMode = new ButtonListModel$LayoutMode("DEFAULT", 0);
        b = buttonListModel$LayoutMode;
        ButtonListModel$LayoutMode buttonListModel$LayoutMode2 = new ButtonListModel$LayoutMode("EQUAL", 1);
        c = buttonListModel$LayoutMode2;
        ButtonListModel$LayoutMode buttonListModel$LayoutMode3 = new ButtonListModel$LayoutMode("SYMMETRIC", 2);
        d = buttonListModel$LayoutMode3;
        ButtonListModel$LayoutMode buttonListModel$LayoutMode4 = new ButtonListModel$LayoutMode("CUSTOM", 3);
        e = buttonListModel$LayoutMode4;
        ButtonListModel$LayoutMode[] buttonListModel$LayoutModeArr = {buttonListModel$LayoutMode, buttonListModel$LayoutMode2, buttonListModel$LayoutMode3, buttonListModel$LayoutMode4};
        f = buttonListModel$LayoutModeArr;
        kotlin.enums.a.a(buttonListModel$LayoutModeArr);
    }

    public static ButtonListModel$LayoutMode valueOf(String str) {
        return (ButtonListModel$LayoutMode) Enum.valueOf(ButtonListModel$LayoutMode.class, str);
    }

    public static ButtonListModel$LayoutMode[] values() {
        return (ButtonListModel$LayoutMode[]) f.clone();
    }
}
