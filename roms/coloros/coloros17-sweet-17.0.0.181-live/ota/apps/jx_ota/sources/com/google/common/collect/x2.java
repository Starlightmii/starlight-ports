package com.google.common.collect;

import com.allawn.cryptography.util.cbor.CborTagType;

/* JADX INFO: loaded from: classes.dex */
public abstract class x2 {
    public static int c(int i9, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i10 <= i9) {
            return i9;
        }
        int iHighestOneBit = i9 + (i9 >> 1) + 1;
        if (iHighestOneBit < i10) {
            iHighestOneBit = Integer.highestOneBit(i10 - 1) << 1;
        }
        return iHighestOneBit < 0 ? CborTagType.MAX_VALUE : iHighestOneBit;
    }

    public abstract x2 a(Object obj);

    public abstract ImmutableCollection b();
}
