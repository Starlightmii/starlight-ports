package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbin extends zzbij {
    final /* synthetic */ zzbiy zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbin(zzbiz zzbizVar, zzbiy zzbiyVar) {
        super(zzbizVar.zze);
        this.zza = zzbiyVar;
        Objects.requireNonNull(zzbizVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        this.zza.zzf();
    }
}
