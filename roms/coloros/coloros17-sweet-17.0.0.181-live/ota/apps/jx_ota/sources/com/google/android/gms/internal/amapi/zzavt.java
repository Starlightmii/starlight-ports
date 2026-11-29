package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzavt extends zzavn {
    private final zzavn zza;
    private final zzavs zzb;

    public /* synthetic */ zzavt(zzavn zzavnVar, zzavs zzavsVar, zzavu zzavuVar) {
        this.zza = zzavnVar;
        y.l(zzavsVar, "interceptor");
        this.zzb = zzavsVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final zzavr zza(zzazz zzazzVar, zzavm zzavmVar) {
        return this.zzb.zza(zzazzVar, zzavmVar, this.zza);
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final String zzb() {
        return this.zza.zzb();
    }
}
