package com.platform.account.net.netrequest.uc;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class Status {
    public static final Status CANCELED;
    public static final Status ERROR;
    public static final Status LOADING;
    public static final Status START;
    public static final Status SUCCESS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Status[] f8408a;

    static {
        Status status = new Status(Constants.REPAIR_RESULT_SUCCESS, 0);
        SUCCESS = status;
        Status status2 = new Status("ERROR", 1);
        ERROR = status2;
        Status status3 = new Status("LOADING", 2);
        LOADING = status3;
        Status status4 = new Status("START", 3);
        START = status4;
        Status status5 = new Status("CANCELED", 4);
        CANCELED = status5;
        f8408a = new Status[]{status, status2, status3, status4, status5};
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public static Status[] values() {
        return (Status[]) f8408a.clone();
    }
}
