package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbvu extends zzbvq {
    final /* synthetic */ zzbvw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbvu(zzbvw zzbvwVar, Object obj, zzayp zzaypVar) {
        super(zzbvwVar, obj, zzaypVar);
        Objects.requireNonNull(zzbvwVar);
        this.zzb = zzbvwVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbvq
    public final zzbvp zzf() {
        return new zzbvt(this);
    }
}
