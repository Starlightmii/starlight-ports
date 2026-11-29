package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbrt extends zzbij {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbrx zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrt(zzbrx zzbrxVar, zzbvz zzbvzVar, zzbcf zzbcfVar) {
        super(zzbrxVar.zzc);
        this.zza = zzbcfVar;
        Objects.requireNonNull(zzbrxVar);
        this.zzb = zzbrxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        int i9 = zzbwa.zza;
        zzbrx.zzd(this.zzb).zzb(this.zza);
    }
}
