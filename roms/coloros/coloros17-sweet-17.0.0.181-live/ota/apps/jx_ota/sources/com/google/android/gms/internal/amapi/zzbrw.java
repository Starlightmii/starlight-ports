package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbrw extends zzbij {
    final /* synthetic */ zzbrx zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrw(zzbrx zzbrxVar, zzbvz zzbvzVar) {
        super(zzbrxVar.zzc);
        Objects.requireNonNull(zzbrxVar);
        this.zza = zzbrxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        try {
            int i9 = zzbwa.zza;
            zzbrx.zzd(this.zza).zzg();
        } catch (Throwable th) {
            this.zza.zzd.zzi(zzbcf.zzc.zzh("Application error processing RPC").zzg(th), new zzazu());
            throw th;
        }
    }
}
