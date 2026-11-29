package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
abstract class zzhg extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzkc zzkcVar = (zzkc) obj;
        zzhu zzhuVarZza = zzim.zza();
        zzhuVarZza.zzb(zzkcVar.zzm());
        if (zzkcVar.zzx()) {
            zzhuVarZza.zzd(zzkcVar.zzl());
        }
        if (zzkcVar.zzw()) {
            zzhuVarZza.zzc(zzkcVar.zzk());
        }
        zzhuVarZza.zzh((zzil) zzhp.zzb.reverse().convert(zzkcVar.zzh()));
        if (zzkcVar.zzv() && zzkcVar.zzC() == 6) {
            zzhuVarZza.zza((zzia) zzhp.zzc.reverse().convert(zzkcVar.zzb()));
        }
        if (zzkcVar.zzz() && zzkcVar.zzC() == 7) {
            zzb(zzkcVar, zzhuVarZza);
        }
        if (zzkcVar.zzy() && zzkcVar.zzC() == 8) {
            zza(zzkcVar, zzhuVarZza);
        }
        if (zzkcVar.zzB() && zzkcVar.zzC() == 9) {
            zzd(zzkcVar, zzhuVarZza);
        }
        if (zzkcVar.zzA() && zzkcVar.zzC() == 10) {
            zzc(zzkcVar, zzhuVarZza);
        }
        return (zzim) zzhuVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzim zzimVar = (zzim) obj;
        zzjo zzjoVarZza = zzkc.zza();
        zzjoVarZza.zzb(zzimVar.zzl());
        if (zzimVar.zzx()) {
            zzjoVarZza.zzd(zzimVar.zzk());
        }
        if (zzimVar.zzw()) {
            zzjoVarZza.zzc(zzimVar.zzj());
        }
        zzjoVarZza.zzg((zzkb) zzhp.zzb.convert(zzimVar.zzh()));
        if (zzimVar.zzv() && zzimVar.zzC() == 1) {
            zzjoVarZza.zza((zzju) zzhp.zzc.convert(zzimVar.zzb()));
        }
        if (zzimVar.zzz() && zzimVar.zzC() == 2) {
            zzf(zzimVar, zzjoVarZza);
        }
        if (zzimVar.zzy() && zzimVar.zzC() == 3) {
            zze(zzimVar, zzjoVarZza);
        }
        if (zzimVar.zzB() && zzimVar.zzC() == 4) {
            zzh(zzimVar, zzjoVarZza);
        }
        if (zzimVar.zzA() && zzimVar.zzC() == 5) {
            zzg(zzimVar, zzjoVarZza);
        }
        return (zzkc) zzjoVarZza.zzA();
    }

    public abstract void zza(zzkc zzkcVar, zzhu zzhuVar);

    public abstract void zzb(zzkc zzkcVar, zzhu zzhuVar);

    public abstract void zzc(zzkc zzkcVar, zzhu zzhuVar);

    public abstract void zzd(zzkc zzkcVar, zzhu zzhuVar);

    public abstract void zze(zzim zzimVar, zzjo zzjoVar);

    public abstract void zzf(zzim zzimVar, zzjo zzjoVar);

    public abstract void zzg(zzim zzimVar, zzjo zzjoVar);

    public abstract void zzh(zzim zzimVar, zzjo zzjoVar);
}
