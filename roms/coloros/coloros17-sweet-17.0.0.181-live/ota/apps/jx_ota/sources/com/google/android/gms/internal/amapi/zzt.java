package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzt implements Runnable {
    final /* synthetic */ zzv zza;

    public zzt(zzv zzvVar) {
        Objects.requireNonNull(zzvVar);
        this.zza = zzvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh(zzy.PLAY_STORE_DOWNLOAD_TIMEOUT);
    }
}
