package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbsz implements zzbom {
    private final zzbsx zza;

    private zzbsz(zzbsx zzbsxVar) {
        this.zza = zzbsxVar;
    }

    public static zzbsz zzc(zzbsx zzbsxVar) {
        return new zzbsz(zzbsxVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbom
    public final Object zza() {
        return zzbsy.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.amapi.zzbom
    public final Object zzb(Object obj) {
        zzbsy.zzc(this.zza, obj);
        return null;
    }
}
