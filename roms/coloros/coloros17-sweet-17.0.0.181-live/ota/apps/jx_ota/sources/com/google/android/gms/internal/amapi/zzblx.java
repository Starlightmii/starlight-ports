package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzblx extends zzbks {
    final /* synthetic */ zzbhy zza;
    final /* synthetic */ zzbly zzb;

    public zzblx(zzbly zzblyVar, zzbhy zzbhyVar) {
        this.zza = zzbhyVar;
        Objects.requireNonNull(zzblyVar);
        this.zzb = zzblyVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbks, com.google.android.gms.internal.amapi.zzbhy
    public final void zzl(zzbia zzbiaVar) {
        this.zzb.zzb.zzb();
        this.zza.zzl(new zzblw(this, zzbiaVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbks
    public final zzbhy zzo() {
        return this.zza;
    }
}
