package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.j0;
import j7.f1;
import j7.g1;

/* JADX INFO: loaded from: classes.dex */
public enum HashType implements h0 {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    UNRECOGNIZED(-1);

    public static final int SHA1_VALUE = 1;
    public static final int SHA256_VALUE = 3;
    public static final int SHA384_VALUE = 2;
    public static final int SHA512_VALUE = 4;
    public static final int UNKNOWN_HASH_VALUE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f6782a = new f1();
    private final int value;

    HashType(int i9) {
        this.value = i9;
    }

    public static HashType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_HASH;
        }
        if (i9 == 1) {
            return SHA1;
        }
        if (i9 == 2) {
            return SHA384;
        }
        if (i9 == 3) {
            return SHA256;
        }
        if (i9 != 4) {
            return null;
        }
        return SHA512;
    }

    public static i0 internalGetValueMap() {
        return f6782a;
    }

    public static j0 internalGetVerifier() {
        return g1.f10365e;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static HashType valueOf(int i9) {
        return forNumber(i9);
    }
}
