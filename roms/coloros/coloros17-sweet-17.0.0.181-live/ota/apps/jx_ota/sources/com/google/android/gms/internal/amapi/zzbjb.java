package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjb implements Runnable {
    final /* synthetic */ zzboi zza;

    public zzbjb(zzbjh zzbjhVar, zzboi zzboiVar) {
        this.zza = zzboiVar;
        Objects.requireNonNull(zzbjhVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd(false);
    }
}
