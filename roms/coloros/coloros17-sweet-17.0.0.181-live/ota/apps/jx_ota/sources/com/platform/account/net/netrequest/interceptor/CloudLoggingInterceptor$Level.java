package com.platform.account.net.netrequest.interceptor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class CloudLoggingInterceptor$Level {
    public static final CloudLoggingInterceptor$Level BASIC;
    public static final CloudLoggingInterceptor$Level BODY;
    public static final CloudLoggingInterceptor$Level HEADERS;
    public static final CloudLoggingInterceptor$Level NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CloudLoggingInterceptor$Level[] f8406a;

    static {
        CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level = new CloudLoggingInterceptor$Level("NONE", 0);
        NONE = cloudLoggingInterceptor$Level;
        CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level2 = new CloudLoggingInterceptor$Level("BASIC", 1);
        BASIC = cloudLoggingInterceptor$Level2;
        CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level3 = new CloudLoggingInterceptor$Level("HEADERS", 2);
        HEADERS = cloudLoggingInterceptor$Level3;
        CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level4 = new CloudLoggingInterceptor$Level("BODY", 3);
        BODY = cloudLoggingInterceptor$Level4;
        f8406a = new CloudLoggingInterceptor$Level[]{cloudLoggingInterceptor$Level, cloudLoggingInterceptor$Level2, cloudLoggingInterceptor$Level3, cloudLoggingInterceptor$Level4};
    }

    public static CloudLoggingInterceptor$Level valueOf(String str) {
        return (CloudLoggingInterceptor$Level) Enum.valueOf(CloudLoggingInterceptor$Level.class, str);
    }

    public static CloudLoggingInterceptor$Level[] values() {
        return (CloudLoggingInterceptor$Level[]) f8406a.clone();
    }
}
