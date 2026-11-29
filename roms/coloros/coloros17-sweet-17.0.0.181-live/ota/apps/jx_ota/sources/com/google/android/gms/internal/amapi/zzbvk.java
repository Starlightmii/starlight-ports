package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbvk extends zzbbi {
    final /* synthetic */ zzbvl zza;
    private final zzbbj zzb;
    private final zzbvg zzc;
    private boolean zzd;
    private boolean zze;
    private Object zzf;

    public zzbvk(zzbvl zzbvlVar, zzbvg zzbvgVar, zzbbj zzbbjVar) {
        Objects.requireNonNull(zzbvlVar);
        this.zza = zzbvlVar;
        this.zzd = true;
        this.zzb = zzbbjVar;
        this.zzc = zzbvgVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zza() {
        this.zzc.zzb = true;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzc() {
        if (this.zzd) {
            Object obj = this.zzf;
            if (obj == null) {
                this.zzb.zzc(zzbcf.zzi.zzh("Half-closed without a request"), new zzazu());
                return;
            }
            zzbvl zzbvlVar = this.zza;
            zzbvlVar.zza.zza(obj, this.zzc);
            this.zzf = null;
            if (this.zze) {
                this.zze = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzd(Object obj) {
        if (this.zzf == null) {
            this.zzf = obj;
        } else {
            this.zzb.zzc(zzbcf.zzi.zzh("Too many requests"), new zzazu());
            this.zzd = false;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zze() {
        this.zze = true;
    }
}
