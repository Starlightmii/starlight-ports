package com.oplus.drs.core.upload.upload;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f7660b;

    static {
        int[] iArr = new int[ChannelNextRunDecision$Action.values().length];
        f7660b = iArr;
        try {
            iArr[ChannelNextRunDecision$Action.IMMEDIATE_FOLLOW_UP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7660b[ChannelNextRunDecision$Action.IMMEDIATE_RETRY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7660b[ChannelNextRunDecision$Action.DELAY_RETRY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7660b[ChannelNextRunDecision$Action.WAIT_FOR_RECOVERY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7660b[ChannelNextRunDecision$Action.STOP_RETRY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7660b[ChannelNextRunDecision$Action.NONE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr2 = new int[ChannelType.values().length];
        f7659a = iArr2;
        try {
            iArr2[ChannelType.REALTIME.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f7659a[ChannelType.PSEUDO.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f7659a[ChannelType.NON_REALTIME.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
