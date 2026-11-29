package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzbdo {
    private final Map zza = new HashMap();

    private zzbdo() {
    }

    public final zzbdo zza(String str, zzbdn zzbdnVar) {
        this.zza.put(str, zzbdnVar);
        return this;
    }

    public final zzbdq zzb() {
        return new zzbdq(ImmutableMap.copyOf(this.zza));
    }

    public /* synthetic */ zzbdo(zzbdp zzbdpVar) {
    }
}
