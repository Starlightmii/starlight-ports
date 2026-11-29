package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbse implements Runnable {
    final /* synthetic */ zzbsg zza;

    public zzbse(zzbsg zzbsgVar) {
        Objects.requireNonNull(zzbsgVar);
        this.zza = zzbsgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb.zzf(zzbcf.zzb.zzh("Handshake timeout exceeded"));
    }
}
