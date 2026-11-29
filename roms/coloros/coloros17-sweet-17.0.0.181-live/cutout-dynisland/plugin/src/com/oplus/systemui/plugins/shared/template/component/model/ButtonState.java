package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ButtonState {
    public static final ButtonState b;
    public static final ButtonState c;
    public static final ButtonState d;
    public static final ButtonState e;
    public static final ButtonState f;
    public static final /* synthetic */ ButtonState[] g;

    static {
        ButtonState buttonState = new ButtonState("ON", 0);
        b = buttonState;
        ButtonState buttonState2 = new ButtonState("OFF", 1);
        c = buttonState2;
        ButtonState buttonState3 = new ButtonState("DISABLE", 2);
        d = buttonState3;
        ButtonState buttonState4 = new ButtonState("ON_DISABLE", 3);
        e = buttonState4;
        ButtonState buttonState5 = new ButtonState("DEFAULT", 4);
        f = buttonState5;
        ButtonState[] buttonStateArr = {buttonState, buttonState2, buttonState3, buttonState4, buttonState5};
        g = buttonStateArr;
        kotlin.enums.a.a(buttonStateArr);
    }

    public static ButtonState valueOf(String str) {
        return (ButtonState) Enum.valueOf(ButtonState.class, str);
    }

    public static ButtonState[] values() {
        return (ButtonState[]) g.clone();
    }
}
