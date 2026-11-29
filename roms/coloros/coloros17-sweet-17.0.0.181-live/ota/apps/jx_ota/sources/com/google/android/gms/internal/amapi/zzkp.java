package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzkp extends zzarm implements zzass {
    private static final zzkp zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zziy zzg;

    static {
        zzkp zzkpVar = new zzkp();
        zzb = zzkpVar;
        zzarm.zzaH(zzkp.class, zzkpVar);
    }

    private zzkp() {
    }

    public static zzko zzb() {
        return (zzko) zzb.zzas();
    }

    public static zzkp zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzkp zzkpVar, zziy zziyVar) {
        zziyVar.getClass();
        zzkpVar.zzg = zziyVar;
        zzkpVar.zzf |= 1;
    }

    public final zziy zza() {
        zziy zziyVar = this.zzg;
        return zziyVar == null ? zziy.zzc() : zziyVar;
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
            return new zzkp();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzko(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzkp.class) {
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
