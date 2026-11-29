package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class y8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6552a;

    static {
        int[] iArr = new int[BoundType.values().length];
        f6552a = iArr;
        try {
            iArr[BoundType.OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6552a[BoundType.CLOSED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
