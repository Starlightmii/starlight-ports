package com.oplus.drs.core.schduler;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class UploadJobScheduler$BackendStrategy {
    public static final UploadJobScheduler$BackendStrategy FIXED_JOB;
    public static final UploadJobScheduler$BackendStrategy FIXED_THREAD;
    public static final UploadJobScheduler$BackendStrategy THRESHOLD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UploadJobScheduler$BackendStrategy[] f7522a;

    static {
        UploadJobScheduler$BackendStrategy uploadJobScheduler$BackendStrategy = new UploadJobScheduler$BackendStrategy("FIXED_THREAD", 0);
        FIXED_THREAD = uploadJobScheduler$BackendStrategy;
        UploadJobScheduler$BackendStrategy uploadJobScheduler$BackendStrategy2 = new UploadJobScheduler$BackendStrategy("FIXED_JOB", 1);
        FIXED_JOB = uploadJobScheduler$BackendStrategy2;
        UploadJobScheduler$BackendStrategy uploadJobScheduler$BackendStrategy3 = new UploadJobScheduler$BackendStrategy("THRESHOLD", 2);
        THRESHOLD = uploadJobScheduler$BackendStrategy3;
        f7522a = new UploadJobScheduler$BackendStrategy[]{uploadJobScheduler$BackendStrategy, uploadJobScheduler$BackendStrategy2, uploadJobScheduler$BackendStrategy3};
    }

    public static UploadJobScheduler$BackendStrategy valueOf(String str) {
        return (UploadJobScheduler$BackendStrategy) Enum.valueOf(UploadJobScheduler$BackendStrategy.class, str);
    }

    public static UploadJobScheduler$BackendStrategy[] values() {
        return (UploadJobScheduler$BackendStrategy[]) f7522a.clone();
    }
}
