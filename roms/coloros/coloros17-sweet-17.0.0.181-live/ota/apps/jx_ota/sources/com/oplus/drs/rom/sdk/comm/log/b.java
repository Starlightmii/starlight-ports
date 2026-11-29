package com.oplus.drs.rom.sdk.comm.log;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7715a;

    static {
        int[] iArr = new int[TrackLogger$Level.values().length];
        f7715a = iArr;
        try {
            iArr[TrackLogger$Level.V.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7715a[TrackLogger$Level.D.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7715a[TrackLogger$Level.I.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7715a[TrackLogger$Level.W.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7715a[TrackLogger$Level.E.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
