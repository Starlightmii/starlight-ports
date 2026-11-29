package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
abstract class zzsu extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zztv zztvVar = (zztv) obj;
        zztb zztbVarZza = zztd.zza();
        zztbVarZza.zzb(zztvVar.zzi());
        if (zztvVar.zzn()) {
            zztbVarZza.zza(zztvVar.zzh());
        }
        zztbVarZza.zzc((zztc) zzsy.zzb.reverse().convert(zztvVar.zzc()));
        if (zztvVar.zzm()) {
            zza(zztvVar, zztbVarZza);
        }
        return (zztd) zztbVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zztd zztdVar = (zztd) obj;
        zztr zztrVarZzb = zztv.zzb();
        zztrVarZzb.zzb(zztdVar.zze());
        if (zztdVar.zzj()) {
            zztrVarZzb.zza(zztdVar.zzd());
        }
        zztrVarZzb.zzc((zzts) zzsy.zzb.convert(zztdVar.zzb()));
        return (zztv) zztrVarZzb.zzA();
    }

    public abstract void zza(zztv zztvVar, zztb zztbVar);
}
