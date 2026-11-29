package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzce extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzea zzeaVar = (zzea) obj;
        zzcn zzcnVarZza = zzco.zza();
        if (zzeaVar.zzg()) {
            zzcnVarZza.zza((zzlf) zzbx.zzb.reverse().convert(zzeaVar.zzd()));
        }
        return (zzco) zzcnVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzco zzcoVar = (zzco) obj;
        zzdz zzdzVarZza = zzea.zza();
        if (zzcoVar.zzg()) {
            zzdzVarZza.zza((zzlp) zzbx.zzb.convert(zzcoVar.zzd()));
        }
        return (zzea) zzdzVarZza.zzA();
    }
}
