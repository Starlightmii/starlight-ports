package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzzv extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzacm zzacmVarZza = zzacn.zza();
        Iterator it = ((zzafi) obj).zzd().iterator();
        while (it.hasNext()) {
            zzacmVarZza.zzb((zzadt) zzabp.zzb.reverse().convert((zzaik) it.next()));
        }
        return (zzacn) zzacmVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzafg zzafgVarZza = zzafi.zza();
        Iterator it = ((zzacn) obj).zzc().iterator();
        while (it.hasNext()) {
            zzafgVarZza.zza((zzaik) zzabp.zzb.convert((zzadt) it.next()));
        }
        return (zzafi) zzafgVarZza.zzA();
    }
}
