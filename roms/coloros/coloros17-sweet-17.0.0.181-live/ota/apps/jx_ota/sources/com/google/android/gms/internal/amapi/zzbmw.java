package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmw extends zzbij {
    final /* synthetic */ zzavq zza;
    final /* synthetic */ zzbcf zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbmw(zzbmx zzbmxVar, zzavq zzavqVar, zzbcf zzbcfVar) {
        super(zzbmxVar.zze);
        this.zza = zzavqVar;
        this.zzb = zzbcfVar;
        Objects.requireNonNull(zzbmxVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        this.zza.zza(this.zzb, new zzazu());
    }
}
