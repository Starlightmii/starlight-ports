package com.google.android.gms.internal.amapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzbfq extends BroadcastReceiver {
    final /* synthetic */ zzbfr zza;

    public zzbfq(zzbfr zzbfrVar) {
        Objects.requireNonNull(zzbfrVar);
        this.zza = zzbfrVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        final zzbfr zzbfrVar = this.zza;
        zzbco zzbcoVar = zzbfrVar.zzh;
        Objects.requireNonNull(zzbfrVar);
        zzbcoVar.zzc(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbfo
            @Override // java.lang.Runnable
            public final void run() {
                zzbfrVar.zzm();
            }
        });
        Executor executor = zzbfrVar.zzf;
        final zzbco zzbcoVar2 = zzbfrVar.zzh;
        Objects.requireNonNull(zzbcoVar2);
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbfp
            @Override // java.lang.Runnable
            public final void run() {
                zzbcoVar2.zzb();
            }
        });
    }
}
