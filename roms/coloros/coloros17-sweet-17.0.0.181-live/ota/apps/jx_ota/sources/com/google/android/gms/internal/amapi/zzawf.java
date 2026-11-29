package com.google.android.gms.internal.amapi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzawf {
    public static final /* synthetic */ int zza = 0;
    private static final zzawf zzb = new zzawf(new zzawb(), zzawc.zza);
    private final ConcurrentMap zzc = new ConcurrentHashMap();

    public zzawf(zzawe... zzaweVarArr) {
        for (int i9 = 0; i9 < 2; i9++) {
            zzawe zzaweVar = zzaweVarArr[i9];
            this.zzc.put(zzaweVar.zza(), zzaweVar);
        }
    }

    public static zzawf zza() {
        return zzb;
    }
}
