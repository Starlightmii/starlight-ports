package com.google.android.gms.internal.amapi;

import com.google.common.base.d0;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbkf implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzbkg zzb;

    public zzbkf(zzbkg zzbkgVar, boolean z10) {
        this.zza = z10;
        Objects.requireNonNull(zzbkgVar);
        this.zzb = zzbkgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza) {
            zzbkj zzbkjVar = this.zzb.zza;
            zzbkjVar.zzg = true;
            if (zzbkjVar.zzu > 0) {
                d0 d0Var = zzbkjVar.zzx;
                d0Var.f6023b = 0L;
                d0Var.f6022a = false;
                d0Var.b();
            }
        }
        this.zzb.zza.zzA = false;
    }
}
