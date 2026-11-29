package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.h0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.j0;
import j7.f1;
import j7.g1;

/* JADX INFO: loaded from: classes.dex */
public enum KeyStatusType implements h0 {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f6786a = new f1();
    private final int value;

    KeyStatusType(int i9) {
        this.value = i9;
    }

    public static KeyStatusType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i9 == 1) {
            return ENABLED;
        }
        if (i9 == 2) {
            return DISABLED;
        }
        if (i9 != 3) {
            return null;
        }
        return DESTROYED;
    }

    public static i0 internalGetValueMap() {
        return f6786a;
    }

    public static j0 internalGetVerifier() {
        return g1.f10367g;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static KeyStatusType valueOf(int i9) {
        return forNumber(i9);
    }
}
