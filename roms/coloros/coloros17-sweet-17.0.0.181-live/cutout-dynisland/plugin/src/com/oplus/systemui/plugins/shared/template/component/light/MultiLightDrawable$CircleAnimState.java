package com.oplus.systemui.plugins.shared.template.component.light;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class MultiLightDrawable$CircleAnimState {
    public static final MultiLightDrawable$CircleAnimState b;
    public static final MultiLightDrawable$CircleAnimState c;
    public static final MultiLightDrawable$CircleAnimState d;
    public static final MultiLightDrawable$CircleAnimState e;
    public static final MultiLightDrawable$CircleAnimState f;
    public static final /* synthetic */ MultiLightDrawable$CircleAnimState[] g;

    static {
        MultiLightDrawable$CircleAnimState multiLightDrawable$CircleAnimState = new MultiLightDrawable$CircleAnimState("IDLE", 0);
        b = multiLightDrawable$CircleAnimState;
        MultiLightDrawable$CircleAnimState multiLightDrawable$CircleAnimState2 = new MultiLightDrawable$CircleAnimState("RUNNING", 1);
        c = multiLightDrawable$CircleAnimState2;
        MultiLightDrawable$CircleAnimState multiLightDrawable$CircleAnimState3 = new MultiLightDrawable$CircleAnimState("PAUSED", 2);
        d = multiLightDrawable$CircleAnimState3;
        MultiLightDrawable$CircleAnimState multiLightDrawable$CircleAnimState4 = new MultiLightDrawable$CircleAnimState("FINISHED", 3);
        e = multiLightDrawable$CircleAnimState4;
        MultiLightDrawable$CircleAnimState multiLightDrawable$CircleAnimState5 = new MultiLightDrawable$CircleAnimState("CANCELLING", 4);
        f = multiLightDrawable$CircleAnimState5;
        MultiLightDrawable$CircleAnimState[] multiLightDrawable$CircleAnimStateArr = {multiLightDrawable$CircleAnimState, multiLightDrawable$CircleAnimState2, multiLightDrawable$CircleAnimState3, multiLightDrawable$CircleAnimState4, multiLightDrawable$CircleAnimState5};
        g = multiLightDrawable$CircleAnimStateArr;
        kotlin.enums.a.a(multiLightDrawable$CircleAnimStateArr);
    }

    public static MultiLightDrawable$CircleAnimState valueOf(String str) {
        return (MultiLightDrawable$CircleAnimState) Enum.valueOf(MultiLightDrawable$CircleAnimState.class, str);
    }

    public static MultiLightDrawable$CircleAnimState[] values() {
        return (MultiLightDrawable$CircleAnimState[]) g.clone();
    }
}
