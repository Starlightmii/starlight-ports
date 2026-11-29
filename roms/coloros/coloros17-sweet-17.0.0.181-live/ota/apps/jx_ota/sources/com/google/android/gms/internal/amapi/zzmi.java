package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmi extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzqx zzqxVar = (zzqx) obj;
        zzou zzouVarZza = zzoy.zza();
        zzouVarZza.zze((zzox) zznr.zzb.reverse().convert(zzqxVar.zzd()));
        if (zzqxVar.zzs()) {
            zzouVarZza.zzf((zzpm) zznr.zzc.reverse().convert(zzqxVar.zzj()));
        }
        zzouVarZza.zza((zzov) zznr.zzd.reverse().convert(zzqxVar.zzb()));
        if (zzqxVar.zzq()) {
            zzouVarZza.zzb((zzpm) zznr.zzc.reverse().convert(zzqxVar.zzh()));
        }
        zzouVarZza.zzc((zzow) zznr.zze.reverse().convert(zzqxVar.zzc()));
        if (zzqxVar.zzr()) {
            zzouVarZza.zzd((zzpm) zznr.zzc.reverse().convert(zzqxVar.zzi()));
        }
        return (zzoy) zzouVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzoy zzoyVar = (zzoy) obj;
        zzqt zzqtVarZza = zzqx.zza();
        zzqtVarZza.zze((zzqw) zznr.zzb.convert(zzoyVar.zzd()));
        if (zzoyVar.zzs()) {
            zzqtVarZza.zzf((zzrl) zznr.zzc.convert(zzoyVar.zzj()));
        }
        zzqtVarZza.zza((zzqu) zznr.zzd.convert(zzoyVar.zzb()));
        if (zzoyVar.zzq()) {
            zzqtVarZza.zzb((zzrl) zznr.zzc.convert(zzoyVar.zzh()));
        }
        zzqtVarZza.zzc((zzqv) zznr.zze.convert(zzoyVar.zzc()));
        if (zzoyVar.zzr()) {
            zzqtVarZza.zzd((zzrl) zznr.zzc.convert(zzoyVar.zzi()));
        }
        return (zzqx) zzqtVarZza.zzA();
    }
}
