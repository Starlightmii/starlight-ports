package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbrf extends zzbal {
    final /* synthetic */ zzbrg zza;
    private final zzbal zzb;

    public zzbrf(zzbrg zzbrgVar, zzbal zzbalVar) {
        Objects.requireNonNull(zzbrgVar);
        this.zza = zzbrgVar;
        this.zzb = zzbalVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbal
    public final zzbcf zza(zzban zzbanVar) {
        zzbcf zzbcfVarZza = this.zzb.zza(zzbanVar);
        if (zzbcfVarZza.zzm()) {
            this.zza.zzb.zzb();
        } else {
            zzbrg zzbrgVar = this.zza;
            zzbrgVar.zzb.zzc(new zzbre(zzbrgVar));
        }
        return zzbcfVarZza;
    }
}
