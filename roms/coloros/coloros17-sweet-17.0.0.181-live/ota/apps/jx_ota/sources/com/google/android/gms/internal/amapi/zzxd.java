package com.google.android.gms.internal.amapi;

import android.os.HandlerThread;
import kotlinx.coroutines.g;

/* JADX INFO: loaded from: classes.dex */
final class zzxd implements Runnable {
    final /* synthetic */ zzn zza;
    final /* synthetic */ zzxe zzb;
    final /* synthetic */ g zzc;
    final /* synthetic */ HandlerThread zzd;

    public zzxd(zzn zznVar, zzxe zzxeVar, g gVar, HandlerThread handlerThread) {
        this.zza = zznVar;
        this.zzb = zzxeVar;
        this.zzc = gVar;
        this.zzd = handlerThread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzxe zzxeVar = this.zzb;
        zzaa zzaaVar = new zzaa();
        zzaaVar.zzc(true);
        zzaaVar.zza(true);
        zzaaVar.zzb(true);
        this.zza.zzq(zzxeVar, zzaaVar.zzd());
        this.zzc.k(new zzxc(this.zzd));
    }
}
