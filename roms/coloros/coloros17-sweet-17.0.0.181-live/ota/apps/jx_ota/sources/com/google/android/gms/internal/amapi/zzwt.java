package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzwt extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzyl zzylVarZza = zzym.zza();
        Iterator it = ((zzzp) obj).zzd().iterator();
        while (it.hasNext()) {
            zzylVarZza.zzb((zzlk) zzwy.zzb.reverse().convert((zzlw) it.next()));
        }
        return (zzym) zzylVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzzo zzzoVarZza = zzzp.zza();
        Iterator it = ((zzym) obj).zzc().iterator();
        while (it.hasNext()) {
            zzzoVarZza.zza((zzlw) zzwy.zzb.convert((zzlk) it.next()));
        }
        return (zzzp) zzzoVarZza.zzA();
    }
}
