package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k9.a f5219a;

    static {
        if (r.d && r.c) {
            int i9 = l.f5213a;
        }
        f5219a = new k9.a(5);
    }

    public static /* bridge */ /* synthetic */ int a(int i9, byte[] bArr, int i10) {
        int i11 = i10 - i9;
        byte b4 = bArr[i9 - 1];
        if (i11 == 0) {
            if (b4 <= -12) {
                return b4;
            }
            return -1;
        }
        if (i11 == 1) {
            byte b6 = bArr[i9];
            if (b4 > -12 || b6 > -65) {
                return -1;
            }
            return (b6 << 8) ^ b4;
        }
        if (i11 != 2) {
            throw new AssertionError();
        }
        byte b10 = bArr[i9];
        byte b11 = bArr[i9 + 1];
        if (b4 > -12 || b10 > -65 || b11 > -65) {
            return -1;
        }
        return (b11 << 16) ^ ((b10 << 8) ^ b4);
    }
}
