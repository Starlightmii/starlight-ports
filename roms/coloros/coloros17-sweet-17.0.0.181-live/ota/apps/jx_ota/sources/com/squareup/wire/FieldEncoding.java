package com.squareup.wire;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes2.dex */
public enum FieldEncoding {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);

    final int value;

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
        throw new ProtocolException(androidx.view.e.f(i9, "Unexpected FieldEncoding: "));
    }

    public h rawProtoAdapter() {
        int i9 = c.f8461a[ordinal()];
        if (i9 == 1) {
            return h.UINT64;
        }
        if (i9 == 2) {
            return h.FIXED32;
        }
        if (i9 == 3) {
            return h.FIXED64;
        }
        if (i9 == 4) {
            return h.BYTES;
        }
        throw new AssertionError();
    }
}
