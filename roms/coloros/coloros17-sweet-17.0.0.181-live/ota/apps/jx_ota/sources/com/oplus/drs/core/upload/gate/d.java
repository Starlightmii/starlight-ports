package com.oplus.drs.core.upload.gate;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f7579b;

    static {
        int[] iArr = new int[EnvRecoveryDetector$SignalType.values().length];
        f7579b = iArr;
        try {
            iArr[EnvRecoveryDetector$SignalType.NETWORK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7579b[EnvRecoveryDetector$SignalType.RESTRICTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[EnvRecoveryDetector$State.values().length];
        f7578a = iArr2;
        try {
            iArr2[EnvRecoveryDetector$State.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7578a[EnvRecoveryDetector$State.WAITING_STABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
