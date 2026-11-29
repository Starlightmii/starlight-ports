package com.google.android.gms.internal.amapi;

import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzw implements Runnable {
    final /* synthetic */ Intent zza;
    final /* synthetic */ zzx zzb;

    public zzw(zzx zzxVar, Intent intent) {
        this.zza = intent;
        Objects.requireNonNull(zzxVar);
        this.zzb = zzxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = this.zza;
        if ("PLAY_STORE_UPDATE_COMPLETE".equals(intent.getAction())) {
            this.zzb.zzf();
            return;
        }
        if ("android.intent.action.PACKAGE_REPLACED".equals(intent.getAction()) && intent.getData() != null && "com.android.vending".equals(intent.getData().getSchemeSpecificPart())) {
            zzx zzxVar = this.zzb;
            if (zzxVar.zzj != null) {
                zzxVar.zzj.abandon();
            }
            zzxVar.zzf();
        }
    }
}
