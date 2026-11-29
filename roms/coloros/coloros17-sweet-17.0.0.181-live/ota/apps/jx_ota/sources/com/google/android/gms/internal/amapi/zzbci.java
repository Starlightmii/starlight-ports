package com.google.android.gms.internal.amapi;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class zzbci extends RuntimeException {
    private final zzbcf zza;
    private final zzazu zzb;

    public zzbci(zzbcf zzbcfVar, @Nullable zzazu zzazuVar) {
        super(zzbcf.zzi(zzbcfVar), zzbcfVar.zzk());
        this.zza = zzbcfVar;
        this.zzb = zzazuVar;
    }

    @Nullable
    public final zzazu zza() {
        return this.zzb;
    }

    public final zzbcf zzb() {
        return this.zza;
    }
}
