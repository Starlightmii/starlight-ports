package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzbbq {
    private final zzbbx zza;
    private final Map zzb;

    public /* synthetic */ zzbbq(zzbbx zzbbxVar, Map map, zzbbp zzbbpVar) {
        y.l(zzbbxVar, "serviceDescriptor");
        this.zza = zzbbxVar;
        this.zzb = Collections.unmodifiableMap(new HashMap(map));
    }

    public static zzbbo zza(zzbbx zzbbxVar) {
        return new zzbbo(zzbbxVar, null);
    }

    public final zzbbx zzb() {
        return this.zza;
    }

    public final Collection zzc() {
        return this.zzb.values();
    }
}
