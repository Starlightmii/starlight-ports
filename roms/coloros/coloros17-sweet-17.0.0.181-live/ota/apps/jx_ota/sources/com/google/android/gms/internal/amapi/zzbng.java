package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbng extends zzavn {
    final /* synthetic */ zzbno zza;

    public zzbng(zzbno zzbnoVar) {
        Objects.requireNonNull(zzbnoVar);
        this.zza = zzbnoVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final zzavr zza(zzazz zzazzVar, zzavm zzavmVar) {
        zzbnv zzbnvVar = this.zza.zza;
        zzbhx zzbhxVar = new zzbhx(zzazzVar, zzbnv.zzN(zzbnvVar, zzavmVar), zzavmVar, zzbnvVar.zzae, zzbnvVar.zzN ? null : zzbnvVar.zzp.zzb(), zzbnvVar.zzQ, null);
        zzbhxVar.zzn(zzbnvVar.zzw);
        return zzbhxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final String zzb() {
        return this.zza.zzc;
    }
}
