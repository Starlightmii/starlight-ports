package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzhj extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzhw zzhwVarZza = zzhy.zza();
        zzhwVarZza.zza((zzhx) zzht.zzb.reverse().convert(((zzjs) obj).zzb()));
        return (zzhy) zzhwVarZza.zzA();
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzjq zzjqVarZza = zzjs.zza();
        zzjqVarZza.zza((zzjr) zzht.zzb.convert(((zzhy) obj).zzb()));
        return (zzjs) zzjqVarZza.zzA();
    }
}
