package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzbvg extends zzbvf {
    final zzbbj zza;
    volatile boolean zzb;
    private boolean zzc;
    private boolean zzd = false;
    private boolean zze = false;

    public zzbvg(zzbbj zzbbjVar, boolean z10) {
        this.zza = zzbbjVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbvn
    public final void zza() {
        this.zza.zzc(zzbcf.zza, new zzazu());
        this.zze = true;
    }

    @Override // com.google.android.gms.internal.amapi.zzbvn
    public final void zzb(Throwable th) {
        zzazu zzazuVar = new zzazu();
        zzazu zzazuVarZza = zzbcf.zza(th);
        if (zzazuVarZza != null) {
            zzazuVar.zze(zzazuVarZza);
        }
        this.zza.zzc(zzbcf.zzf(th), zzazuVar);
        this.zzd = true;
    }

    @Override // com.google.android.gms.internal.amapi.zzbvn
    public final void zzc(Object obj) {
        y.p("Stream was terminated by error, no further calls are allowed", !this.zzd);
        y.p("Stream is already completed, no further calls are allowed", !this.zze);
        if (!this.zzc) {
            this.zza.zze(new zzazu());
            this.zzc = true;
        }
        this.zza.zzf(obj);
    }
}
