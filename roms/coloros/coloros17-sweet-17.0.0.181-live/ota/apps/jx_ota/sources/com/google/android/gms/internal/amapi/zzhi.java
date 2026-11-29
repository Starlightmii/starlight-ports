package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
abstract class zzhi extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzks zzksVar = (zzks) obj;
        zzip zzipVarZza = zzjb.zza();
        if (zzksVar.zzp() && zzksVar.zzv() == 2) {
            zzipVarZza.zza((zzir) zzhr.zzb.reverse().convert(zzksVar.zzb()));
        }
        if (zzksVar.zzr() && zzksVar.zzv() == 4) {
            zzb(zzksVar, zzipVarZza);
        }
        if (zzksVar.zzu() && zzksVar.zzv() == 5) {
            zze(zzksVar, zzipVarZza);
        }
        if (zzksVar.zzs() && zzksVar.zzv() == 6) {
            zzc(zzksVar, zzipVarZza);
        }
        if (zzksVar.zzt() && zzksVar.zzv() == 7) {
            zzd(zzksVar, zzipVarZza);
        }
        if (zzksVar.zzq()) {
            zza(zzksVar, zzipVarZza);
        }
        return (zzjb) zzipVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzjb zzjbVar = (zzjb) obj;
        zzkh zzkhVarZza = zzks.zza();
        if (zzjbVar.zzn() && zzjbVar.zzs() == 1) {
            zzkhVarZza.zza((zzkj) zzhr.zzb.convert(zzjbVar.zzb()));
        }
        if (zzjbVar.zzo() && zzjbVar.zzs() == 2) {
            zzf(zzjbVar, zzkhVarZza);
        }
        if (zzjbVar.zzr() && zzjbVar.zzs() == 3) {
            zzi(zzjbVar, zzkhVarZza);
        }
        if (zzjbVar.zzp() && zzjbVar.zzs() == 4) {
            zzg(zzjbVar, zzkhVarZza);
        }
        if (zzjbVar.zzq() && zzjbVar.zzs() == 5) {
            zzh(zzjbVar, zzkhVarZza);
        }
        return (zzks) zzkhVarZza.zzA();
    }

    public abstract void zza(zzks zzksVar, zzip zzipVar);

    public abstract void zzb(zzks zzksVar, zzip zzipVar);

    public abstract void zzc(zzks zzksVar, zzip zzipVar);

    public abstract void zzd(zzks zzksVar, zzip zzipVar);

    public abstract void zze(zzks zzksVar, zzip zzipVar);

    public abstract void zzf(zzjb zzjbVar, zzkh zzkhVar);

    public abstract void zzg(zzjb zzjbVar, zzkh zzkhVar);

    public abstract void zzh(zzjb zzjbVar, zzkh zzkhVar);

    public abstract void zzi(zzjb zzjbVar, zzkh zzkhVar);
}
