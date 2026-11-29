package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzjd extends zzarm implements zzass {
    private static final zzjd zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzjd zzjdVar = new zzjd();
        zzb = zzjdVar;
        zzarm.zzaH(zzjd.class, zzjdVar);
    }

    private zzjd() {
    }

    public static zzjd zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u00015\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000", new Object[]{"zzg", "zzf"});
        }
        if (i10 == 3) {
            return new zzjd();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzjc(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzjd.class) {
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
