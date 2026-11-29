package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzagm extends zzarm implements zzass {
    private static final zzagm zzb;
    private static volatile zzasy zze;

    static {
        zzagm zzagmVar = new zzagm();
        zzb = zzagmVar;
        zzarm.zzaH(zzagm.class, zzagmVar);
    }

    private zzagm() {
    }

    public static zzagk zza() {
        return (zzagk) zzb.zzas();
    }

    public static zzagm zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzagl zzaglVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzagm();
        }
        if (i10 == 4) {
            return new zzagk(zzaglVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzagm.class) {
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
