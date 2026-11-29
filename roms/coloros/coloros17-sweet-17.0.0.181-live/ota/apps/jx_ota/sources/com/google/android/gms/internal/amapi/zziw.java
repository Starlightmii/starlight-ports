package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zziw extends zzarm implements zzass {
    private static final zziw zzb;
    private static volatile zzasy zze;
    private zzasl zzg = zzasl.zza();
    private String zzf = "";

    static {
        zziw zziwVar = new zziw();
        zzb = zziwVar;
        zzarm.zzaH(zziw.class, zziwVar);
    }

    private zziw() {
    }

    public static zziw zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001Ȉ\u00022", new Object[]{"zzf", "zzg", zziv.zza});
        }
        if (i10 == 3) {
            return new zziw();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zziu(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zziw.class) {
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
