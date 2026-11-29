package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbni implements Runnable {
    final /* synthetic */ zzbno zza;

    public zzbni(zzbno zzbnoVar) {
        Objects.requireNonNull(zzbnoVar);
        this.zza = zzbnoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza.zzaa();
    }
}
