package com.google.android.gms.internal.amapi;

import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzu implements Runnable {
    final /* synthetic */ Intent zza;
    final /* synthetic */ zzv zzb;

    public zzu(zzv zzvVar, Intent intent) {
        this.zza = intent;
        Objects.requireNonNull(zzvVar);
        this.zzb = zzvVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzv.zzd(this.zzb, Long.valueOf(this.zza.getLongExtra("extra_download_id", -1L)));
    }
}
