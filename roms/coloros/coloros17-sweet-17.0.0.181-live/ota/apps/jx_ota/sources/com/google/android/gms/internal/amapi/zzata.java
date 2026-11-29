package com.google.android.gms.internal.amapi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class zzata {
    private static final zzata zza = new zzata();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzasi zzb = new zzasi();

    private zzata() {
    }

    public static zzata zza() {
        return zza;
    }

    private <T> zzate<T> zzc(Class<T> cls) {
        ConcurrentMap concurrentMap = this.zzc;
        zzate<T> zzateVarZza = this.zzb.zza(cls);
        zzate<T> zzateVar = (zzate) concurrentMap.putIfAbsent(cls, zzateVarZza);
        return zzateVar != null ? zzateVar : zzateVarZza;
    }

    public final zzate zzb(Class cls) {
        Object obj = this.zzc.get(cls);
        return obj == null ? zzc(cls) : (zzate) obj;
    }
}
