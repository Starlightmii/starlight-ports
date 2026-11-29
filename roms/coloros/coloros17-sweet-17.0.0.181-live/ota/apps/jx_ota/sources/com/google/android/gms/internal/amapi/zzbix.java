package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbix implements Runnable {
    final /* synthetic */ zzbiy zza;

    public zzbix(zzbiy zzbiyVar) {
        Objects.requireNonNull(zzbiyVar);
        this.zza = zzbiyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza.zzd();
    }
}
