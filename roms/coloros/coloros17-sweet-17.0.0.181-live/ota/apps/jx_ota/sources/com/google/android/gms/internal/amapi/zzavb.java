package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzavb extends zzarm implements zzass {
    private static final zzavb zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private zzatq zzi;
    private int zzj;
    private int zzk;

    static {
        zzavb zzavbVar = new zzavb();
        zzb = zzavbVar;
        zzarm.zzaH(zzavb.class, zzavbVar);
    }

    private zzavb() {
    }

    public static zzauw zzc() {
        return (zzauw) zzb.zzas();
    }

    public static zzavb zze() {
        return zzb;
    }

    public static /* synthetic */ void zzh(zzavb zzavbVar, zzauy zzauyVar) {
        zzavbVar.zzj = zzauyVar.zza();
        zzavbVar.zzf |= 8;
    }

    public static /* synthetic */ void zzi(zzavb zzavbVar, String str) {
        str.getClass();
        zzavbVar.zzf |= 1;
        zzavbVar.zzg = str;
    }

    public static /* synthetic */ void zzj(zzavb zzavbVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzavbVar.zzi = zzatqVar;
        zzavbVar.zzf |= 4;
    }

    public static /* synthetic */ void zzk(zzavb zzavbVar, zzava zzavaVar) {
        zzavbVar.zzk = zzavaVar.zza();
        zzavbVar.zzf |= 16;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004᠌\u0003\u0005᠌\u0004", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", zzaux.zza, "zzk", zzauz.zza});
        }
        if (i10 == 3) {
            return new zzavb();
        }
        zzavc zzavcVar = null;
        if (i10 == 4) {
            return new zzauw(zzavcVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzavb.class) {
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

    public final String zzg() {
        return this.zzg;
    }
}
