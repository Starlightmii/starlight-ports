package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzuf extends zzarm implements zzass {
    private static final zzuf zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzavb zzg;

    static {
        zzuf zzufVar = new zzuf();
        zzb = zzufVar;
        zzarm.zzaH(zzuf.class, zzufVar);
    }

    private zzuf() {
    }

    public static zzue zza() {
        return (zzue) zzb.zzas();
    }

    public static zzuf zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzuf zzufVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzufVar.zzg = zzavbVar;
        zzufVar.zzf |= 1;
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
            return new zzuf();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zzue(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzuf.class) {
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
