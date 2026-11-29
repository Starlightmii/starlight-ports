package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzavx {
    private zzavm zza = zzavm.zza;
    private int zzb;
    private boolean zzc;
    private boolean zzd;

    public final zzavx zza(zzavm zzavmVar) {
        y.l(zzavmVar, "callOptions cannot be null");
        this.zza = zzavmVar;
        return this;
    }

    public final zzavx zzb(boolean z10) {
        this.zzd = z10;
        return this;
    }

    public final zzavx zzc(boolean z10) {
        this.zzc = z10;
        return this;
    }

    public final zzavx zzd(int i9) {
        this.zzb = i9;
        return this;
    }

    public final zzavy zze() {
        return new zzavy(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
