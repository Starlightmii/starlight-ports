package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzfw extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzgc zzgcVarZza = zzgd.zza();
        Iterator it = ((zzgl) obj).zze().iterator();
        while (it.hasNext()) {
            zzgcVarZza.zza((zzlk) zzfu.zzb.reverse().convert((zzlw) it.next()));
        }
        return (zzgd) zzgcVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzgk zzgkVarZza = zzgl.zza();
        Iterator it = ((zzgd) obj).zzc().iterator();
        while (it.hasNext()) {
            zzgkVarZza.zza((zzlw) zzfu.zzb.convert((zzlk) it.next()));
        }
        return (zzgl) zzgkVarZza.zzA();
    }
}
