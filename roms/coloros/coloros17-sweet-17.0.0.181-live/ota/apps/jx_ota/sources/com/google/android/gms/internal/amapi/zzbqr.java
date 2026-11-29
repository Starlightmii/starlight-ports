package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqr implements Runnable {
    final /* synthetic */ zzazu zza;
    final /* synthetic */ zzbqy zzb;

    public zzbqr(zzbqy zzbqyVar, zzazu zzazuVar) {
        this.zza = zzazuVar;
        Objects.requireNonNull(zzbqyVar);
        this.zzb = zzbqyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzz.zze(this.zza);
    }
}
