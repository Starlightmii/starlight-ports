package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.j0;
import j7.f1;
import j7.g1;

/* JADX INFO: loaded from: classes.dex */
public enum OutputPrefixType implements h0 {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);

    public static final int CRUNCHY_VALUE = 4;
    public static final int LEGACY_VALUE = 2;
    public static final int RAW_VALUE = 3;
    public static final int TINK_VALUE = 1;
    public static final int UNKNOWN_PREFIX_VALUE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f6788a = new f1();
    private final int value;

    OutputPrefixType(int i9) {
        this.value = i9;
    }

    public static OutputPrefixType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i9 == 1) {
            return TINK;
        }
        if (i9 == 2) {
            return LEGACY;
        }
        if (i9 == 3) {
            return RAW;
        }
        if (i9 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    public static i0 internalGetValueMap() {
        return f6788a;
    }

    public static j0 internalGetVerifier() {
        return g1.f10368h;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static OutputPrefixType valueOf(int i9) {
        return forNumber(i9);
    }
}
