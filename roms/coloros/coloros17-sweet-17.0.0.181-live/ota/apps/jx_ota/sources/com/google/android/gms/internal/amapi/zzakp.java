package com.google.android.gms.internal.amapi;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzakp {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();

    public abstract Object zza();

    public final Object zzb(zzakn zzaknVar, zzalu zzaluVar) {
        ConcurrentHashMap concurrentHashMap = this.zza;
        Object obj = concurrentHashMap.get(zzaknVar);
        if (obj != null) {
            return obj;
        }
        Object objZza = zza();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(zzaknVar, objZza);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iZza = zzaluVar.zza();
        zzako zzakoVar = null;
        for (int i9 = 0; i9 < iZza; i9++) {
            if (zzakg.zzf.equals(zzaluVar.zzb(i9))) {
                Object objZzd = zzaluVar.zzd(i9);
                if (objZzd instanceof zzakt) {
                    if (zzakoVar == null) {
                        zzakoVar = new zzako(this, zzaknVar);
                    }
                    ((zzakt) objZzd).zza();
                }
            }
        }
        return objZza;
    }
}
