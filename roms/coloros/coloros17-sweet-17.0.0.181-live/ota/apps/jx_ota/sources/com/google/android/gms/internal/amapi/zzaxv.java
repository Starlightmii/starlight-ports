package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;

/* JADX INFO: loaded from: classes.dex */
public final class zzaxv {
    private final zzbcf zza;
    private final Object zzb;

    public /* synthetic */ zzaxv(zzbcf zzbcfVar, Object obj, zzavs zzavsVar, zzaxw zzaxwVar) {
        y.l(zzbcfVar, ClientDataEntity.COL_STATUS);
        this.zza = zzbcfVar;
        this.zzb = obj;
    }

    public static zzaxu zza() {
        return new zzaxu(null);
    }

    public final zzbcf zzb() {
        return this.zza;
    }

    public final Object zzc() {
        return this.zzb;
    }
}
