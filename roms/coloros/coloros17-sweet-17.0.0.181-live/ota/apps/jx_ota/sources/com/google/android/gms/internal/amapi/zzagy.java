package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzagy extends zzarm implements zzass {
    private static final zzagy zzb;
    private static volatile zzasy zze;

    static {
        zzagy zzagyVar = new zzagy();
        zzb = zzagyVar;
        zzarm.zzaH(zzagy.class, zzagyVar);
    }

    private zzagy() {
    }

    public static zzagw zza() {
        return (zzagw) zzb.zzas();
    }

    public static zzagy zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzagx zzagxVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzagy();
        }
        if (i10 == 4) {
            return new zzagw(zzagxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzagy.class) {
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
