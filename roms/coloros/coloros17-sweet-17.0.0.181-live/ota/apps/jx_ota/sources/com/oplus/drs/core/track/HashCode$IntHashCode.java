package com.oplus.drs.core.track;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class HashCode$IntHashCode extends a implements Serializable {
    private static final long serialVersionUID = 0;
    private final int hash;

    public HashCode$IntHashCode(int i9) {
        this.hash = i9;
    }

    public int asInt() {
        return this.hash;
    }

    public void writeBytesToImpl(byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr != null) {
                bArr[i9 + i11] = (byte) (this.hash >> (i11 * 8));
            }
        }
    }
}
