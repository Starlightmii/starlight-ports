package com.oplus.drs.rom.sdk.comm.util;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7727a;

    static {
        int[] iArr = new int[OpenIdUtils$IdKind.values().length];
        f7727a = iArr;
        try {
            iArr[OpenIdUtils$IdKind.DUID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7727a[OpenIdUtils$IdKind.OUID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
