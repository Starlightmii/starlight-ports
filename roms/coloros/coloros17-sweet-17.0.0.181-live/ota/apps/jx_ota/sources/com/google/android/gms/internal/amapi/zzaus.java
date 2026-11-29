package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaus extends zzarm implements zzass {
    private static final zzaus zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzatq zzh;
    private int zzj;
    private String zzg = "";
    private String zzi = "";
    private String zzk = "";
    private zzaqj zzl = zzaqj.zza;
    private String zzm = "";
    private String zzn = "";

    static {
        zzaus zzausVar = new zzaus();
        zzb = zzausVar;
        zzarm.zzaH(zzaus.class, zzausVar);
    }

    private zzaus() {
    }

    public static zzaus zzd(zzaqj zzaqjVar) throws zzasa {
        return (zzaus) zzarm.zzaw(zzb, zzaqjVar);
    }

    public final String zze() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဈ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ည\u0005\u0007ဈ\u0006\bဈ\u0007", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", zzauq.zza, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i10 == 3) {
            return new zzaus();
        }
        zzaur zzaurVar = null;
        if (i10 == 4) {
            return new zzaup(zzaurVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaus.class) {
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
