package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmv extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzse zzseVar = (zzse) obj;
        zzqd zzqdVarZzc = zzqf.zzc();
        zzqdVarZzc.zzc((zzqe) zzok.zzb.reverse().convert(zzseVar.zzd()));
        if (zzseVar.zzo()) {
            zzqdVarZzc.zzd((zzpm) zzok.zzc.reverse().convert(zzseVar.zzb()));
        }
        if (zzseVar.zzm()) {
            zzqdVarZzc.zza(zzseVar.zzh());
        }
        if (zzseVar.zzn()) {
            zzqdVarZzc.zzb((zzpm) zzok.zzc.reverse().convert(zzseVar.zza()));
        }
        return (zzqf) zzqdVarZzc.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzqf zzqfVar = (zzqf) obj;
        zzsc zzscVarZzc = zzse.zzc();
        zzscVarZzc.zzc((zzsd) zzok.zzb.convert(zzqfVar.zzd()));
        if (zzqfVar.zzo()) {
            zzscVarZzc.zzd((zzrl) zzok.zzc.convert(zzqfVar.zzb()));
        }
        if (zzqfVar.zzm()) {
            zzscVarZzc.zza(zzqfVar.zzh());
        }
        if (zzqfVar.zzn()) {
            zzscVarZzc.zzb((zzrl) zzok.zzc.convert(zzqfVar.zza()));
        }
        return (zzse) zzscVarZzc.zzA();
    }
}
