package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzpi extends zzarm implements zzass {
    private static final zzpi zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzatq zzg;

    static {
        zzpi zzpiVar = new zzpi();
        zzb = zzpiVar;
        zzarm.zzaH(zzpi.class, zzpiVar);
    }

    private zzpi() {
    }

    public static zzph zza() {
        return (zzph) zzb.zzas();
    }

    public static zzpi zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzpi zzpiVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzpiVar.zzg = zzatqVar;
        zzpiVar.zzf |= 1;
    }

    public final zzatq zzd() {
        zzatq zzatqVar = this.zzg;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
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
            return new zzpi();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzph(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzpi.class) {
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

    public final boolean zzg() {
        return (this.zzf & 1) != 0;
    }
}
