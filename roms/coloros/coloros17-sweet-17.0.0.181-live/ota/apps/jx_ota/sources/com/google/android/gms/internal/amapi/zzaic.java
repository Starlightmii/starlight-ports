package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaic extends zzarm implements zzass {
    private static final zzaic zzb;
    private static volatile zzasy zze;

    static {
        zzaic zzaicVar = new zzaic();
        zzb = zzaicVar;
        zzarm.zzaH(zzaic.class, zzaicVar);
    }

    private zzaic() {
    }

    public static zzaia zza() {
        return (zzaia) zzb.zzas();
    }

    public static zzaic zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzaib zzaibVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzaic();
        }
        if (i10 == 4) {
            return new zzaia(zzaibVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaic.class) {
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
