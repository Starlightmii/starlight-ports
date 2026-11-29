package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzany extends zzanw {
    private static final Map zza;
    private final zzalk zzb;

    static {
        EnumMap enumMap = new EnumMap(zzalk.class);
        for (zzalk zzalkVar : zzalk.values()) {
            zzany[] zzanyVarArr = new zzany[10];
            for (int i9 = 0; i9 < 10; i9++) {
                zzanyVarArr[i9] = new zzany(i9, zzalkVar, zzall.zzf());
            }
            enumMap.put(zzalkVar, zzanyVarArr);
        }
        zza = Collections.unmodifiableMap(enumMap);
    }

    private zzany(int i9, zzalk zzalkVar, zzall zzallVar) {
        super(zzallVar, i9);
        zzaog.zza(zzalkVar, "format char");
        this.zzb = zzalkVar;
        if (zzallVar.zzj()) {
            zzalkVar.zze();
            return;
        }
        int iZza = zzalkVar.zza();
        iZza = zzallVar.zzk() ? iZza & 65503 : iZza;
        StringBuilder sb2 = new StringBuilder("%");
        zzallVar.zzh(sb2);
        sb2.append((char) iZza);
    }

    public static zzany zza(int i9, zzalk zzalkVar, zzall zzallVar) {
        if (i9 >= 10 || !zzallVar.zzj()) {
            return new zzany(i9, zzalkVar, zzallVar);
        }
        zzany[] zzanyVarArr = (zzany[]) zza.get(zzalkVar);
        zzaog.zza(zzanyVarArr, "default parameter");
        return zzanyVarArr[i9];
    }

    @Override // com.google.android.gms.internal.amapi.zzanw
    public final void zzb(zzanx zzanxVar, Object obj) {
        zzanxVar.zzd(obj, this.zzb, zzd());
    }
}
