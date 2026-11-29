package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbne implements Runnable {
    final /* synthetic */ zzbcf zza;
    final /* synthetic */ zzbnf zzb;

    public zzbne(zzbnf zzbnfVar, zzbcf zzbcfVar) {
        this.zza = zzbcfVar;
        Objects.requireNonNull(zzbnfVar);
        this.zzb = zzbnfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzc(this.zza);
    }
}
