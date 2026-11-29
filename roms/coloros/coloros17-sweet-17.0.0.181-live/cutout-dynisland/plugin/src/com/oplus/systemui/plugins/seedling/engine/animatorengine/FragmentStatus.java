package com.oplus.systemui.plugins.seedling.engine.animatorengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentStatus {
    public static final FragmentStatus b;
    public static final FragmentStatus c;
    public static final FragmentStatus d;
    public static final FragmentStatus e;
    public static final FragmentStatus f;
    public static final /* synthetic */ FragmentStatus[] g;

    static {
        FragmentStatus fragmentStatus = new FragmentStatus("WAIT", 0);
        b = fragmentStatus;
        FragmentStatus fragmentStatus2 = new FragmentStatus("START", 1);
        c = fragmentStatus2;
        FragmentStatus fragmentStatus3 = new FragmentStatus("END", 2);
        d = fragmentStatus3;
        FragmentStatus fragmentStatus4 = new FragmentStatus("CANCEL", 3);
        e = fragmentStatus4;
        FragmentStatus fragmentStatus5 = new FragmentStatus("UNKNOWN", 4);
        f = fragmentStatus5;
        FragmentStatus[] fragmentStatusArr = {fragmentStatus, fragmentStatus2, fragmentStatus3, fragmentStatus4, fragmentStatus5};
        g = fragmentStatusArr;
        kotlin.enums.a.a(fragmentStatusArr);
    }

    public static FragmentStatus valueOf(String str) {
        return (FragmentStatus) Enum.valueOf(FragmentStatus.class, str);
    }

    public static FragmentStatus[] values() {
        return (FragmentStatus[]) g.clone();
    }
}
