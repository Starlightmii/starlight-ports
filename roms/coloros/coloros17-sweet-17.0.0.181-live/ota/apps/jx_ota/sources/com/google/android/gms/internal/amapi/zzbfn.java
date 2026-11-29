package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.v;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbfn implements v {
    final /* synthetic */ zzbal zza;

    public zzbfn(zzbfr zzbfrVar, zzbal zzbalVar) {
        this.zza = zzbalVar;
        Objects.requireNonNull(zzbfrVar);
    }

    @Override // com.google.common.util.concurrent.v
    public final void onFailure(Throwable th) {
        zzbam zzbamVarZzc = zzban.zzc();
        zzbamVarZzc.zza(zzbch.zzb(zzbcf.zzf(th)));
        this.zza.zza(zzbamVarZzc.zzd());
    }

    @Override // com.google.common.util.concurrent.v
    public final /* synthetic */ void onSuccess(Object obj) {
        this.zza.zza((zzban) obj);
    }
}
