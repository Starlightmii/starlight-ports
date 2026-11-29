package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqx implements Runnable {
    final /* synthetic */ zzbqy zza;

    public zzbqx(zzbqy zzbqyVar) {
        Objects.requireNonNull(zzbqyVar);
        this.zza = zzbqyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbrb zzbrbVar = this.zza.zzb;
        if (zzbrbVar.zzE) {
            return;
        }
        zzbrbVar.zzz.zzg();
    }
}
