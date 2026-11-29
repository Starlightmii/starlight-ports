package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzacx extends zzarm implements zzass {
    private static final zzacx zzb;
    private static volatile zzasy zze;

    static {
        zzacx zzacxVar = new zzacx();
        zzb = zzacxVar;
        zzarm.zzaH(zzacx.class, zzacxVar);
    }

    private zzacx() {
    }

    public static zzacw zza() {
        return (zzacw) zzb.zzas();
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
            return new zzacx();
        }
        if (i10 == 4) {
            return new zzacw(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzacx.class) {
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
