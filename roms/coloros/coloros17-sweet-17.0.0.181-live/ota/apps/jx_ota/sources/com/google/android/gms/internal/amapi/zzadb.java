package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzadb extends zzarm implements zzass {
    private static final zzadb zzb;
    private static volatile zzasy zze;

    static {
        zzadb zzadbVar = new zzadb();
        zzb = zzadbVar;
        zzarm.zzaH(zzadb.class, zzadbVar);
    }

    private zzadb() {
    }

    public static zzada zza() {
        return (zzada) zzb.zzas();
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
            return new zzadb();
        }
        if (i10 == 4) {
            return new zzada(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzadb.class) {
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
