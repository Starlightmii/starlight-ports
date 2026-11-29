package com.oplus.systemui.plugins.seedling.statemachine.event;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatorStatus {
    public static final AnimatorStatus b;
    public static final AnimatorStatus c;
    public static final AnimatorStatus d;
    public static final /* synthetic */ AnimatorStatus[] e;

    static {
        AnimatorStatus animatorStatus = new AnimatorStatus("START", 0);
        b = animatorStatus;
        AnimatorStatus animatorStatus2 = new AnimatorStatus("END", 1);
        c = animatorStatus2;
        AnimatorStatus animatorStatus3 = new AnimatorStatus("CANCEL", 2);
        d = animatorStatus3;
        AnimatorStatus[] animatorStatusArr = {animatorStatus, animatorStatus2, animatorStatus3};
        e = animatorStatusArr;
        kotlin.enums.a.a(animatorStatusArr);
    }

    public static AnimatorStatus valueOf(String str) {
        return (AnimatorStatus) Enum.valueOf(AnimatorStatus.class, str);
    }

    public static AnimatorStatus[] values() {
        return (AnimatorStatus[]) e.clone();
    }
}
