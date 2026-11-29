package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.j0;
import j7.f1;
import j7.g1;

/* JADX INFO: loaded from: classes.dex */
public enum EcPointFormat implements h0 {
    UNKNOWN_FORMAT(0),
    UNCOMPRESSED(1),
    COMPRESSED(2),
    DO_NOT_USE_CRUNCHY_UNCOMPRESSED(3),
    UNRECOGNIZED(-1);

    public static final int COMPRESSED_VALUE = 2;
    public static final int DO_NOT_USE_CRUNCHY_UNCOMPRESSED_VALUE = 3;
    public static final int UNCOMPRESSED_VALUE = 1;
    public static final int UNKNOWN_FORMAT_VALUE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f6776a = new f1();
    private final int value;

    EcPointFormat(int i9) {
        this.value = i9;
    }

    public static EcPointFormat forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_FORMAT;
        }
        if (i9 == 1) {
            return UNCOMPRESSED;
        }
        if (i9 == 2) {
            return COMPRESSED;
        }
        if (i9 != 3) {
            return null;
        }
        return DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
    }

    public static i0 internalGetValueMap() {
        return f6776a;
    }

    public static j0 internalGetVerifier() {
        return g1.f10364b;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static EcPointFormat valueOf(int i9) {
        return forNumber(i9);
    }
}
