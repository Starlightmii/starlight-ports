package com.oplus.nearx.protobuff.wire;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7904a;

    static {
        int[] iArr = new int[FieldEncoding.values().length];
        f7904a = iArr;
        try {
            iArr[FieldEncoding.VARINT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7904a[FieldEncoding.FIXED32.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7904a[FieldEncoding.FIXED64.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7904a[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
