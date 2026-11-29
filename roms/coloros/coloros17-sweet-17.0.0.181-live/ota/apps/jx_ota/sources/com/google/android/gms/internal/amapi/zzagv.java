package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzagv extends zzarm implements zzass {
    private static final zzagv zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzaga zzh;

    static {
        zzagv zzagvVar = new zzagv();
        zzb = zzagvVar;
        zzarm.zzaH(zzagv.class, zzagvVar);
    }

    private zzagv() {
    }

    public static zzagt zza() {
        return (zzagt) zzb.zzas();
    }

    public static zzagv zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzagv zzagvVar, String str) {
        str.getClass();
        zzagvVar.zzf |= 1;
        zzagvVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzagv zzagvVar, zzaga zzagaVar) {
        zzagaVar.getClass();
        zzagvVar.zzh = zzagaVar;
        zzagvVar.zzf |= 2;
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
            return new zzagv();
        }
        zzagu zzaguVar = null;
        if (i10 == 4) {
            return new zzagt(zzaguVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzagv.class) {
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
