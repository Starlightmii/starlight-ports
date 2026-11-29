package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahn extends zzarm implements zzass {
    private static final zzahn zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzafx zzh;

    static {
        zzahn zzahnVar = new zzahn();
        zzb = zzahnVar;
        zzarm.zzaH(zzahn.class, zzahnVar);
    }

    private zzahn() {
    }

    public static zzahl zza() {
        return (zzahl) zzb.zzas();
    }

    public static zzahn zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzahn zzahnVar, String str) {
        str.getClass();
        zzahnVar.zzf |= 1;
        zzahnVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzahn zzahnVar, zzafx zzafxVar) {
        zzafxVar.getClass();
        zzahnVar.zzh = zzafxVar;
        zzahnVar.zzf |= 2;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဉ\u0001", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zzahn();
        }
        zzahm zzahmVar = null;
        if (i10 == 4) {
            return new zzahl(zzahmVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahn.class) {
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
