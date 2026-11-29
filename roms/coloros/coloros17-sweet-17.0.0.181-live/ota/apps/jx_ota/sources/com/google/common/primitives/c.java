package com.google.common.primitives;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f6675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6676b = 0;

    public c(int i9) {
        this.f6675a = new double[i9];
    }

    public final void a(int i9) {
        int i10 = this.f6676b + i9;
        double[] dArr = this.f6675a;
        if (i10 > dArr.length) {
            int length = dArr.length;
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
            this.f6675a = Arrays.copyOf(dArr, iHighestOneBit);
        }
    }
}
