package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqu implements Runnable {
    final /* synthetic */ zzbqy zza;

    public zzbqu(zzbqy zzbqyVar) {
        Objects.requireNonNull(zzbqyVar);
        this.zza = zzbqyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbrb zzbrbVar = this.zza.zzb;
        zzbrbVar.zzE = true;
        zzbrbVar.zzz.zzd(zzbrbVar.zzx.zza, zzbrbVar.zzx.zzb, zzbrbVar.zzx.zzc);
    }
}
