package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbpc implements zzayz {
    final /* synthetic */ zzayx zza;
    final /* synthetic */ zzbph zzb;

    public zzbpc(zzbph zzbphVar, zzayx zzayxVar) {
        this.zza = zzayxVar;
        Objects.requireNonNull(zzbphVar);
        this.zzb = zzbphVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzayz
    public final void zza(zzawj zzawjVar) {
        zzbph.zzf(this.zzb, this.zza, zzawjVar);
    }
}
