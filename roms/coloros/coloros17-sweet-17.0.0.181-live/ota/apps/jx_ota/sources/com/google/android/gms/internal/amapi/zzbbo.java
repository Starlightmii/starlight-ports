package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import dc.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzbbo {
    private final String zza;
    private final zzbbx zzb;
    private final Map zzc = new HashMap();

    public /* synthetic */ zzbbo(zzbbx zzbbxVar, zzbbp zzbbpVar) {
        y.l(zzbbxVar, "serviceDescriptor");
        this.zzb = zzbbxVar;
        this.zza = zzbbxVar.zzb();
    }

    public final zzbbo zza(zzbbn zzbbnVar) {
        zzazz zzazzVarZza = zzbbnVar.zza();
        String strZzi = zzazzVarZza.zzi();
        String str = this.zza;
        y.j(str.equals(strZzi), "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, zzazzVarZza.zzh());
        String strZzh = zzazzVarZza.zzh();
        Map map = this.zzc;
        y.s(!map.containsKey(strZzh), "Method by same name already registered: %s", strZzh);
        map.put(strZzh, zzbbnVar);
        return this;
    }

    public final zzbbq zzb() {
        zzbbx zzbbxVar = this.zzb;
        if (zzbbxVar == null) {
            Map map = this.zzc;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                arrayList.add(((zzbbn) it.next()).zza());
            }
            zzbbxVar = new zzbbx(this.zza, arrayList);
        }
        Map map2 = this.zzc;
        HashMap map3 = new HashMap(map2);
        for (zzazz zzazzVar : zzbbxVar.zzc()) {
            zzbbn zzbbnVar = (zzbbn) map3.remove(zzazzVar.zzh());
            if (zzbbnVar == null) {
                throw new IllegalStateException("No method bound for descriptor entry ".concat(String.valueOf(zzazzVar.zzh())));
            }
            if (zzbbnVar.zza() != zzazzVar) {
                throw new IllegalStateException(a.u("Bound method for ", zzazzVar.zzh(), " not same instance as method in service descriptor"));
            }
        }
        if (map3.size() <= 0) {
            return new zzbbq(zzbbxVar, map2, null);
        }
        throw new IllegalStateException("No entry in descriptor matching bound method ".concat(String.valueOf(((zzbbn) map3.values().iterator().next()).zza().zzh())));
    }
}
