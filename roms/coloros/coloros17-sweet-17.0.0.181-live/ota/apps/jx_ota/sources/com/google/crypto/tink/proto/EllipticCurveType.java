package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.j0;
import j7.f1;
import j7.g1;

/* JADX INFO: loaded from: classes.dex */
public enum EllipticCurveType implements h0 {
    UNKNOWN_CURVE(0),
    NIST_P256(2),
    NIST_P384(3),
    NIST_P521(4),
    CURVE25519(5),
    UNRECOGNIZED(-1);

    public static final int CURVE25519_VALUE = 5;
    public static final int NIST_P256_VALUE = 2;
    public static final int NIST_P384_VALUE = 3;
    public static final int NIST_P521_VALUE = 4;
    public static final int UNKNOWN_CURVE_VALUE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f6780a = new f1();
    private final int value;

    EllipticCurveType(int i9) {
        this.value = i9;
    }

    public static EllipticCurveType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_CURVE;
        }
        if (i9 == 2) {
            return NIST_P256;
        }
        if (i9 == 3) {
            return NIST_P384;
        }
        if (i9 == 4) {
            return NIST_P521;
        }
        if (i9 != 5) {
            return null;
        }
        return CURVE25519;
    }

    public static i0 internalGetValueMap() {
        return f6780a;
    }

    public static j0 internalGetVerifier() {
        return g1.d;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static EllipticCurveType valueOf(int i9) {
        return forNumber(i9);
    }
}
