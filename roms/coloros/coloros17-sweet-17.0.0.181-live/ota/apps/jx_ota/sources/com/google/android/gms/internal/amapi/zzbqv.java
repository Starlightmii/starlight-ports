package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqv implements Runnable {
    final /* synthetic */ zzbqz zza;
    final /* synthetic */ zzbqy zzb;

    public zzbqv(zzbqy zzbqyVar, zzbqz zzbqzVar) {
        this.zza = zzbqzVar;
        Objects.requireNonNull(zzbqyVar);
        this.zzb = zzbqyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzah(this.zza);
    }
}
