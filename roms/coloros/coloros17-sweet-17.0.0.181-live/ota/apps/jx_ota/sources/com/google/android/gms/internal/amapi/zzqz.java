package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzqz extends zzarm implements zzass {
    private static final zzqz zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzavb zzh;

    static {
        zzqz zzqzVar = new zzqz();
        zzb = zzqzVar;
        zzarm.zzaH(zzqz.class, zzqzVar);
    }

    private zzqz() {
    }

    public static zzqy zza() {
        return (zzqy) zzb.zzas();
    }

    public static zzqz zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzqz zzqzVar, String str) {
        str.getClass();
        zzqzVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzqz zzqzVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzqzVar.zzh = zzavbVar;
        zzqzVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zzqz();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzqy(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqz.class) {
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
