package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnr implements Runnable {
    final /* synthetic */ zzbns zza;

    public zzbnr(zzbns zzbnsVar) {
        Objects.requireNonNull(zzbnsVar);
        this.zza = zzbnsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzf.zzI(zzbnv.zzc);
    }
}
