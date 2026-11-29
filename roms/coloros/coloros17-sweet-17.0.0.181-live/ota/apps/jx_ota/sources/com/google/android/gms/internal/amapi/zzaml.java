package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzaml extends zzamn {
    private final Map zza;

    public /* synthetic */ zzaml(zzalu zzaluVar, zzalu zzaluVar2, zzamm zzammVar) {
        super(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzd(linkedHashMap, zzaluVar);
        zzd(linkedHashMap, zzaluVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((zzakv) entry.getKey()).zzi()) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.zza = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void zzd(Map map, zzalu zzaluVar) {
        for (int i9 = 0; i9 < zzaluVar.zza(); i9++) {
            zzakv zzakvVarZzb = zzaluVar.zzb(i9);
            Object obj = map.get(zzakvVarZzb);
            if (zzakvVarZzb.zzi()) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(zzakvVarZzb, arrayList);
                }
                arrayList.add(zzakvVarZzb.zze(zzaluVar.zzd(i9)));
            } else {
                map.put(zzakvVarZzb, zzakvVarZzb.zze(zzaluVar.zzd(i9)));
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzamn
    public final int zza() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.amapi.zzamn
    public final Set zzb() {
        return this.zza.keySet();
    }

    @Override // com.google.android.gms.internal.amapi.zzamn
    public final void zzc(zzamc zzamcVar, Object obj) {
        for (Map.Entry entry : this.zza.entrySet()) {
            zzakv zzakvVar = (zzakv) entry.getKey();
            Object value = entry.getValue();
            if (zzakvVar.zzi()) {
                zzamcVar.zzb(zzakvVar, ((List) value).iterator(), obj);
            } else {
                zzamcVar.zza(zzakvVar, value, obj);
            }
        }
    }
}
