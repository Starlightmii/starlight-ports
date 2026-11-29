package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcbr extends zzarm implements zzass {
    private static final zzcbr zzb;
    private static volatile zzasy zze;

    static {
        zzcbr zzcbrVar = new zzcbr();
        zzb = zzcbrVar;
        zzarm.zzaH(zzcbr.class, zzcbrVar);
    }

    private zzcbr() {
    }

    public static zzcbq zzc() {
        return (zzcbq) zzb.zzas();
    }

    public static zzcbr zze() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzccd zzccdVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzcbr();
        }
        if (i10 == 4) {
            return new zzcbq(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcbr.class) {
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
