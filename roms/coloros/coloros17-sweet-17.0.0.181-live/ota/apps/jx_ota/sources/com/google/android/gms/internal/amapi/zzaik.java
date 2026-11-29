package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaik extends zzarm implements zzass {
    private static final zzaik zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzadt zzg;

    static {
        zzaik zzaikVar = new zzaik();
        zzb = zzaikVar;
        zzarm.zzaH(zzaik.class, zzaikVar);
    }

    private zzaik() {
    }

    public static zzaii zzb() {
        return (zzaii) zzb.zzas();
    }

    public static zzaik zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzaik zzaikVar, zzadt zzadtVar) {
        zzadtVar.getClass();
        zzaikVar.zzg = zzadtVar;
        zzaikVar.zzf |= 1;
    }

    public final zzadt zza() {
        zzadt zzadtVar = this.zzg;
        return zzadtVar == null ? zzadt.zzh() : zzadtVar;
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
            return new zzaik();
        }
        zzaij zzaijVar = null;
        if (i10 == 4) {
            return new zzaii(zzaijVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaik.class) {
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
