package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzfr extends zzarm implements zzass {
    private static final zzfr zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzef zzg;

    static {
        zzfr zzfrVar = new zzfr();
        zzb = zzfrVar;
        zzarm.zzaH(zzfr.class, zzfrVar);
    }

    private zzfr() {
    }

    public static zzfr zzc() {
        return zzb;
    }

    public final zzef zza() {
        zzef zzefVar = this.zzg;
        return zzefVar == null ? zzef.zzk() : zzefVar;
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
            return new zzfr();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzfq(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzfr.class) {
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
