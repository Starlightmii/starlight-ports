package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzako implements Runnable {
    final /* synthetic */ zzakn zza;
    final /* synthetic */ zzakp zzb;

    public zzako(zzakp zzakpVar, zzakn zzaknVar) {
        this.zza = zzaknVar;
        Objects.requireNonNull(zzakpVar);
        this.zzb = zzakpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.remove(this.zza);
    }
}
