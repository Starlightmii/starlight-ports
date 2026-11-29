package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.j0;
import j7.f1;
import j7.g1;

/* JADX INFO: loaded from: classes.dex */
public enum EcdsaSignatureEncoding implements h0 {
    UNKNOWN_ENCODING(0),
    IEEE_P1363(1),
    DER(2),
    UNRECOGNIZED(-1);

    public static final int DER_VALUE = 2;
    public static final int IEEE_P1363_VALUE = 1;
    public static final int UNKNOWN_ENCODING_VALUE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f6778a = new f1();
    private final int value;

    EcdsaSignatureEncoding(int i9) {
        this.value = i9;
    }

    public static EcdsaSignatureEncoding forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_ENCODING;
        }
        if (i9 == 1) {
            return IEEE_P1363;
        }
        if (i9 != 2) {
            return null;
        }
        return DER;
    }

    public static i0 internalGetValueMap() {
        return f6778a;
    }

    public static j0 internalGetVerifier() {
        return g1.c;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static EcdsaSignatureEncoding valueOf(int i9) {
        return forNumber(i9);
    }
}
