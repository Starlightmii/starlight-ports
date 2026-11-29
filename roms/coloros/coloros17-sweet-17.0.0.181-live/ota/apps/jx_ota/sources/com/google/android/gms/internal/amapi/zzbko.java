package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzbko implements zzbib {
    final zzbcf zza;
    private final zzbhz zzb;

    public zzbko(zzbcf zzbcfVar, zzbhz zzbhzVar) {
        y.f("error must not be OK", !zzbcfVar.zzm());
        this.zza = zzbcfVar;
        this.zzb = zzbhzVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzayl
    public final zzayd zzc() {
        throw new UnsupportedOperationException("Not a real transport");
    }

    @Override // com.google.android.gms.internal.amapi.zzbib
    public final zzbhy zze(zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzavz[] zzavzVarArr) {
        return new zzbkn(this.zza, this.zzb, zzavzVarArr);
    }
}
