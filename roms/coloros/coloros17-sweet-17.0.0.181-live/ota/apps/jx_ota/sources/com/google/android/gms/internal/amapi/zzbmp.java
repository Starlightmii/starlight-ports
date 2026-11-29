package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmp implements zzbhm {
    final /* synthetic */ zzbtg zza;

    public zzbmp(zzbnv zzbnvVar, zzbtg zzbtgVar) {
        this.zza = zzbtgVar;
        Objects.requireNonNull(zzbnvVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbhm
    public final zzbhn zza() {
        return new zzbhn(this.zza);
    }
}
