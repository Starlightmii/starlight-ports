package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
final class zzblk {
    private final HashMap zza = new LinkedHashMap();

    public final zzblk zza(zzbbq zzbbqVar) {
        this.zza.put(zzbbqVar.zzb().zzb(), zzbbqVar);
        return this;
    }

    public final zzblm zzb() {
        HashMap map = new HashMap();
        HashMap map2 = this.zza;
        Iterator it = map2.values().iterator();
        while (it.hasNext()) {
            for (zzbbn zzbbnVar : ((zzbbq) it.next()).zzc()) {
                map.put(zzbbnVar.zza().zzh(), zzbbnVar);
            }
        }
        return new zzblm(Collections.unmodifiableList(new ArrayList(map2.values())), Collections.unmodifiableMap(map), null);
    }
}
