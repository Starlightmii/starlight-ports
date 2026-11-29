package com.oplus.drs.core.upload.executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UploadOutcome$AppErrorType {
    public static final UploadOutcome$AppErrorType BAD_REQUEST;
    public static final UploadOutcome$AppErrorType BUSINESS_REJECT;
    public static final UploadOutcome$AppErrorType FORBIDDEN;
    public static final UploadOutcome$AppErrorType NOT_FOUND;
    public static final UploadOutcome$AppErrorType PAYLOAD_TOO_LARGE;
    public static final UploadOutcome$AppErrorType RATE_LIMITED;
    public static final UploadOutcome$AppErrorType SERVER_BUSY;
    public static final UploadOutcome$AppErrorType SERVER_ERROR;
    public static final UploadOutcome$AppErrorType UNAUTHORIZED;
    public static final UploadOutcome$AppErrorType UNKNOWN_APP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UploadOutcome$AppErrorType[] f7558a;

    static {
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType = new UploadOutcome$AppErrorType("BAD_REQUEST", 0);
        BAD_REQUEST = uploadOutcome$AppErrorType;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType2 = new UploadOutcome$AppErrorType("UNAUTHORIZED", 1);
        UNAUTHORIZED = uploadOutcome$AppErrorType2;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType3 = new UploadOutcome$AppErrorType("FORBIDDEN", 2);
        FORBIDDEN = uploadOutcome$AppErrorType3;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType4 = new UploadOutcome$AppErrorType("NOT_FOUND", 3);
        NOT_FOUND = uploadOutcome$AppErrorType4;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType5 = new UploadOutcome$AppErrorType("PAYLOAD_TOO_LARGE", 4);
        PAYLOAD_TOO_LARGE = uploadOutcome$AppErrorType5;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType6 = new UploadOutcome$AppErrorType("RATE_LIMITED", 5);
        RATE_LIMITED = uploadOutcome$AppErrorType6;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType7 = new UploadOutcome$AppErrorType("SERVER_ERROR", 6);
        SERVER_ERROR = uploadOutcome$AppErrorType7;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType8 = new UploadOutcome$AppErrorType("SERVER_BUSY", 7);
        SERVER_BUSY = uploadOutcome$AppErrorType8;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType9 = new UploadOutcome$AppErrorType("BUSINESS_REJECT", 8);
        BUSINESS_REJECT = uploadOutcome$AppErrorType9;
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType10 = new UploadOutcome$AppErrorType("UNKNOWN_APP", 9);
        UNKNOWN_APP = uploadOutcome$AppErrorType10;
        f7558a = new UploadOutcome$AppErrorType[]{uploadOutcome$AppErrorType, uploadOutcome$AppErrorType2, uploadOutcome$AppErrorType3, uploadOutcome$AppErrorType4, uploadOutcome$AppErrorType5, uploadOutcome$AppErrorType6, uploadOutcome$AppErrorType7, uploadOutcome$AppErrorType8, uploadOutcome$AppErrorType9, uploadOutcome$AppErrorType10};
    }

    public static UploadOutcome$AppErrorType valueOf(String str) {
        return (UploadOutcome$AppErrorType) Enum.valueOf(UploadOutcome$AppErrorType.class, str);
    }

    public static UploadOutcome$AppErrorType[] values() {
        return (UploadOutcome$AppErrorType[]) f7558a.clone();
    }
}
