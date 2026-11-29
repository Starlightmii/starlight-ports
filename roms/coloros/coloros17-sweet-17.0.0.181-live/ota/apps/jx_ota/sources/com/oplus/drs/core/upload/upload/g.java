package com.oplus.drs.core.upload.upload;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7641a;

    static {
        int[] iArr = new int[ChannelTaskStopReason.values().length];
        f7641a = iArr;
        try {
            iArr[ChannelTaskStopReason.ENV_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7641a[ChannelTaskStopReason.ALL_DATA_UPLOADED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7641a[ChannelTaskStopReason.TASK_COMPLETED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7641a[ChannelTaskStopReason.TASK_YIELDED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
