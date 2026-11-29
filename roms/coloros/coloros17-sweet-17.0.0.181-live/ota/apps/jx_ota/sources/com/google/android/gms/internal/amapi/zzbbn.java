package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbbn {
    private final zzazz zza;
    private final zzbbk zzb;

    private zzbbn(zzazz zzazzVar, zzbbk zzbbkVar) {
        this.zza = zzazzVar;
        this.zzb = zzbbkVar;
    }

    public static zzbbn zzc(zzazz zzazzVar, zzbbk zzbbkVar) {
        return new zzbbn(zzazzVar, zzbbkVar);
    }

    public final zzazz zza() {
        return this.zza;
    }

    public final zzbbk zzb() {
        return this.zzb;
    }

    public final zzbbn zzd(zzbbk zzbbkVar) {
        return new zzbbn(this.zza, zzbbkVar);
    }
}
