package com.google.android.gms.internal.amapi;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
abstract class zzaty {
    final Unsafe zza;

    public zzaty(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract double zza(Object obj, long j2);

    public abstract float zzb(Object obj, long j2);

    public abstract void zzc(Object obj, long j2, boolean z10);

    public abstract void zzd(Object obj, long j2, byte b4);

    public abstract void zze(Object obj, long j2, double d);

    public abstract void zzf(Object obj, long j2, float f3);

    public abstract boolean zzg(Object obj, long j2);
}
