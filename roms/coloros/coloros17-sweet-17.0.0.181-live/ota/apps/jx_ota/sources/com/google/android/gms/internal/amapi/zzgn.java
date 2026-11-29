package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzgn extends zzarm implements zzass {
    private static final zzgn zzb;
    private static volatile zzasy zze;

    static {
        zzgn zzgnVar = new zzgn();
        zzb = zzgnVar;
        zzarm.zzaH(zzgn.class, zzgnVar);
    }

    private zzgn() {
    }

    public static zzgm zza() {
        return (zzgm) zzb.zzas();
    }

    public static zzgn zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzgo zzgoVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzgn();
        }
        if (i10 == 4) {
            return new zzgm(zzgoVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzgn.class) {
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
