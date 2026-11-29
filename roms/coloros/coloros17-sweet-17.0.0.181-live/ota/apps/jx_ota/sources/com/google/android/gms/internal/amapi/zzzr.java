package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzzr extends zzarm implements zzass {
    private static final zzzr zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzzr zzzrVar = new zzzr();
        zzb = zzzrVar;
        zzarm.zzaH(zzzr.class, zzzrVar);
    }

    private zzzr() {
    }

    public static zzzr zzc() {
        return zzb;
    }

    public final zzzb zza() {
        return this.zzf == 1 ? (zzzb) this.zzg : zzzb.zze();
    }

    public final boolean zzd() {
        return this.zzf == 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"zzg", "zzf", zzzb.class});
        }
        if (i10 == 3) {
            return new zzzr();
        }
        zzzs zzzsVar = null;
        if (i10 == 4) {
            return new zzzq(zzzsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzzr.class) {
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
