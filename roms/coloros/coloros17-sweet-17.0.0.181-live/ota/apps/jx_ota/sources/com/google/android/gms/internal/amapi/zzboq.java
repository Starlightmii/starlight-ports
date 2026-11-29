package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzboq implements Runnable {
    final /* synthetic */ zzbpb zza;

    public zzboq(zzbpb zzbpbVar) {
        Objects.requireNonNull(zzbpbVar);
        this.zza = zzbpbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbpb zzbpbVar = this.zza;
        zzbpbVar.zzs = null;
        zzbpbVar.zzl.zze();
        zzbpbVar.zzc();
    }
}
