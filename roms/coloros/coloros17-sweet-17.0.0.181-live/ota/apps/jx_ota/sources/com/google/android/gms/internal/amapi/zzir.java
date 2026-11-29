package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzir extends zzarm implements zzass {
    private static final zzir zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzir zzirVar = new zzir();
        zzb = zzirVar;
        zzarm.zzaH(zzir.class, zzirVar);
    }

    private zzir() {
    }

    public static zziq zza() {
        return (zziq) zzb.zzas();
    }

    public static zzir zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzir zzirVar, Iterable iterable) {
        zzart zzartVar = zzirVar.zzf;
        if (!zzartVar.zzc()) {
            zzirVar.zzf = zzarm.zzaB(zzartVar);
        }
        zzaps.zzao(iterable, zzirVar.zzf);
    }

    public final List zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzir();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zziq(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzir.class) {
                try {
                    zzariVar = zze;
                    if (zzariVar == null) {
                        zzariVar = new zzari(zzb);
                        zze = zzariVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzariVar;
    }
}
