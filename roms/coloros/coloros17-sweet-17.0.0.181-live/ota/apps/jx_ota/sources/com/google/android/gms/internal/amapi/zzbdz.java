package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.v;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbdz implements v {
    final /* synthetic */ zzbed zza;

    public zzbdz(zzbed zzbedVar) {
        Objects.requireNonNull(zzbedVar);
        this.zza = zzbedVar;
    }

    @Override // com.google.common.util.concurrent.v
    public final void onFailure(Throwable th) {
        this.zza.zzM(th);
    }

    @Override // com.google.common.util.concurrent.v
    public final /* synthetic */ void onSuccess(Object obj) {
        this.zza.zzN((zzbcf) obj);
    }
}
