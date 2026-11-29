package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbhn {
    private final zzbtg zza;
    private final zzbml zzb = zzbmm.zza();
    private final zzbml zzc = zzbmm.zza();
    private final zzbml zzd = zzbmm.zza();
    private volatile long zze;

    public zzbhn(zzbtg zzbtgVar) {
        this.zza = zzbtgVar;
    }

    public final void zza(boolean z10) {
        if (z10) {
            this.zzc.zza(1L);
        } else {
            this.zzd.zza(1L);
        }
    }

    public final void zzb() {
        this.zzb.zza(1L);
        this.zze = this.zza.zza();
    }
}
