package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzbhg extends zzazb {
    final /* synthetic */ zzbhh zzf;
    private final zzayr zzg;
    private zzazb zzh;
    private zzazd zzi;

    public zzbhg(zzbhh zzbhhVar, zzayr zzayrVar) {
        Objects.requireNonNull(zzbhhVar);
        this.zzf = zzbhhVar;
        this.zzg = zzayrVar;
        zzazd zzazdVar = zzbhhVar.zzb;
        this.zzi = zzazdVar;
        this.zzh = zzazdVar.zza(zzayrVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final zzbcf zza(zzayw zzaywVar) {
        zzbss zzbssVar = (zzbss) zzaywVar.zzd();
        if (zzbssVar == null) {
            zzbssVar = new zzbss(this.zzf.zzb, null);
        }
        if (this.zzi == null || !zzbssVar.zza.zzd().equals(this.zzi.zzd())) {
            zzayr zzayrVar = this.zzg;
            zzayrVar.zze(zzawi.CONNECTING, new zzayq(zzayt.zzc()));
            this.zzh.zzd();
            zzazd zzazdVar = zzbssVar.zza;
            this.zzi = zzazdVar;
            zzazb zzazbVar = this.zzh;
            this.zzh = zzazdVar.zza(zzayrVar);
            ((zzbnd) zzayrVar).zzb.zzS.zzb(2, "Load balancer changed from {0} to {1}", zzazbVar.getClass().getSimpleName(), this.zzh.getClass().getSimpleName());
        }
        Object obj = zzbssVar.zzb;
        if (obj != null) {
            ((zzbnd) this.zzg).zzb.zzS.zzb(1, "Load-balancing config: {0}", obj);
        }
        zzazb zzazbVar2 = this.zzh;
        zzayv zzayvVarZzb = zzayw.zzb();
        zzayvVarZzb.zza(zzaywVar.zze());
        zzayvVarZzb.zzb(zzaywVar.zza());
        zzayvVarZzb.zzc(obj);
        return zzazbVar2.zza(zzayvVarZzb.zzd());
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzb(zzbcf zzbcfVar) {
        this.zzh.zzb(zzbcfVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzc() {
        this.zzh.zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzd() {
        this.zzh.zzd();
        this.zzh = null;
    }
}
