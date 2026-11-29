package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class zzws extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzyj zzyjVarZza = zzyk.zza();
        Iterator it = ((zzzn) obj).zzd().iterator();
        while (it.hasNext()) {
            zzyjVarZza.zzb((zzlk) zzwx.zzb.reverse().convert((zzlw) it.next()));
        }
        return (zzyk) zzyjVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzzm zzzmVarZza = zzzn.zza();
        Iterator it = ((zzyk) obj).zzc().iterator();
        while (it.hasNext()) {
            zzzmVarZza.zza((zzlw) zzwx.zzb.convert((zzlk) it.next()));
        }
        return (zzzn) zzzmVarZza.zzA();
    }
}
