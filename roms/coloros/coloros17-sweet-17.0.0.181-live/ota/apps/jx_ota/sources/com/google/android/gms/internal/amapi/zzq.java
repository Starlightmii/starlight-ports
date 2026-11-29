package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.v;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzq implements v {
    final /* synthetic */ zzr zza;

    public zzq(zzr zzrVar) {
        Objects.requireNonNull(zzrVar);
        this.zza = zzrVar;
    }

    @Override // com.google.common.util.concurrent.v
    public final void onFailure(Throwable th) {
        this.zza.zzb.zzf(zzy.PLAY_STORE_SELF_UPDATE_FAILED, th);
    }

    @Override // com.google.common.util.concurrent.v
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}
