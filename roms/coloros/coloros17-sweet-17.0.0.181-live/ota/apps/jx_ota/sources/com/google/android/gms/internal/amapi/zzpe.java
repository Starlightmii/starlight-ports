package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzpe extends zzarm implements zzass {
    private static final zzpe zzb;
    private static volatile zzasy zze;
    private String zzf = "";

    static {
        zzpe zzpeVar = new zzpe();
        zzb = zzpeVar;
        zzarm.zzaH(zzpe.class, zzpeVar);
    }

    private zzpe() {
    }

    public static zzpd zza() {
        return (zzpd) zzb.zzas();
    }

    public static zzpe zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzpe zzpeVar, String str) {
        str.getClass();
        zzpeVar.zzf = str;
    }

    public final String zzd() {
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
            return new zzpe();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpd(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzpe.class) {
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
