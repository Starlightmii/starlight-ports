package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzka extends zzarm implements zzass {
    private static final zzka zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzik zzg;

    static {
        zzka zzkaVar = new zzka();
        zzb = zzkaVar;
        zzarm.zzaH(zzka.class, zzkaVar);
    }

    private zzka() {
    }

    public static zzjz zzb() {
        return (zzjz) zzb.zzas();
    }

    public static zzka zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzka zzkaVar, zzik zzikVar) {
        zzikVar.getClass();
        zzkaVar.zzg = zzikVar;
        zzkaVar.zzf |= 1;
    }

    public final zzik zza() {
        zzik zzikVar = this.zzg;
        return zzikVar == null ? zzik.zzc() : zzikVar;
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
            return new zzka();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzjz(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzka.class) {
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
