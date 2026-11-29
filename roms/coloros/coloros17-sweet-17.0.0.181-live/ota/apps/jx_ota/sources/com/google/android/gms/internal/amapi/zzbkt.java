package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbkt implements zzbia {
    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(zza(), "delegate");
        return dVarE.toString();
    }

    public abstract zzbia zza();

    @Override // com.google.android.gms.internal.amapi.zzbia
    public void zzd(zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbia
    public final void zze(zzazu zzazuVar) {
        zza().zze(zzazuVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzf(zzbtd zzbtdVar) {
        zza().zzf(zzbtdVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzg() {
        zza().zzg();
    }
}
