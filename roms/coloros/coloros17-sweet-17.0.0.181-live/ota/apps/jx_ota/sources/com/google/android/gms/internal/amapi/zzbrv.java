package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbrv extends zzbij {
    final /* synthetic */ zzbtd zza;
    final /* synthetic */ zzbrx zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrv(zzbrx zzbrxVar, zzbvz zzbvzVar, zzbtd zzbtdVar) {
        super(zzbrxVar.zzc);
        this.zza = zzbtdVar;
        Objects.requireNonNull(zzbrxVar);
        this.zzb = zzbrxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        try {
            int i9 = zzbwa.zza;
            zzbrx.zzd(this.zzb).zzf(this.zza);
        } catch (Throwable th) {
            this.zzb.zzd.zzi(zzbcf.zzc.zzh("Application error processing RPC").zzg(th), new zzazu());
            throw th;
        }
    }
}
