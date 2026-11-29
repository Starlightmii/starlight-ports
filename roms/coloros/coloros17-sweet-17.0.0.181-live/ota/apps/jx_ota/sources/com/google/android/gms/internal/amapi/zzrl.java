package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzrl extends zzarm implements zzass {
    private static final zzrl zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzrl zzrlVar = new zzrl();
        zzb = zzrlVar;
        zzarm.zzaH(zzrl.class, zzrlVar);
    }

    private zzrl() {
    }

    public static zzre zza() {
        return (zzre) zzb.zzas();
    }

    public static zzrl zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzrl zzrlVar, zzrk zzrkVar) {
        zzrkVar.getClass();
        zzart zzartVar = zzrlVar.zzf;
        if (!zzartVar.zzc()) {
            zzrlVar.zzf = zzarm.zzaB(zzartVar);
        }
        zzrlVar.zzf.add(zzrkVar);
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
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzf", zzrk.class});
        }
        if (i10 == 3) {
            return new zzrl();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzre(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzrl.class) {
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
