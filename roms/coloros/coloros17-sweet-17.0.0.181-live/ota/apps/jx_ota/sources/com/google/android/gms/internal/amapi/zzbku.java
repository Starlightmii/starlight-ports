package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbku implements zzbig {
    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(zza(), "delegate");
        return dVarE.toString();
    }

    public abstract zzbig zza();

    @Override // com.google.android.gms.internal.amapi.zzayl
    public final zzayd zzc() {
        return zza().zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzbib
    public zzbhy zze(zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzavz[] zzavzVarArr) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzboj
    public final Runnable zzf(zzboi zzboiVar) {
        return zza().zzf(zzboiVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzboj
    public void zzr(zzbcf zzbcfVar) {
        zza().zzr(zzbcfVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbig
    public final zzavg zzt() {
        return zza().zzt();
    }
}
