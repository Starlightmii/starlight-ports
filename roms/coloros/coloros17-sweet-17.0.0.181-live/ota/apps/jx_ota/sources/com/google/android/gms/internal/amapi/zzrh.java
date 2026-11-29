package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzrh extends zzarm implements zzass {
    private static final zzrh zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzatq zzg;

    static {
        zzrh zzrhVar = new zzrh();
        zzb = zzrhVar;
        zzarm.zzaH(zzrh.class, zzrhVar);
    }

    private zzrh() {
    }

    public static zzrg zza() {
        return (zzrg) zzb.zzas();
    }

    public static zzrh zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzrh zzrhVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzrhVar.zzg = zzatqVar;
        zzrhVar.zzf |= 1;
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
            return new zzrh();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzrg(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzrh.class) {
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
