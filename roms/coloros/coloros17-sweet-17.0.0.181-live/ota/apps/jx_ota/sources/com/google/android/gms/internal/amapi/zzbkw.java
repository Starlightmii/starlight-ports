package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
class zzbkw extends zzbaq {
    private final zzbaq zzb;

    public zzbkw(zzbaq zzbaqVar) {
        y.l(zzbaqVar, "delegate can not be null");
        this.zzb = zzbaqVar;
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzb, "delegate");
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final String zza() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzb() {
        this.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public void zzc() {
        this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public void zzd(zzbal zzbalVar) {
        this.zzb.zzd(zzbalVar);
    }
}
