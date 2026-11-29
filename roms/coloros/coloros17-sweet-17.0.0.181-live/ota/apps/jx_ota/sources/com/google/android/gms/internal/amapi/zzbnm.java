package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnm implements Runnable {
    final /* synthetic */ zzbnn zza;

    public zzbnm(zzbnn zzbnnVar) {
        Objects.requireNonNull(zzbnnVar);
        this.zza = zzbnnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbnn zzbnnVar = this.zza;
        zzbnv zzbnvVar = zzbnnVar.zzd.zza;
        if (zzbnvVar.zzH != null) {
            zzbnvVar.zzH.remove(zzbnnVar);
            if (zzbnvVar.zzH.isEmpty()) {
                zzbnvVar.zze.zzc(zzbnvVar.zzI, false);
                zzbnvVar.zzH = null;
                if (zzbnvVar.zzL.get()) {
                    zzbnvVar.zzK.zza(zzbnv.zzb);
                }
            }
        }
    }
}
