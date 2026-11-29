package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblw extends zzbkt {
    final /* synthetic */ zzbia zza;
    final /* synthetic */ zzblx zzb;

    public zzblw(zzblx zzblxVar, zzbia zzbiaVar) {
        this.zza = zzbiaVar;
        Objects.requireNonNull(zzblxVar);
        this.zzb = zzblxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbkt
    public final zzbia zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzbkt, com.google.android.gms.internal.amapi.zzbia
    public final void zzd(zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        this.zzb.zzb.zzb.zza(zzbcfVar.zzm());
        this.zza.zzd(zzbcfVar, zzbhzVar, zzazuVar);
    }
}
