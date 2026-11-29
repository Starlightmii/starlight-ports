package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbiq implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbiz zzb;

    public zzbiq(zzbiz zzbizVar, int i9) {
        this.zza = i9;
        Objects.requireNonNull(zzbizVar);
        this.zzb = zzbizVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzi.zzc(this.zza);
    }
}
