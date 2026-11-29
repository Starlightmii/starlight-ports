package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzadd extends zzarm implements zzass {
    private static final zzadd zzb;
    private static volatile zzasy zze;

    static {
        zzadd zzaddVar = new zzadd();
        zzb = zzaddVar;
        zzarm.zzaH(zzadd.class, zzaddVar);
    }

    private zzadd() {
    }

    public static zzadc zza() {
        return (zzadc) zzb.zzas();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzadx zzadxVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzadd();
        }
        if (i10 == 4) {
            return new zzadc(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzadd.class) {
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
