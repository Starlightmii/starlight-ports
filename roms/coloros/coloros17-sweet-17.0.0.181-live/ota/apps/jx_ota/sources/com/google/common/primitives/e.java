package com.google.common.primitives;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6678b = 0;

    public e(int i9) {
        this.f6677a = new int[i9];
    }

    public final void a(int i9) {
        int i10 = this.f6678b + i9;
        int[] iArr = this.f6677a;
        if (i10 > iArr.length) {
            int length = iArr.length;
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
            this.f6677a = Arrays.copyOf(iArr, iHighestOneBit);
        }
    }
}
