package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzmr extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzsf zzsfVar = (zzsf) obj;
        zzpv zzpvVarZzl = zzqg.zzl();
        zzpvVarZzl.zzi(zzsfVar.zzq());
        if (zzsfVar.zzN()) {
            zzpvVarZzl.zzj((zzpm) zzol.zzc.reverse().convert(zzsfVar.zzg()));
        }
        zzpvVarZzl.zzc(zzsfVar.zza());
        if (zzsfVar.zzK()) {
            zzpvVarZzl.zzd((zzpm) zzol.zzc.reverse().convert(zzsfVar.zzc()));
        }
        zzpvVarZzl.zze(zzsfVar.zzp());
        if (zzsfVar.zzL()) {
            zzpvVarZzl.zzf((zzpm) zzol.zzc.reverse().convert(zzsfVar.zzd()));
        }
        zzpvVarZzl.zzg(zzsfVar.zzb());
        if (zzsfVar.zzM()) {
            zzpvVarZzl.zzh((zzpm) zzol.zzc.reverse().convert(zzsfVar.zze()));
        }
        if (zzsfVar.zzQ()) {
            zzpvVarZzl.zzm((zzqf) zzol.zzb.reverse().convert(zzsfVar.zzm()));
        }
        if (zzsfVar.zzR()) {
            zzpvVarZzl.zzn((zzpm) zzol.zzc.reverse().convert(zzsfVar.zzj()));
        }
        zzpvVarZzl.zzo(zzsfVar.zzr());
        if (zzsfVar.zzS()) {
            zzpvVarZzl.zzp((zzpm) zzol.zzc.reverse().convert(zzsfVar.zzk()));
        }
        Iterator it = zzsfVar.zzt().iterator();
        while (it.hasNext()) {
            zzpvVarZzl.zzb((zzqc) zzol.zzd.reverse().convert((zzsb) it.next()));
        }
        if (zzsfVar.zzP()) {
            zzpvVarZzl.zzl((zzpm) zzol.zzc.reverse().convert(zzsfVar.zzi()));
        }
        Iterator it2 = zzsfVar.zzs().iterator();
        while (it2.hasNext()) {
            zzpvVarZzl.zza((zzqc) zzol.zzd.reverse().convert((zzsb) it2.next()));
        }
        if (zzsfVar.zzO()) {
            zzpvVarZzl.zzk((zzpm) zzol.zzc.reverse().convert(zzsfVar.zzh()));
        }
        return (zzqg) zzpvVarZzl.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzqg zzqgVar = (zzqg) obj;
        zzru zzruVarZzl = zzsf.zzl();
        zzruVarZzl.zzi(zzqgVar.zzq());
        if (zzqgVar.zzN()) {
            zzruVarZzl.zzj((zzrl) zzol.zzc.convert(zzqgVar.zzg()));
        }
        zzruVarZzl.zzc(zzqgVar.zza());
        if (zzqgVar.zzK()) {
            zzruVarZzl.zzd((zzrl) zzol.zzc.convert(zzqgVar.zzc()));
        }
        zzruVarZzl.zze(zzqgVar.zzp());
        if (zzqgVar.zzL()) {
            zzruVarZzl.zzf((zzrl) zzol.zzc.convert(zzqgVar.zzd()));
        }
        zzruVarZzl.zzg(zzqgVar.zzb());
        if (zzqgVar.zzM()) {
            zzruVarZzl.zzh((zzrl) zzol.zzc.convert(zzqgVar.zze()));
        }
        if (zzqgVar.zzQ()) {
            zzruVarZzl.zzm((zzse) zzol.zzb.convert(zzqgVar.zzm()));
        }
        if (zzqgVar.zzR()) {
            zzruVarZzl.zzn((zzrl) zzol.zzc.convert(zzqgVar.zzj()));
        }
        zzruVarZzl.zzo(zzqgVar.zzr());
        if (zzqgVar.zzS()) {
            zzruVarZzl.zzp((zzrl) zzol.zzc.convert(zzqgVar.zzk()));
        }
        Iterator it = zzqgVar.zzt().iterator();
        while (it.hasNext()) {
            zzruVarZzl.zzb((zzsb) zzol.zzd.convert((zzqc) it.next()));
        }
        if (zzqgVar.zzP()) {
            zzruVarZzl.zzl((zzrl) zzol.zzc.convert(zzqgVar.zzi()));
        }
        Iterator it2 = zzqgVar.zzs().iterator();
        while (it2.hasNext()) {
            zzruVarZzl.zza((zzsb) zzol.zzd.convert((zzqc) it2.next()));
        }
        if (zzqgVar.zzO()) {
            zzruVarZzl.zzk((zzrl) zzol.zzc.convert(zzqgVar.zzh()));
        }
        return (zzsf) zzruVarZzl.zzA();
    }
}
