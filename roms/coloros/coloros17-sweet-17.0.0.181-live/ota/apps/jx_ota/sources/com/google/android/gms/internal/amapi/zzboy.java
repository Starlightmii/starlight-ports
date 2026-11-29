package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzboy {
    private final zzayx zza;
    private zzawi zzb;
    private boolean zzc = false;
    private zzawj zzd = zzawj.zzb(zzawi.IDLE);

    public zzboy(zzayx zzayxVar, zzawi zzawiVar) {
        this.zza = zzayxVar;
        this.zzb = zzawiVar;
    }

    public static /* bridge */ /* synthetic */ void zzh(zzboy zzboyVar, zzawi zzawiVar) {
        boolean z10;
        zzboyVar.zzb = zzawiVar;
        if (zzawiVar == zzawi.READY || zzawiVar == zzawi.TRANSIENT_FAILURE) {
            z10 = true;
        } else if (zzawiVar != zzawi.IDLE) {
            return;
        } else {
            z10 = false;
        }
        zzboyVar.zzc = z10;
    }

    public final zzawi zzc() {
        return this.zzb;
    }

    public final zzayx zzf() {
        return this.zza;
    }

    public final boolean zzi() {
        return this.zzc;
    }
}
