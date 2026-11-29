package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class zzbnd extends zzayr {
    zzazb zza;
    final /* synthetic */ zzbnv zzb;

    public /* synthetic */ zzbnd(zzbnv zzbnvVar, zzbnu zzbnuVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zzb = zzbnvVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzayr
    public final /* bridge */ /* synthetic */ zzayx zza(zzayo zzayoVar) {
        zzbnv zzbnvVar = this.zzb;
        zzbnvVar.zzd.zzd();
        y.p("Channel is being terminated", !zzbnvVar.zzM);
        return new zzbns(zzbnvVar, zzayoVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzayr
    public final zzbco zzb() {
        return this.zzb.zzd;
    }

    @Override // com.google.android.gms.internal.amapi.zzayr
    public final ScheduledExecutorService zzc() {
        return this.zzb.zzq;
    }

    @Override // com.google.android.gms.internal.amapi.zzayr
    public final void zzd() {
        zzbco zzbcoVar = this.zzb.zzd;
        zzbcoVar.zzd();
        zzbcoVar.zzc(new zzbnc(this));
        zzbcoVar.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzayr
    public final void zze(zzawi zzawiVar, zzayy zzayyVar) {
        zzbnv zzbnvVar = this.zzb;
        zzbnvVar.zzd.zzd();
        y.l(zzawiVar, "newState");
        y.l(zzayyVar, "newPicker");
        if (this != zzbnvVar.zzE || zzbnvVar.zzF) {
            return;
        }
        zzbnvVar.zzJ.zzl(zzayyVar);
        if (zzawiVar != zzawi.SHUTDOWN) {
            zzbnvVar.zzS.zzb(2, "Entering {0} state with picker: {1}", zzawiVar, zzayyVar);
            zzbnvVar.zzz.zza(zzawiVar);
        }
    }
}
