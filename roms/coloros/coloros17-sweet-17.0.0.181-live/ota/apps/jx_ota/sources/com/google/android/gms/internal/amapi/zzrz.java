package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzrz extends zzarm implements zzass {
    private static final zzrz zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzrz zzrzVar = new zzrz();
        zzb = zzrzVar;
        zzarm.zzaH(zzrz.class, zzrzVar);
    }

    private zzrz() {
    }

    public static zzry zze() {
        return (zzry) zzb.zzas();
    }

    public static zzrz zzh() {
        return zzb;
    }

    public final int zza() {
        return this.zzh;
    }

    public final int zzb() {
        return this.zzf;
    }

    public final int zzc() {
        return this.zzg;
    }

    public final int zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new zzrz();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzry(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzrz.class) {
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
