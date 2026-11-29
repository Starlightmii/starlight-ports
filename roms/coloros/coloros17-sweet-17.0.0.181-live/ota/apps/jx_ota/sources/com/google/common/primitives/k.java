package com.google.common.primitives;

import java.math.BigInteger;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f6684a = new long[37];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6685b = new int[37];
    public static final int[] c = new int[37];

    static {
        BigInteger bigIntegerShiftLeft = BigInteger.ONE.shiftLeft(64);
        for (int i9 = 2; i9 <= 36; i9++) {
            long j2 = i9;
            f6684a[i9] = w.j(-1L, j2);
            f6685b[i9] = (int) w.F(-1L, j2);
            c[i9] = bigIntegerShiftLeft.toString(i9).length() - 1;
        }
    }
}
