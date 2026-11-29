package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.j0;
import j7.f1;
import j7.g1;

/* JADX INFO: loaded from: classes.dex */
public enum KeyData$KeyMaterialType implements h0 {
    UNKNOWN_KEYMATERIAL(0),
    SYMMETRIC(1),
    ASYMMETRIC_PRIVATE(2),
    ASYMMETRIC_PUBLIC(3),
    REMOTE(4),
    UNRECOGNIZED(-1);

    public static final int ASYMMETRIC_PRIVATE_VALUE = 2;
    public static final int ASYMMETRIC_PUBLIC_VALUE = 3;
    public static final int REMOTE_VALUE = 4;
    public static final int SYMMETRIC_VALUE = 1;
    public static final int UNKNOWN_KEYMATERIAL_VALUE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f6784a = new f1();
    private final int value;

    KeyData$KeyMaterialType(int i9) {
        this.value = i9;
    }

    public static KeyData$KeyMaterialType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_KEYMATERIAL;
        }
        if (i9 == 1) {
            return SYMMETRIC;
        }
        if (i9 == 2) {
            return ASYMMETRIC_PRIVATE;
        }
        if (i9 == 3) {
            return ASYMMETRIC_PUBLIC;
        }
        if (i9 != 4) {
            return null;
        }
        return REMOTE;
    }

    public static i0 internalGetValueMap() {
        return f6784a;
    }

    public static j0 internalGetVerifier() {
        return g1.f10366f;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static KeyData$KeyMaterialType valueOf(int i9) {
        return forNumber(i9);
    }
}
