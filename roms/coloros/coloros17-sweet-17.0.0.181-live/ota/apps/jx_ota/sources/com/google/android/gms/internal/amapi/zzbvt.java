package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbvt extends zzbvp {
    final /* synthetic */ zzbvu zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbvt(zzbvu zzbvuVar) {
        super(zzbvuVar);
        Objects.requireNonNull(zzbvuVar);
        this.zzb = zzbvuVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbvp, com.google.android.gms.internal.amapi.zzbvo, com.google.android.gms.internal.amapi.zzayr
    public final void zze(zzawi zzawiVar, zzayy zzayyVar) {
        super.zze(zzawiVar, zzayyVar);
        zzbvu zzbvuVar = this.zzb;
        if (zzbvuVar.zzb.zzf || zzawiVar != zzawi.IDLE) {
            return;
        }
        zzbvuVar.zze().zzc();
    }
}
