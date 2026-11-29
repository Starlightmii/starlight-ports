package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbkr extends zzazd {
    private final zzawi zza;
    private final zzayy zzb;
    private final zzbcf zzc;

    public zzbkr(zzawi zzawiVar, zzayy zzayyVar, zzbcf zzbcfVar) {
        Objects.requireNonNull(zzawiVar, "state");
        this.zza = zzawiVar;
        Objects.requireNonNull(zzayyVar, "picker");
        this.zzb = zzayyVar;
        Objects.requireNonNull(zzbcfVar, "acceptAddressesStatus");
        this.zzc = zzbcfVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzayp
    public final zzazb zza(zzayr zzayrVar) {
        return new zzbkq(this, zzayrVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final int zzb() {
        return 5;
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final String zzd() {
        return "fixed_picker_lb_internal";
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final boolean zze() {
        return true;
    }
}
