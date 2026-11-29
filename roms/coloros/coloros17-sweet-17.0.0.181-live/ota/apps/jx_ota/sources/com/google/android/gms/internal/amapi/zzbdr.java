package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbdr implements zzbsq {
    final /* synthetic */ zzbds zza;
    private final zzbsq zzb;

    public zzbdr(zzbds zzbdsVar, zzbsq zzbsqVar) {
        Objects.requireNonNull(zzbdsVar);
        this.zza = zzbdsVar;
        this.zzb = zzbsqVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsq
    public final zzavg zza(zzavg zzavgVar) {
        this.zzb.zza(zzavgVar);
        return zzavgVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsq
    public final void zzb(zzbsn zzbsnVar, String str, zzazu zzazuVar) {
        this.zzb.zzb(zzbsnVar, str, zzazuVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbsq
    public final void zzc() {
        this.zzb.zzc();
        zzbds.zzb(this.zza);
    }
}
