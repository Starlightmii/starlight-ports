package com.oplus.account.netrequest.intercepter;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AcNetLoggingInterceptor$LevelBody {
    public static final AcNetLoggingInterceptor$LevelBody ALL;
    public static final AcNetLoggingInterceptor$LevelBody REQUEST;
    public static final AcNetLoggingInterceptor$LevelBody RESPONSE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AcNetLoggingInterceptor$LevelBody[] f7199a;

    static {
        AcNetLoggingInterceptor$LevelBody acNetLoggingInterceptor$LevelBody = new AcNetLoggingInterceptor$LevelBody("ALL", 0);
        ALL = acNetLoggingInterceptor$LevelBody;
        AcNetLoggingInterceptor$LevelBody acNetLoggingInterceptor$LevelBody2 = new AcNetLoggingInterceptor$LevelBody("REQUEST", 1);
        REQUEST = acNetLoggingInterceptor$LevelBody2;
        AcNetLoggingInterceptor$LevelBody acNetLoggingInterceptor$LevelBody3 = new AcNetLoggingInterceptor$LevelBody("RESPONSE", 2);
        RESPONSE = acNetLoggingInterceptor$LevelBody3;
        f7199a = new AcNetLoggingInterceptor$LevelBody[]{acNetLoggingInterceptor$LevelBody, acNetLoggingInterceptor$LevelBody2, acNetLoggingInterceptor$LevelBody3};
    }

    public static AcNetLoggingInterceptor$LevelBody valueOf(String str) {
        return (AcNetLoggingInterceptor$LevelBody) Enum.valueOf(AcNetLoggingInterceptor$LevelBody.class, str);
    }

    public static AcNetLoggingInterceptor$LevelBody[] values() {
        return (AcNetLoggingInterceptor$LevelBody[]) f7199a.clone();
    }
}
