package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqt implements Runnable {
    final /* synthetic */ zzbql zza;
    final /* synthetic */ zzbqz zzb;
    final /* synthetic */ zzbqy zzc;

    public zzbqt(zzbqy zzbqyVar, zzbql zzbqlVar, zzbqz zzbqzVar) {
        this.zza = zzbqlVar;
        this.zzb = zzbqzVar;
        Objects.requireNonNull(zzbqyVar);
        this.zzc = zzbqyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbql zzbqlVar = this.zza;
        synchronized (zzbqlVar.zza) {
            if (zzbqlVar.zzc) {
                return;
            }
            zzbqlVar.zza();
            this.zzc.zzb.zzg.execute(new zzbqs(this, this.zzb));
        }
    }
}
