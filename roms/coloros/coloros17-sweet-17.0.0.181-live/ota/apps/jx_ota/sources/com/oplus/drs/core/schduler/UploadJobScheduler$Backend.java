package com.oplus.drs.core.schduler;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UploadJobScheduler$Backend {
    public static final UploadJobScheduler$Backend JOB;
    public static final UploadJobScheduler$Backend NONE;
    public static final UploadJobScheduler$Backend THREAD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UploadJobScheduler$Backend[] f7521a;

    static {
        UploadJobScheduler$Backend uploadJobScheduler$Backend = new UploadJobScheduler$Backend("NONE", 0);
        NONE = uploadJobScheduler$Backend;
        UploadJobScheduler$Backend uploadJobScheduler$Backend2 = new UploadJobScheduler$Backend("THREAD", 1);
        THREAD = uploadJobScheduler$Backend2;
        UploadJobScheduler$Backend uploadJobScheduler$Backend3 = new UploadJobScheduler$Backend("JOB", 2);
        JOB = uploadJobScheduler$Backend3;
        f7521a = new UploadJobScheduler$Backend[]{uploadJobScheduler$Backend, uploadJobScheduler$Backend2, uploadJobScheduler$Backend3};
    }

    public static UploadJobScheduler$Backend valueOf(String str) {
        return (UploadJobScheduler$Backend) Enum.valueOf(UploadJobScheduler$Backend.class, str);
    }

    public static UploadJobScheduler$Backend[] values() {
        return (UploadJobScheduler$Backend[]) f7521a.clone();
    }
}
