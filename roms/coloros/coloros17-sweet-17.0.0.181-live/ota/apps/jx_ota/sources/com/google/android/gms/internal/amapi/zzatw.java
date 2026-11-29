package com.google.android.gms.internal.amapi;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class zzatw extends zzaty {
    public zzatw(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.amapi.zzaty
    public final double zza(Object obj, long j2) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j2));
    }

    @Override // com.google.android.gms.internal.amapi.zzaty
    public final float zzb(Object obj, long j2) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j2));
    }

    @Override // com.google.android.gms.internal.amapi.zzaty
    public final void zzc(Object obj, long j2, boolean z10) {
        if (zzatz.zzb) {
            zzatz.zzC(obj, j2, z10 ? (byte) 1 : (byte) 0);
        } else {
            zzatz.zzD(obj, j2, z10 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaty
    public final void zzd(Object obj, long j2, byte b4) {
        if (zzatz.zzb) {
            zzatz.zzC(obj, j2, b4);
        } else {
            zzatz.zzD(obj, j2, b4);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaty
    public final void zze(Object obj, long j2, double d) {
        this.zza.putLong(obj, j2, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.amapi.zzaty
    public final void zzf(Object obj, long j2, float f3) {
        this.zza.putInt(obj, j2, Float.floatToIntBits(f3));
    }

    @Override // com.google.android.gms.internal.amapi.zzaty
    public final boolean zzg(Object obj, long j2) {
        return zzatz.zzb ? zzatz.zzt(obj, j2) : zzatz.zzu(obj, j2);
    }
}
