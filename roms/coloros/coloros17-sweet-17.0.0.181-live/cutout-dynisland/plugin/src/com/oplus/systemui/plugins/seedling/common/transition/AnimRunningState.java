package com.oplus.systemui.plugins.seedling.common.transition;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimRunningState {
    public static final AnimRunningState b;
    public static final AnimRunningState c;
    public static final AnimRunningState d;
    public static final /* synthetic */ AnimRunningState[] e;

    /* JADX INFO: Fake field, exist only in values array */
    AnimRunningState EF0;

    static {
        AnimRunningState animRunningState = new AnimRunningState("NONE", 0);
        AnimRunningState animRunningState2 = new AnimRunningState("STARTING", 1);
        b = animRunningState2;
        AnimRunningState animRunningState3 = new AnimRunningState("STOPPED", 2);
        c = animRunningState3;
        AnimRunningState animRunningState4 = new AnimRunningState("CANCELLED", 3);
        d = animRunningState4;
        AnimRunningState[] animRunningStateArr = {animRunningState, animRunningState2, animRunningState3, animRunningState4};
        e = animRunningStateArr;
        kotlin.enums.a.a(animRunningStateArr);
    }

    public static AnimRunningState valueOf(String str) {
        return (AnimRunningState) Enum.valueOf(AnimRunningState.class, str);
    }

    public static AnimRunningState[] values() {
        return (AnimRunningState[]) e.clone();
    }
}
