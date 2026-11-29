package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbxm extends zzarm implements zzass {
    private static final zzbxm zzb;
    private static volatile zzasy zze;

    static {
        zzbxm zzbxmVar = new zzbxm();
        zzb = zzbxmVar;
        zzarm.zzaH(zzbxm.class, zzbxmVar);
    }

    private zzbxm() {
    }

    public static zzbxl zzc() {
        return (zzbxl) zzb.zzas();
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
            return new zzbxm();
        }
        if (i10 == 4) {
            return new zzbxl(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbxm.class) {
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
