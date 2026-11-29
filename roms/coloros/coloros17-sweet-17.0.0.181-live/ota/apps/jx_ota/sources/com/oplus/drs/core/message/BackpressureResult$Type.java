package com.oplus.drs.core.message;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class BackpressureResult$Type {
    public static final BackpressureResult$Type BUSY;
    public static final BackpressureResult$Type OK;
    public static final BackpressureResult$Type QUOTA;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ BackpressureResult$Type[] f7488a;

    static {
        BackpressureResult$Type backpressureResult$Type = new BackpressureResult$Type("OK", 0);
        OK = backpressureResult$Type;
        BackpressureResult$Type backpressureResult$Type2 = new BackpressureResult$Type("BUSY", 1);
        BUSY = backpressureResult$Type2;
        BackpressureResult$Type backpressureResult$Type3 = new BackpressureResult$Type("QUOTA", 2);
        QUOTA = backpressureResult$Type3;
        f7488a = new BackpressureResult$Type[]{backpressureResult$Type, backpressureResult$Type2, backpressureResult$Type3};
    }

    public static BackpressureResult$Type valueOf(String str) {
        return (BackpressureResult$Type) Enum.valueOf(BackpressureResult$Type.class, str);
    }

    public static BackpressureResult$Type[] values() {
        return (BackpressureResult$Type[]) f7488a.clone();
    }
}
