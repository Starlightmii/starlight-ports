package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbna extends zzblh {
    final /* synthetic */ zzbnv zza;

    public /* synthetic */ zzbna(zzbnv zzbnvVar, zzbnu zzbnuVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzblh
    public final void zza() {
        this.zza.zzaa();
    }

    @Override // com.google.android.gms.internal.amapi.zzblh
    public final void zzb() {
        zzbnv zzbnvVar = this.zza;
        if (zzbnvVar.zzL.get()) {
            return;
        }
        zzbnvVar.zzal();
    }
}
