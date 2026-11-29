package com.google.android.gms.internal.amapi;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzbyt extends zzarm implements zzass {
    private static final zzarr zzb = new zzbyp();
    private static final zzbyt zze;
    private static volatile zzasy zzf;
    private zzarq zzg = zzarm.zzay();

    static {
        zzbyt zzbytVar = new zzbyt();
        zze = zzbytVar;
        zzarm.zzaH(zzbyt.class, zzbytVar);
    }

    private zzbyt() {
    }

    public static zzbyq zzd() {
        return (zzbyq) zze.zzas();
    }

    public static /* synthetic */ void zzg(zzbyt zzbytVar, Iterable iterable) {
        zzarq zzarqVar = zzbytVar.zzg;
        if (!zzarqVar.zzc()) {
            zzbytVar.zzg = zzarm.zzaz(zzarqVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzbytVar.zzg.zzh(((zzbys) it.next()).zza());
        }
    }

    public final List zzc() {
        return new zzars(this.zzg, zzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠬ", new Object[]{"zzg", zzbyr.zza});
        }
        if (i10 == 3) {
            return new zzbyt();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbyq(zzccdVar);
        }
        if (i10 == 5) {
            return zze;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zzf;
        if (zzariVar == null) {
            synchronized (zzbyt.class) {
                try {
                    zzariVar = zzf;
                    if (zzariVar == null) {
                        zzariVar = new zzari(zze);
                        zzf = zzariVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzariVar;
    }
}
