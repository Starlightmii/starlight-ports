package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcu extends zzarm implements zzass {
    private static final zzcu zzb;
    private static volatile zzasy zze;

    static {
        zzcu zzcuVar = new zzcu();
        zzb = zzcuVar;
        zzarm.zzaH(zzcu.class, zzcuVar);
    }

    private zzcu() {
    }

    public static zzct zza() {
        return (zzct) zzb.zzas();
    }

    public static zzcu zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzcw zzcwVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzcu();
        }
        if (i10 == 4) {
            return new zzct(zzcwVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcu.class) {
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
