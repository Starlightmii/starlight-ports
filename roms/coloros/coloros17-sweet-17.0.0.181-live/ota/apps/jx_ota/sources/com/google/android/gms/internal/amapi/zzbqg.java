package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqg implements Runnable {
    final /* synthetic */ zzbrb zza;

    public zzbqg(zzbrb zzbrbVar) {
        Objects.requireNonNull(zzbrbVar);
        this.zza = zzbrbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbrb zzbrbVar = this.zza;
        if (zzbrbVar.zzE) {
            return;
        }
        zzbrbVar.zzz.zzg();
    }
}
