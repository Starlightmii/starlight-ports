package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzmp extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrt zzrtVar = (zzrt) obj;
        zzpn zzpnVarZzb = zzpu.zzb();
        Iterator it = zzrtVar.zze().iterator();
        while (it.hasNext()) {
            zzpnVarZzb.zza((zzpt) zzoe.zzb.reverse().convert((zzrs) it.next()));
        }
        if (zzrtVar.zzi()) {
            zzpnVarZzb.zzb((zzpm) zzoe.zzc.reverse().convert(zzrtVar.zza()));
        }
        return (zzpu) zzpnVarZzb.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpu zzpuVar = (zzpu) obj;
        zzrm zzrmVarZzb = zzrt.zzb();
        Iterator it = zzpuVar.zze().iterator();
        while (it.hasNext()) {
            zzrmVarZzb.zza((zzrs) zzoe.zzb.convert((zzpt) it.next()));
        }
        if (zzpuVar.zzi()) {
            zzrmVarZzb.zzb((zzrl) zzoe.zzc.convert(zzpuVar.zza()));
        }
        return (zzrt) zzrmVarZzb.zzA();
    }
}
