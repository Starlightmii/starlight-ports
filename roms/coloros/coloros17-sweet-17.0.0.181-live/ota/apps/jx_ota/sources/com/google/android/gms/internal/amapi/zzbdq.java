package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.z;

/* JADX INFO: loaded from: classes.dex */
public final class zzbdq {
    private final zzbdn zza;
    private final ImmutableMap zzb;

    public static zzbdo zzb() {
        return new zzbdo(null);
    }

    public final d0 zza(int i9, String str) {
        zzbdn zzbdnVar = (zzbdn) this.zzb.getOrDefault(str, this.zza);
        if (zzbdnVar instanceof zzbcx) {
            return ((zzbcx) zzbdnVar).zzb(i9);
        }
        try {
            zzbcf zzbcfVarZza = zzbdnVar.zza(i9);
            return zzbcfVarZza == null ? a0.f6741b : new a0(zzbcfVarZza);
        } catch (Exception e3) {
            z zVar = new z();
            zVar.setException(e3);
            return zVar;
        }
    }

    public zzbdq() {
        this(ImmutableMap.of());
    }

    private zzbdq(ImmutableMap immutableMap) {
        int i9 = zzbdm.zza;
        this.zza = new zzbdk();
        this.zzb = immutableMap;
    }
}
