package com.google.android.gms.internal.amapi;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class zzaru {
    public static final byte[] zza;

    static {
        byte[] bArr = new byte[0];
        zza = bArr;
        ByteBuffer.wrap(bArr);
        zzaqo.zzM(bArr, 0, 0, false);
    }

    public static int zza(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int zzb(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    public static int zzc() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
