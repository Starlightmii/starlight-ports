package com.google.android.gms.internal.amapi;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbjf {

    @Nullable
    final zzayy zza;

    @Nullable
    final zzbcf zzb;

    private zzbjf(zzayy zzayyVar, zzbcf zzbcfVar) {
        this.zza = zzayyVar;
        this.zzb = zzbcfVar;
    }

    public final zzbjf zza(zzayy zzayyVar) {
        return new zzbjf(zzayyVar, this.zzb);
    }

    public final zzbjf zzb(zzbcf zzbcfVar) {
        return new zzbjf(this.zza, zzbcfVar);
    }
}
