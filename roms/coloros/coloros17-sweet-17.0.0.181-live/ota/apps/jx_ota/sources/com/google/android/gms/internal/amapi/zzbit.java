package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbit extends zzbij {
    final zzavq zza;
    final zzbcf zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbit(zzbiz zzbizVar, zzavq zzavqVar, zzbcf zzbcfVar) {
        super(zzbizVar.zze);
        Objects.requireNonNull(zzbizVar);
        this.zza = zzavqVar;
        this.zzb = zzbcfVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        this.zza.zza(this.zzb, new zzazu());
    }
}
