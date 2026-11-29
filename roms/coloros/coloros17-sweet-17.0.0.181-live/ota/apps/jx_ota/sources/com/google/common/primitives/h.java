package com.google.common.primitives;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6681a;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i9 = 0; i9 < 10; i9++) {
            bArr[i9 + 48] = (byte) i9;
        }
        for (int i10 = 0; i10 < 26; i10++) {
            byte b4 = (byte) (i10 + 10);
            bArr[i10 + 65] = b4;
            bArr[i10 + 97] = b4;
        }
        f6681a = bArr;
    }
}
