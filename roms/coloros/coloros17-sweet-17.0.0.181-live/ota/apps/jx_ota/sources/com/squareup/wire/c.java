package com.squareup.wire;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8461a;

    static {
        int[] iArr = new int[FieldEncoding.values().length];
        f8461a = iArr;
        try {
            iArr[FieldEncoding.VARINT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f8461a[FieldEncoding.FIXED32.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f8461a[FieldEncoding.FIXED64.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f8461a[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
