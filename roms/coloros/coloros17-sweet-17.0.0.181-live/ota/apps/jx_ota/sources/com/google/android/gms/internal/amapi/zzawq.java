package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzawq {
    private final String zza;
    private final Object zzb;

    public zzawq(String str, Object obj) {
        zzawu zzawuVar = zzawu.zzb;
        this.zza = str;
        this.zzb = obj;
    }

    public final String toString() {
        return this.zza;
    }

    public final Object zza(zzawu zzawuVar) {
        zzbbc zzbbcVar = zzawuVar.zzd;
        Object objZzc = zzbbcVar == null ? null : zzbbcVar.zzc(this, hashCode(), 0);
        return objZzc == null ? this.zzb : objZzc;
    }
}
