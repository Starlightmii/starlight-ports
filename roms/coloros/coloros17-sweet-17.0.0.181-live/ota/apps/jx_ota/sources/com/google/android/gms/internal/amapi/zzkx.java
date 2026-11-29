package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e3;
import g5.b;
import g5.c;
import g5.d;
import g5.e;
import g5.f;
import g5.h;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzkx {
    public static h zza(zzlf zzlfVar) {
        if (ImmutableMap.of() == null) {
            throw new NullPointerException("Null entriesMap");
        }
        Map mapZze = zzlfVar.zze();
        e3 e3Var = new e3(4);
        for (String str : mapZze.keySet()) {
            zzlh zzlhVar = (zzlh) mapZze.get(str);
            if (zzlhVar != null) {
                d bVar = c.f9148a;
                int iZzz = zzlhVar.zzz();
                int i9 = iZzz - 1;
                if (iZzz == 0) {
                    throw null;
                }
                switch (i9) {
                    case 0:
                        bVar = new b(Boolean.valueOf(zzlhVar.zzr()), 0);
                        break;
                    case 1:
                        String strZzj = zzlhVar.zzj();
                        Objects.requireNonNull(strZzj);
                        bVar = new b(strZzj, 6);
                        break;
                    case 2:
                        bVar = new b(Integer.valueOf(zzlhVar.zzc()), 4);
                        break;
                    case 3:
                        bVar = new b(Long.valueOf(zzlhVar.zzd()), 5);
                        break;
                    case 4:
                        bVar = new b(Float.valueOf(zzlhVar.zzb()), 3);
                        break;
                    case 5:
                        bVar = new b(Double.valueOf(zzlhVar.zza()), 2);
                        break;
                    case 6:
                        h hVarZza = zza(zzlhVar.zze());
                        Objects.requireNonNull(hVarZza);
                        bVar = new b(hVarZza, 1);
                        break;
                }
                e3Var.g(str, new f(bVar));
            }
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) e3Var.b(true));
        if (immutableMapCopyOf != null) {
            return new e(immutableMapCopyOf);
        }
        throw new NullPointerException("Null entriesMap");
    }
}
