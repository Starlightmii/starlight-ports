package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzzw extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzaco zzacoVarZza = zzacp.zza();
        Iterator it = ((zzafr) obj).zze().iterator();
        while (it.hasNext()) {
            zzacoVarZza.zza((zzadt) zzabq.zzb.reverse().convert((zzaik) it.next()));
        }
        return (zzacp) zzacoVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzafp zzafpVarZza = zzafr.zza();
        Iterator it = ((zzacp) obj).zzc().iterator();
        while (it.hasNext()) {
            zzafpVarZza.zza((zzaik) zzabq.zzb.convert((zzadt) it.next()));
        }
        return (zzafr) zzafpVarZza.zzA();
    }
}
