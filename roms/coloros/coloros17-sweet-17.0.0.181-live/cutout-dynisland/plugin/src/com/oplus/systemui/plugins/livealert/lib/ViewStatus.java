package com.oplus.systemui.plugins.livealert.lib;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ViewStatus {
    public static final ViewStatus b;
    public static final ViewStatus c;
    public static final /* synthetic */ ViewStatus[] d;

    static {
        ViewStatus viewStatus = new ViewStatus("WHITE_STATUS", 0);
        b = viewStatus;
        ViewStatus viewStatus2 = new ViewStatus("HOLE_STATUS", 1);
        c = viewStatus2;
        ViewStatus[] viewStatusArr = {viewStatus, viewStatus2};
        d = viewStatusArr;
        kotlin.enums.a.a(viewStatusArr);
    }

    public static ViewStatus valueOf(String str) {
        return (ViewStatus) Enum.valueOf(ViewStatus.class, str);
    }

    public static ViewStatus[] values() {
        return (ViewStatus[]) d.clone();
    }
}
