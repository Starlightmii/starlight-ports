package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zztf extends zzarm implements zzass {
    private static final zztf zzb;
    private static volatile zzasy zze;
    private String zzf = "";

    static {
        zztf zztfVar = new zztf();
        zzb = zztfVar;
        zzarm.zzaH(zztf.class, zztfVar);
    }

    private zztf() {
    }

    public static zzte zza() {
        return (zzte) zzb.zzas();
    }

    public static /* synthetic */ void zzd(zztf zztfVar, String str) {
        str.getClass();
        zztfVar.zzf = str;
    }

    public final String zzc() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zztf();
        }
        zztg zztgVar = null;
        if (i10 == 4) {
            return new zzte(zztgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zztf.class) {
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
