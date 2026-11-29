package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zziy extends zzarm implements zzass {
    private static final zziy zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zziy zziyVar = new zziy();
        zzb = zziyVar;
        zzarm.zzaH(zziy.class, zziyVar);
    }

    private zziy() {
    }

    public static zzix zza() {
        return (zzix) zzb.zzas();
    }

    public static zziy zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zziy();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzix(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zziy.class) {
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
