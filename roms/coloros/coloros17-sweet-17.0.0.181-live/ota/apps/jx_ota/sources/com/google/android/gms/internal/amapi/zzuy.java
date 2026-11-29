package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzuy extends zzarm implements zzass {
    private static final zzuy zzb;
    private static volatile zzasy zze;

    static {
        zzuy zzuyVar = new zzuy();
        zzb = zzuyVar;
        zzarm.zzaH(zzuy.class, zzuyVar);
    }

    private zzuy() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzvg zzvgVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzuy();
        }
        if (i10 == 4) {
            return new zzux(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzuy.class) {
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
