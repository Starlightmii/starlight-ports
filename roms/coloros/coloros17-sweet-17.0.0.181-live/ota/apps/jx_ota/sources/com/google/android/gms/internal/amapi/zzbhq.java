package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbhq extends zzbij {
    final /* synthetic */ zzavq zza;
    final /* synthetic */ zzbhx zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbhq(zzbhx zzbhxVar, zzavq zzavqVar) {
        super(zzbhxVar.zzg);
        this.zza = zzavqVar;
        Objects.requireNonNull(zzbhxVar);
        this.zzb = zzbhxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        zzbhx zzbhxVar = this.zzb;
        zzbhx.zzr(zzbhxVar, this.zza, zzawv.zza(zzbhxVar.zzg), new zzazu());
    }
}
