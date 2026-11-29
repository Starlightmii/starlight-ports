package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzik extends zzarm implements zzass {
    private static final zzik zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;
    private int zzh;

    static {
        zzik zzikVar = new zzik();
        zzb = zzikVar;
        zzarm.zzaH(zzik.class, zzikVar);
    }

    private zzik() {
    }

    public static zzik zzc() {
        return zzb;
    }

    public final zzij zza() {
        return this.zzf == 2 ? (zzij) this.zzg : zzij.zzb();
    }

    public final int zzd() {
        int i9 = this.zzf;
        if (i9 != 0) {
            return i9 != 2 ? 0 : 1;
        }
        return 2;
    }

    public final int zze() {
        int i9 = this.zzh;
        int i10 = 2;
        if (i9 != 0) {
            if (i9 == 1) {
                i10 = 3;
            } else if (i9 == 2) {
                i10 = 4;
            } else if (i9 != 3) {
                i10 = i9 != 4 ? 0 : 6;
            } else {
                i10 = 5;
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
            return zzarm.zzaE(zzb, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"zzg", "zzf", "zzh", zzij.class});
        }
        if (i10 == 3) {
            return new zzik();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzif(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzik.class) {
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
