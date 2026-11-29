package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzafu extends zzarm implements zzass {
    private static final zzafu zzb;
    private static volatile zzasy zze;

    static {
        zzafu zzafuVar = new zzafu();
        zzb = zzafuVar;
        zzarm.zzaH(zzafu.class, zzafuVar);
    }

    private zzafu() {
    }

    public static zzafs zza() {
        return (zzafs) zzb.zzas();
    }

    public static zzafu zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzaft zzaftVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzafu();
        }
        if (i10 == 4) {
            return new zzafs(zzaftVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzafu.class) {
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
