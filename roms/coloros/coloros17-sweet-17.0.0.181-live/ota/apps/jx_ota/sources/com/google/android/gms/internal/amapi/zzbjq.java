package com.google.android.gms.internal.amapi;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbjq implements Runnable {
    final /* synthetic */ InputStream zza;
    final /* synthetic */ zzbjz zzb;

    public zzbjq(zzbjz zzbjzVar, InputStream inputStream) {
        this.zza = inputStream;
        Objects.requireNonNull(zzbjzVar);
        this.zzb = zzbjzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzd.zzm(this.zza);
    }
}
