package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzagp extends zzarm implements zzass {
    private static final zzagp zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzafx zzh;

    static {
        zzagp zzagpVar = new zzagp();
        zzb = zzagpVar;
        zzarm.zzaH(zzagp.class, zzagpVar);
    }

    private zzagp() {
    }

    public static zzagn zza() {
        return (zzagn) zzb.zzas();
    }

    public static zzagp zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzagp zzagpVar, String str) {
        str.getClass();
        zzagpVar.zzf |= 1;
        zzagpVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzagp zzagpVar, zzafx zzafxVar) {
        zzafxVar.getClass();
        zzagpVar.zzh = zzafxVar;
        zzagpVar.zzf |= 2;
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
            return new zzagp();
        }
        zzago zzagoVar = null;
        if (i10 == 4) {
            return new zzagn(zzagoVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzagp.class) {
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
