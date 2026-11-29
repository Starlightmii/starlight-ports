package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmq implements Runnable {
    final /* synthetic */ zzbnv zza;

    public zzbmq(zzbnv zzbnvVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbnv zzbnvVar = this.zza;
        zzbnvVar.zzS.zza(2, "Entering SHUTDOWN state");
        zzbnvVar.zzz.zza(zzawi.SHUTDOWN);
    }
}
