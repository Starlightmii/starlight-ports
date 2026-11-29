package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzfp extends zzarm implements zzass {
    private static final zzfp zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzap zzh;
    private zzap zzi;
    private zzavb zzj;

    static {
        zzfp zzfpVar = new zzfp();
        zzb = zzfpVar;
        zzarm.zzaH(zzfp.class, zzfpVar);
    }

    private zzfp() {
    }

    public static zzfo zza() {
        return (zzfo) zzb.zzas();
    }

    public static zzfp zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzfp zzfpVar, zzap zzapVar) {
        zzapVar.getClass();
        zzfpVar.zzi = zzapVar;
        zzfpVar.zzf |= 2;
    }

    public static /* synthetic */ void zze(zzfp zzfpVar, String str) {
        str.getClass();
        zzfpVar.zzg = str;
    }

    public static /* synthetic */ void zzg(zzfp zzfpVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzfpVar.zzj = zzavbVar;
        zzfpVar.zzf |= 4;
    }

    public static /* synthetic */ void zzh(zzfp zzfpVar, zzap zzapVar) {
        zzapVar.getClass();
        zzfpVar.zzh = zzapVar;
        zzfpVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new zzfp();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzfo(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzfp.class) {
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
