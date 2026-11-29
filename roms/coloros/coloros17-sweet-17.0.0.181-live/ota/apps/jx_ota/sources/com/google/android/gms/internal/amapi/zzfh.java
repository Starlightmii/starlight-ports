package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzfh extends zzarm implements zzass {
    private static final zzfh zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzfh zzfhVar = new zzfh();
        zzb = zzfhVar;
        zzarm.zzaH(zzfh.class, zzfhVar);
    }

    private zzfh() {
    }

    public static zzfh zzb() {
        return zzb;
    }

    public final int zzc() {
        int i9 = this.zzf;
        int i10 = 2;
        if (i9 != 0) {
            if (i9 != 1) {
                i10 = i9 != 2 ? 0 : 4;
            } else {
                i10 = 3;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzfh();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzfg(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzfh.class) {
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
