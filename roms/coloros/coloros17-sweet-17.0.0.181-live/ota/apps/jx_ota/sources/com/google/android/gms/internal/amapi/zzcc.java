package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
abstract class zzcc extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzef zzefVar = (zzef) obj;
        zzcp zzcpVarZze = zzcv.zze();
        zzcpVarZze.zzf(zzefVar.zzl());
        if (zzefVar.zzy() && zzefVar.zzB() == 3) {
            zzcpVarZze.zze((zzcu) zzbz.zzb.reverse().convert(zzefVar.zzh()));
        }
        if (zzefVar.zzu() && zzefVar.zzB() == 4) {
            zzcpVarZze.zza((zzcm) zzbz.zzc.reverse().convert(zzefVar.zzc()));
        }
        if (zzefVar.zzz() && zzefVar.zzB() == 5) {
            zzb(zzefVar, zzcpVarZze);
        }
        if (zzefVar.zzx() && zzefVar.zzB() == 6) {
            zzcpVarZze.zzd((zzco) zzbz.zzd.reverse().convert(zzefVar.zzg()));
        }
        if (zzefVar.zzv() && zzefVar.zzB() == 7) {
            zza(zzefVar, zzcpVarZze);
        }
        if (zzefVar.zzA()) {
            zzcpVarZze.zzg(zzefVar.zzb());
        }
        if (zzefVar.zzw()) {
            zzcpVarZze.zzc(zzefVar.zza());
        }
        return (zzcv) zzcpVarZze.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzcv zzcvVar = (zzcv) obj;
        zzdy zzdyVarZze = zzef.zze();
        zzdyVarZze.zzg(zzcvVar.zzj());
        if (zzcvVar.zzv() && zzcvVar.zzx() == 1) {
            zzdyVarZze.zze((zzec) zzbz.zzb.convert(zzcvVar.zzh()));
        }
        if (zzcvVar.zzr() && zzcvVar.zzx() == 2) {
            zzdyVarZze.zza((zzdu) zzbz.zzc.convert(zzcvVar.zzc()));
        }
        if (zzcvVar.zzs() && zzcvVar.zzx() == 3) {
            zzc(zzcvVar, zzdyVarZze);
        }
        if (zzcvVar.zzu() && zzcvVar.zzx() == 4) {
            zzdyVarZze.zzd((zzea) zzbz.zzd.convert(zzcvVar.zzd()));
        }
        if (zzcvVar.zzw()) {
            zzdyVarZze.zzh(zzcvVar.zzb());
        }
        if (zzcvVar.zzt()) {
            zzdyVarZze.zzc(zzcvVar.zza());
        }
        return (zzef) zzdyVarZze.zzA();
    }

    public abstract void zza(zzef zzefVar, zzcp zzcpVar);

    public abstract void zzb(zzef zzefVar, zzcp zzcpVar);

    public abstract void zzc(zzcv zzcvVar, zzdy zzdyVar);
}
