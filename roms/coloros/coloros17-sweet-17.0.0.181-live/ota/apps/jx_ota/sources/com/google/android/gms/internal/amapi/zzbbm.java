package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzbbm implements zzbbk {
    private final zzbbl zza;
    private final zzbbk zzb;

    private zzbbm(zzbbl zzbblVar, zzbbk zzbbkVar) {
        y.l(zzbblVar, "interceptor");
        this.zza = zzbblVar;
        this.zzb = zzbbkVar;
    }

    public static zzbbm zzb(zzbbl zzbblVar, zzbbk zzbbkVar) {
        return new zzbbm(zzbblVar, zzbbkVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbk
    public final zzbbi zza(zzbbj zzbbjVar, zzazu zzazuVar) {
        return this.zza.zza(zzbbjVar, zzazuVar, this.zzb);
    }
}
