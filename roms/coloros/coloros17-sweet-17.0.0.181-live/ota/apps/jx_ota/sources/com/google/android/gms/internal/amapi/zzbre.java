package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbre implements Runnable {
    final /* synthetic */ zzbrg zza;

    public zzbre(zzbrg zzbrgVar) {
        Objects.requireNonNull(zzbrgVar);
        this.zza = zzbrgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }
}
