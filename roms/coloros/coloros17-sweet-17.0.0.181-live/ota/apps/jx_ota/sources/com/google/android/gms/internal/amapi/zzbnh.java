package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnh implements Runnable {
    final /* synthetic */ zzbno zza;

    public zzbnh(zzbno zzbnoVar) {
        Objects.requireNonNull(zzbnoVar);
        this.zza = zzbnoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbno zzbnoVar = this.zza;
        zzbnv zzbnvVar = zzbnoVar.zza;
        if (zzbnvVar.zzH == null) {
            if (zzbnoVar.zzb.get() == zzbnv.zzg) {
                zzbnoVar.zzb.set(null);
            }
            zzbnvVar.zzK.zza(zzbnv.zzb);
        }
    }
}
