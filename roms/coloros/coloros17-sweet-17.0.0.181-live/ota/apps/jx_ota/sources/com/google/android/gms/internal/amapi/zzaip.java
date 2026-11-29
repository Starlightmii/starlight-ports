package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaip extends zzarm implements zzass {
    private static final zzaip zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;

    static {
        zzaip zzaipVar = new zzaip();
        zzb = zzaipVar;
        zzarm.zzaH(zzaip.class, zzaipVar);
    }

    private zzaip() {
    }

    public static zzain zza() {
        return (zzain) zzb.zzas();
    }

    public static /* synthetic */ void zzc(zzaip zzaipVar, zzadu zzaduVar) {
        zzaipVar.zzg = zzaduVar.zza();
        zzaipVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzaip();
        }
        zzaio zzaioVar = null;
        if (i10 == 4) {
            return new zzain(zzaioVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaip.class) {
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
