package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzmm extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzpf zzpfVarZza = zzpm.zza();
        Iterator it = ((zzrl) obj).zzd().iterator();
        while (it.hasNext()) {
            zzpfVarZza.zza((zzpl) zznz.zzb.reverse().convert((zzrk) it.next()));
        }
        return (zzpm) zzpfVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzre zzreVarZza = zzrl.zza();
        Iterator it = ((zzpm) obj).zzd().iterator();
        while (it.hasNext()) {
            zzreVarZza.zza((zzrk) zznz.zzb.convert((zzpl) it.next()));
        }
        return (zzrl) zzreVarZza.zzA();
    }
}
