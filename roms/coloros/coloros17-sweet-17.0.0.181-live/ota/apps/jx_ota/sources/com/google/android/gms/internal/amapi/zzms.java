package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzms extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzsb zzsbVar = (zzsb) obj;
        zzpw zzpwVarZzc = zzqc.zzc();
        zzpwVarZzc.zzb((zzpx) zzoi.zzb.reverse().convert(zzsbVar.zzd()));
        if (zzsbVar.zzl()) {
            zzpwVarZzc.zzc((zzpm) zzoi.zzd.reverse().convert(zzsbVar.zza()));
        }
        Iterator it = zzsbVar.zzg().iterator();
        while (it.hasNext()) {
            zzpwVarZzc.zza((zzqb) zzoi.zzc.reverse().convert((zzsa) it.next()));
        }
        if (zzsbVar.zzm()) {
            zzpwVarZzc.zzd((zzpm) zzoi.zzd.reverse().convert(zzsbVar.zzb()));
        }
        return (zzqc) zzpwVarZzc.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzqc zzqcVar = (zzqc) obj;
        zzrv zzrvVarZzc = zzsb.zzc();
        zzrvVarZzc.zzb((zzrw) zzoi.zzb.convert(zzqcVar.zzd()));
        if (zzqcVar.zzl()) {
            zzrvVarZzc.zzc((zzrl) zzoi.zzd.convert(zzqcVar.zza()));
        }
        Iterator it = zzqcVar.zzg().iterator();
        while (it.hasNext()) {
            zzrvVarZzc.zza((zzsa) zzoi.zzc.convert((zzqb) it.next()));
        }
        if (zzqcVar.zzm()) {
            zzrvVarZzc.zzd((zzrl) zzoi.zzd.convert(zzqcVar.zzb()));
        }
        return (zzsb) zzrvVarZzc.zzA();
    }
}
