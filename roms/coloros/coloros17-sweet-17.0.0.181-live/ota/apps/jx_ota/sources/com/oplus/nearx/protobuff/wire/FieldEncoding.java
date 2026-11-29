package com.oplus.nearx.protobuff.wire;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes.dex */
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

    public g rawProtoAdapter() {
        int i9 = b.f7904a[ordinal()];
        if (i9 == 1) {
            return g.f7910g;
        }
        if (i9 == 2) {
            return g.f7909f;
        }
        if (i9 == 3) {
            return g.f7911h;
        }
        if (i9 == 4) {
            return g.f7913j;
        }
        throw new AssertionError();
    }
}
