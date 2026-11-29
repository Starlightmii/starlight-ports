package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaxi extends zzbbh {
    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(zzc(), "delegate");
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzbbh
    public zzbbg zza() {
        throw null;
    }

    public final zzbbh zzb(zzavh zzavhVar) {
        ((zzbsl) zzc()).zzc(zzavhVar);
        return this;
    }

    public abstract zzbbh zzc();

    @Override // com.google.android.gms.internal.amapi.zzbbh
    public final zzbbh zzd(zzbbl zzbblVar) {
        ((zzbsl) zzc()).zze(zzbblVar);
        return this;
    }
}
