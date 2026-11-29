package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
class zzbkv extends zzazj {
    private final zzazj zza;

    public zzbkv(zzazj zzazjVar) {
        this.zza = zzazjVar;
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "delegate");
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final zzavr zza(zzazz zzazzVar, zzavm zzavmVar) {
        return this.zza.zza(zzazzVar, zzavmVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final String zzb() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzazj
    public zzazj zzd() {
        zzazj zzazjVar = this.zza;
        ((zzbnv) zzazjVar).zzB();
        return zzazjVar;
    }
}
