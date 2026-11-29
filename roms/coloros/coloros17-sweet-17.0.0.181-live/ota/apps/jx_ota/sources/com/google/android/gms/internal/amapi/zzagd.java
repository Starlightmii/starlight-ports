package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzagd extends zzarm implements zzass {
    private static final zzagd zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzaea zzh;

    static {
        zzagd zzagdVar = new zzagd();
        zzb = zzagdVar;
        zzarm.zzaH(zzagd.class, zzagdVar);
    }

    private zzagd() {
    }

    public static zzagb zza() {
        return (zzagb) zzb.zzas();
    }

    public static zzagd zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzagd zzagdVar, String str) {
        str.getClass();
        zzagdVar.zzf |= 1;
        zzagdVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzagd zzagdVar, zzaea zzaeaVar) {
        zzaeaVar.getClass();
        zzagdVar.zzh = zzaeaVar;
        zzagdVar.zzf |= 2;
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
            return new zzagd();
        }
        zzagc zzagcVar = null;
        if (i10 == 4) {
            return new zzagb(zzagcVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzagd.class) {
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
