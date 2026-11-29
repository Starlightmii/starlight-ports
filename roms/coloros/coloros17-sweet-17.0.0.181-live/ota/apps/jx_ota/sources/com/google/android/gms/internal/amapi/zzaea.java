package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaea extends zzarm implements zzass {
    private static final zzaea zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzadm zzg;

    static {
        zzaea zzaeaVar = new zzaea();
        zzb = zzaeaVar;
        zzarm.zzaH(zzaea.class, zzaeaVar);
    }

    private zzaea() {
    }

    public static zzady zza() {
        return (zzady) zzb.zzas();
    }

    public static /* synthetic */ void zzc(zzaea zzaeaVar, zzadm zzadmVar) {
        zzadmVar.getClass();
        zzaeaVar.zzg = zzadmVar;
        zzaeaVar.zzf |= 1;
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
            return new zzaea();
        }
        zzadz zzadzVar = null;
        if (i10 == 4) {
            return new zzady(zzadzVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaea.class) {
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
