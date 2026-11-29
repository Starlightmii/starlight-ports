package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmn extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrk zzrkVar = (zzrk) obj;
        zzpg zzpgVarZza = zzpl.zza();
        if (zzrkVar.zzj() && zzrkVar.zzk() == 4) {
            zzpgVarZza.zza((zzpi) zzny.zzd.reverse().convert(zzrkVar.zzb()));
        }
        zzpgVarZza.zzc((zzpk) zzny.zzc.reverse().convert(zzrkVar.zzd()));
        zzpgVarZza.zzb((zzpj) zzny.zzb.reverse().convert(zzrkVar.zzc()));
        return (zzpl) zzpgVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpl zzplVar = (zzpl) obj;
        zzrf zzrfVarZza = zzrk.zza();
        if (zzplVar.zzj() && zzplVar.zzk() == 1) {
            zzrfVarZza.zza((zzrh) zzny.zzd.convert(zzplVar.zzb()));
        }
        zzrfVarZza.zzc((zzrj) zzny.zzc.convert(zzplVar.zzd()));
        zzrfVarZza.zzb((zzri) zzny.zzb.convert(zzplVar.zzc()));
        return (zzrk) zzrfVarZza.zzA();
    }
}
