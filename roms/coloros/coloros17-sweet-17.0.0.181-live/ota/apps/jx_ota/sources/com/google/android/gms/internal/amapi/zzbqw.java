package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqw implements Runnable {
    final /* synthetic */ zzbtd zza;
    final /* synthetic */ zzbqy zzb;

    public zzbqw(zzbqy zzbqyVar, zzbtd zzbtdVar) {
        this.zza = zzbtdVar;
        Objects.requireNonNull(zzbqyVar);
        this.zzb = zzbqyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzz.zzf(this.zza);
    }
}
