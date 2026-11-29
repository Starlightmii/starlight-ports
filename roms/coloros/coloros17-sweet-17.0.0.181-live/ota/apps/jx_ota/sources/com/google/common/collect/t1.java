package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6496a;

    static {
        int[] iArr = new int[BoundType.values().length];
        f6496a = iArr;
        try {
            iArr[BoundType.CLOSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6496a[BoundType.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
