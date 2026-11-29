package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbil extends zzbij {
    final /* synthetic */ zzbiz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbil(zzbiz zzbizVar, zzawu zzawuVar) {
        super(zzawuVar);
        Objects.requireNonNull(zzbizVar);
        this.zza = zzbizVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        this.zza.zzp();
    }
}
