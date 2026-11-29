package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzafi extends zzarm implements zzass {
    private static final zzafi zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzafi zzafiVar = new zzafi();
        zzb = zzafiVar;
        zzarm.zzaH(zzafi.class, zzafiVar);
    }

    private zzafi() {
    }

    public static zzafg zza() {
        return (zzafg) zzb.zzas();
    }

    public static zzafi zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzafi zzafiVar, zzaik zzaikVar) {
        zzaikVar.getClass();
        zzart zzartVar = zzafiVar.zzf;
        if (!zzartVar.zzc()) {
            zzafiVar.zzf = zzarm.zzaB(zzartVar);
        }
        zzafiVar.zzf.add(zzaikVar);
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
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzf", zzaik.class});
        }
        if (i10 == 3) {
            return new zzafi();
        }
        zzafh zzafhVar = null;
        if (i10 == 4) {
            return new zzafg(zzafhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzafi.class) {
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
