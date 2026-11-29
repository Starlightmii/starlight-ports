package com.google.common.primitives;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f6679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6680b = 0;

    public g(int i9) {
        this.f6679a = new long[i9];
    }

    public final void a(int i9) {
        int i10 = this.f6680b + i9;
        long[] jArr = this.f6679a;
        if (i10 > jArr.length) {
            int length = jArr.length;
            if (i10 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = length + (length >> 1) + 1;
            if (iHighestOneBit < i10) {
                iHighestOneBit = Integer.highestOneBit(i10 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                iHighestOneBit = CborTagType.MAX_VALUE;
            }
            this.f6679a = Arrays.copyOf(jArr, iHighestOneBit);
        }
    }
}
