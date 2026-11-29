package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzfl extends zzarm implements zzass {
    private static final zzfl zzb;
    private static volatile zzasy zze;

    static {
        zzfl zzflVar = new zzfl();
        zzb = zzflVar;
        zzarm.zzaH(zzfl.class, zzflVar);
    }

    private zzfl() {
    }

    public static zzfk zza() {
        return (zzfk) zzb.zzas();
    }

    public static zzfl zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzfs zzfsVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzfl();
        }
        if (i10 == 4) {
            return new zzfk(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzfl.class) {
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
