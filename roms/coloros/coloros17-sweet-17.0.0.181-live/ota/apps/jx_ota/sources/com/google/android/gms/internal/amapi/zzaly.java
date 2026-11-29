package com.google.android.gms.internal.amapi;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzaly extends zzamc {
    private final Map zza;
    private final Map zzb;
    private final zzama zzc;
    private final zzalz zzd;

    public /* synthetic */ zzaly(zzalx zzalxVar, zzamb zzambVar) {
        HashMap map = new HashMap();
        this.zza = map;
        HashMap map2 = new HashMap();
        this.zzb = map2;
        map.putAll(zzalxVar.zzc);
        map2.putAll(zzalxVar.zzd);
        this.zzc = zzalxVar.zze;
        this.zzd = zzalxVar.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzamc
    public final void zza(zzakv zzakvVar, Object obj, Object obj2) {
        zzama zzamaVar = (zzama) this.zza.get(zzakvVar);
        if (zzamaVar != null) {
            zzamaVar.zza(zzakvVar, obj, obj2);
        } else {
            this.zzc.zza(zzakvVar, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzamc
    public final void zzb(zzakv zzakvVar, Iterator it, Object obj) {
        zzalz zzalzVar = (zzalz) this.zzb.get(zzakvVar);
        if (zzalzVar != null) {
            zzalzVar.zza(zzakvVar, it, obj);
            return;
        }
        zzalz zzalzVar2 = this.zzd;
        if (zzalzVar2 != null && !this.zza.containsKey(zzakvVar)) {
            zzalzVar2.zza(zzakvVar, it, obj);
        } else {
            while (it.hasNext()) {
                zza(zzakvVar, it.next(), obj);
            }
        }
    }
}
