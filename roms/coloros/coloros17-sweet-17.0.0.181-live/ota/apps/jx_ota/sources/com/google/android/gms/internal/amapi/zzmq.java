package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzmq extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrs zzrsVar = (zzrs) obj;
        zzpp zzppVarZzd = zzpt.zzd();
        Iterator it = zzrsVar.zzi().iterator();
        while (it.hasNext()) {
            zzppVarZzd.zza((zzpq) zzod.zzb.reverse().convert((zzrp) it.next()));
        }
        if (zzrsVar.zzp()) {
            zzppVarZzd.zzb((zzpm) zzod.zzc.reverse().convert(zzrsVar.zza()));
        }
        zzppVarZzd.zze((zzps) zzod.zzd.reverse().convert(zzrsVar.zzg()));
        if (zzrsVar.zzr()) {
            zzppVarZzd.zzf((zzpm) zzod.zzc.reverse().convert(zzrsVar.zzc()));
        }
        zzppVarZzd.zzc((zzpr) zzod.zze.reverse().convert(zzrsVar.zze()));
        if (zzrsVar.zzq()) {
            zzppVarZzd.zzd((zzpm) zzod.zzc.reverse().convert(zzrsVar.zzb()));
        }
        return (zzpt) zzppVarZzd.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpt zzptVar = (zzpt) obj;
        zzro zzroVarZzd = zzrs.zzd();
        Iterator it = zzptVar.zzi().iterator();
        while (it.hasNext()) {
            zzroVarZzd.zza((zzrp) zzod.zzb.convert((zzpq) it.next()));
        }
        if (zzptVar.zzp()) {
            zzroVarZzd.zzb((zzrl) zzod.zzc.convert(zzptVar.zza()));
        }
        zzroVarZzd.zze((zzrr) zzod.zzd.convert(zzptVar.zzg()));
        if (zzptVar.zzr()) {
            zzroVarZzd.zzf((zzrl) zzod.zzc.convert(zzptVar.zzc()));
        }
        zzroVarZzd.zzc((zzrq) zzod.zze.convert(zzptVar.zze()));
        if (zzptVar.zzq()) {
            zzroVarZzd.zzd((zzrl) zzod.zzc.convert(zzptVar.zzb()));
        }
        return (zzrs) zzroVarZzd.zzA();
    }
}
