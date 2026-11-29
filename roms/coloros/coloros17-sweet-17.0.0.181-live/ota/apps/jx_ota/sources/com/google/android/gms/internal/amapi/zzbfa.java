package com.google.android.gms.internal.amapi;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
final class zzbfa {
    private static final int zza;
    private static final Queue zzb;

    static {
        int iMax = Math.max(16384, Segment.SIZE);
        zza = iMax;
        zzb = new LinkedBlockingQueue(131072 / iMax);
    }

    public static void zza(byte[] bArr) {
        if (bArr.length == zza) {
            zzb.offer(bArr);
        }
    }

    public static byte[] zzb() {
        return zzc(zza);
    }

    public static byte[] zzc(int i9) {
        byte[] bArr;
        return (i9 != zza || (bArr = (byte[]) zzb.poll()) == null) ? new byte[i9] : bArr;
    }
}
