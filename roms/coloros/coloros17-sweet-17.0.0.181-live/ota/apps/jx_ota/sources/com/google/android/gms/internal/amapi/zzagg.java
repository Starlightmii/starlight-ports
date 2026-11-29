package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzagg extends zzarm implements zzass {
    private static final zzagg zzb;
    private static volatile zzasy zze;

    static {
        zzagg zzaggVar = new zzagg();
        zzb = zzaggVar;
        zzarm.zzaH(zzagg.class, zzaggVar);
    }

    private zzagg() {
    }

    public static zzage zza() {
        return (zzage) zzb.zzas();
    }

    public static zzagg zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzagf zzagfVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzagg();
        }
        if (i10 == 4) {
            return new zzage(zzagfVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzagg.class) {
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
