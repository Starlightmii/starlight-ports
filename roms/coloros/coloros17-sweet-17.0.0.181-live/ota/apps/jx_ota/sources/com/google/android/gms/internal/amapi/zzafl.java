package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzafl extends zzarm implements zzass {
    private static final zzafl zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzaip zzg;

    static {
        zzafl zzaflVar = new zzafl();
        zzb = zzaflVar;
        zzarm.zzaH(zzafl.class, zzaflVar);
    }

    private zzafl() {
    }

    public static zzafj zza() {
        return (zzafj) zzb.zzas();
    }

    public static zzafl zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzafl zzaflVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zzaflVar.zzg = zzaipVar;
        zzaflVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzafl();
        }
        zzafk zzafkVar = null;
        if (i10 == 4) {
            return new zzafj(zzafkVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzafl.class) {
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
