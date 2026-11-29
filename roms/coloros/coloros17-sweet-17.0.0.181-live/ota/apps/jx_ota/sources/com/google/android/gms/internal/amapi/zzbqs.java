package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqs implements Runnable {
    final /* synthetic */ zzbqz zza;
    final /* synthetic */ zzbqt zzb;

    public zzbqs(zzbqt zzbqtVar, zzbqz zzbqzVar) {
        this.zza = zzbqzVar;
        Objects.requireNonNull(zzbqtVar);
        this.zzb = zzbqtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzc.zzb.zzah(this.zza);
    }
}
