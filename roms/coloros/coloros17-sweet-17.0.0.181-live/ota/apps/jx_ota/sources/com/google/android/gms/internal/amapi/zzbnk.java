package com.google.android.gms.internal.amapi;

import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnk implements Runnable {
    final /* synthetic */ zzbnn zza;
    final /* synthetic */ zzbno zzb;

    public zzbnk(zzbno zzbnoVar, zzbnn zzbnnVar) {
        this.zza = zzbnnVar;
        Objects.requireNonNull(zzbnoVar);
        this.zzb = zzbnoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbno zzbnoVar = this.zzb;
        if (zzbnoVar.zzb.get() != zzbnv.zzg) {
            this.zza.zzn();
            return;
        }
        zzbnv zzbnvVar = zzbnoVar.zza;
        if (zzbnvVar.zzH == null) {
            zzbnvVar.zzH = new LinkedHashSet();
            zzbnvVar.zze.zzc(zzbnvVar.zzI, true);
        }
        zzbnvVar.zzH.add(this.zza);
    }
}
