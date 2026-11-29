package com.heytap.nearx.protobuff.wire;

import androidx.view.e;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes.dex */
public enum FieldEncoding {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);

    final int value;

    /* JADX INFO: renamed from: com.heytap.nearx.protobuff.wire.FieldEncoding$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$squareup$wire$FieldEncoding;

        static {
            int[] iArr = new int[FieldEncoding.values().length];
            $SwitchMap$com$squareup$wire$FieldEncoding = iArr;
            try {
                iArr[FieldEncoding.VARINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$squareup$wire$FieldEncoding[FieldEncoding.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$squareup$wire$FieldEncoding[FieldEncoding.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$squareup$wire$FieldEncoding[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    FieldEncoding(int i9) {
        this.value = i9;
    }

    public static FieldEncoding get(int i9) throws IOException {
        if (i9 == 0) {
            return VARINT;
        }
        if (i9 == 1) {
            return FIXED64;
        }
        if (i9 == 2) {
            return LENGTH_DELIMITED;
        }
        if (i9 == 5) {
            return FIXED32;
        }
        throw new ProtocolException(e.f(i9, "Unexpected FieldEncoding: "));
    }

    public ProtoAdapter<?> rawProtoAdapter() {
        int i9 = AnonymousClass1.$SwitchMap$com$squareup$wire$FieldEncoding[ordinal()];
        if (i9 == 1) {
            return ProtoAdapter.UINT64;
        }
        if (i9 == 2) {
            return ProtoAdapter.FIXED32;
        }
        if (i9 == 3) {
            return ProtoAdapter.FIXED64;
        }
        if (i9 == 4) {
            return ProtoAdapter.BYTES;
        }
        throw new AssertionError();
    }
}
