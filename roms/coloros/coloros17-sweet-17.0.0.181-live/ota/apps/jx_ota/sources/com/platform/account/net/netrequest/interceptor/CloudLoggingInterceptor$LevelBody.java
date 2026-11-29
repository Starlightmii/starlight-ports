package com.platform.account.net.netrequest.interceptor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class CloudLoggingInterceptor$LevelBody {
    public static final CloudLoggingInterceptor$LevelBody ALL;
    public static final CloudLoggingInterceptor$LevelBody REQUEST;
    public static final CloudLoggingInterceptor$LevelBody RESPONSE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CloudLoggingInterceptor$LevelBody[] f8407a;

    static {
        CloudLoggingInterceptor$LevelBody cloudLoggingInterceptor$LevelBody = new CloudLoggingInterceptor$LevelBody("ALL", 0);
        ALL = cloudLoggingInterceptor$LevelBody;
        CloudLoggingInterceptor$LevelBody cloudLoggingInterceptor$LevelBody2 = new CloudLoggingInterceptor$LevelBody("REQUEST", 1);
        REQUEST = cloudLoggingInterceptor$LevelBody2;
        CloudLoggingInterceptor$LevelBody cloudLoggingInterceptor$LevelBody3 = new CloudLoggingInterceptor$LevelBody("RESPONSE", 2);
        RESPONSE = cloudLoggingInterceptor$LevelBody3;
        f8407a = new CloudLoggingInterceptor$LevelBody[]{cloudLoggingInterceptor$LevelBody, cloudLoggingInterceptor$LevelBody2, cloudLoggingInterceptor$LevelBody3};
    }

    public static CloudLoggingInterceptor$LevelBody valueOf(String str) {
        return (CloudLoggingInterceptor$LevelBody) Enum.valueOf(CloudLoggingInterceptor$LevelBody.class, str);
    }

    public static CloudLoggingInterceptor$LevelBody[] values() {
        return (CloudLoggingInterceptor$LevelBody[]) f8407a.clone();
    }
}
