package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzags extends zzarm implements zzass {
    private static final zzags zzb;
    private static volatile zzasy zze;

    static {
        zzags zzagsVar = new zzags();
        zzb = zzagsVar;
        zzarm.zzaH(zzags.class, zzagsVar);
    }

    private zzags() {
    }

    public static zzagq zza() {
        return (zzagq) zzb.zzas();
    }

    public static zzags zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzagr zzagrVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzags();
        }
        if (i10 == 4) {
            return new zzagq(zzagrVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzags.class) {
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
