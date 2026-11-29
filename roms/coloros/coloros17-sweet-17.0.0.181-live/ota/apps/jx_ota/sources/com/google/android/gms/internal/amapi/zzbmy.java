package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmy implements zzboi {
    final /* synthetic */ zzbnv zza;

    public /* synthetic */ zzbmy(zzbnv zzbnvVar, zzbnu zzbnuVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final zzavg zza(zzavg zzavgVar) {
        return zzavgVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zzd(boolean z10) {
        zzbnv zzbnvVar = this.zza;
        zzbnvVar.zze.zzc(zzbnvVar.zzJ, z10);
        if (z10) {
            zzbnvVar.zzaa();
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zzf(zzbcf zzbcfVar, zzbka zzbkaVar) {
        y.p("Channel must have been shut down", this.zza.zzL.get());
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zzg() {
        zzbnv zzbnvVar = this.zza;
        y.p("Channel must have been shut down", zzbnvVar.zzL.get());
        zzbnvVar.zzM = true;
        zzbnvVar.zzam(false);
        zzbnv.zzV(zzbnvVar);
    }
}
