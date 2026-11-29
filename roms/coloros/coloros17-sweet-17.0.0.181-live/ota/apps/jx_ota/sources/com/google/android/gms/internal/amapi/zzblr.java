package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblr implements Runnable {
    final /* synthetic */ zzbls zza;

    public zzblr(zzbls zzblsVar) {
        Objects.requireNonNull(zzblsVar);
        this.zza = zzblsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbmh zzbmhVar = this.zza.zzb;
        zzboj zzbojVar = zzbmhVar.zzr;
        zzbmhVar.zzq = null;
        zzbmhVar.zzr = null;
        zzbojVar.zzr(zzbcf.zzj.zzh("InternalSubchannel closed transport due to address change"));
    }
}
