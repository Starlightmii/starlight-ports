package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmt extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzsa zzsaVar = (zzsa) obj;
        zzpy zzpyVarZzc = zzqb.zzc();
        if (zzsaVar.zzn() && zzsaVar.zzp() == 2) {
            zzpyVarZzc.zzc((zzqa) zzoh.zzb.reverse().convert(zzsaVar.zzd()));
        }
        if (zzsaVar.zzl() && zzsaVar.zzp() == 3) {
            zzpyVarZzc.zza(zzsaVar.zzg());
        }
        if (zzsaVar.zzo()) {
            zzpyVarZzc.zzd((zzpm) zzoh.zzc.reverse().convert(zzsaVar.zzb()));
        }
        if (zzsaVar.zzm()) {
            zzpyVarZzc.zzb((zzpm) zzoh.zzc.reverse().convert(zzsaVar.zza()));
        }
        return (zzqb) zzpyVarZzc.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzqb zzqbVar = (zzqb) obj;
        zzrx zzrxVarZzc = zzsa.zzc();
        if (zzqbVar.zzn() && zzqbVar.zzp() == 1) {
            zzrxVarZzc.zzc((zzrz) zzoh.zzb.convert(zzqbVar.zzd()));
        }
        if (zzqbVar.zzl() && zzqbVar.zzp() == 2) {
            zzrxVarZzc.zza(zzqbVar.zzg());
        }
        if (zzqbVar.zzo()) {
            zzrxVarZzc.zzd((zzrl) zzoh.zzc.convert(zzqbVar.zzb()));
        }
        if (zzqbVar.zzm()) {
            zzrxVarZzc.zzb((zzrl) zzoh.zzc.convert(zzqbVar.zza()));
        }
        return (zzsa) zzrxVarZzc.zzA();
    }
}
