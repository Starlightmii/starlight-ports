package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzzj extends zzarm implements zzass {
    private static final zzzj zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzzb zzg;
    private zzavb zzh;
    private int zzi;

    static {
        zzzj zzzjVar = new zzzj();
        zzb = zzzjVar;
        zzarm.zzaH(zzzj.class, zzzjVar);
    }

    private zzzj() {
    }

    public static zzzj zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new zzzj();
        }
        zzzs zzzsVar = null;
        if (i10 == 4) {
            return new zzzi(zzzsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzzj.class) {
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
