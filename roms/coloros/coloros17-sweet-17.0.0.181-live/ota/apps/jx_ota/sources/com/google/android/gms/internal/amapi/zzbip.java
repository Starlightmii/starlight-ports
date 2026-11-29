package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbip implements Runnable {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbiz zzb;

    public zzbip(zzbiz zzbizVar, Object obj) {
        this.zza = obj;
        Objects.requireNonNull(zzbizVar);
        this.zzb = zzbizVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzi.zzd(this.zza);
    }
}
