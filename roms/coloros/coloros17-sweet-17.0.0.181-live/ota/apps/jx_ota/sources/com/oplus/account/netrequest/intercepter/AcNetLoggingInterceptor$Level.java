package com.oplus.account.netrequest.intercepter;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AcNetLoggingInterceptor$Level {
    public static final AcNetLoggingInterceptor$Level BASIC;
    public static final AcNetLoggingInterceptor$Level BODY;
    public static final AcNetLoggingInterceptor$Level HEADERS;
    public static final AcNetLoggingInterceptor$Level NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AcNetLoggingInterceptor$Level[] f7198a;

    static {
        AcNetLoggingInterceptor$Level acNetLoggingInterceptor$Level = new AcNetLoggingInterceptor$Level("NONE", 0);
        NONE = acNetLoggingInterceptor$Level;
        AcNetLoggingInterceptor$Level acNetLoggingInterceptor$Level2 = new AcNetLoggingInterceptor$Level("BASIC", 1);
        BASIC = acNetLoggingInterceptor$Level2;
        AcNetLoggingInterceptor$Level acNetLoggingInterceptor$Level3 = new AcNetLoggingInterceptor$Level("HEADERS", 2);
        HEADERS = acNetLoggingInterceptor$Level3;
        AcNetLoggingInterceptor$Level acNetLoggingInterceptor$Level4 = new AcNetLoggingInterceptor$Level("BODY", 3);
        BODY = acNetLoggingInterceptor$Level4;
        f7198a = new AcNetLoggingInterceptor$Level[]{acNetLoggingInterceptor$Level, acNetLoggingInterceptor$Level2, acNetLoggingInterceptor$Level3, acNetLoggingInterceptor$Level4};
    }

    public static AcNetLoggingInterceptor$Level valueOf(String str) {
        return (AcNetLoggingInterceptor$Level) Enum.valueOf(AcNetLoggingInterceptor$Level.class, str);
    }

    public static AcNetLoggingInterceptor$Level[] values() {
        return (AcNetLoggingInterceptor$Level[]) f7198a.clone();
    }
}
