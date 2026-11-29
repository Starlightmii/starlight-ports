package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahb extends zzarm implements zzass {
    private static final zzahb zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzaga zzh;

    static {
        zzahb zzahbVar = new zzahb();
        zzb = zzahbVar;
        zzarm.zzaH(zzahb.class, zzahbVar);
    }

    private zzahb() {
    }

    public static zzagz zza() {
        return (zzagz) zzb.zzas();
    }

    public static zzahb zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzahb zzahbVar, String str) {
        str.getClass();
        zzahbVar.zzf |= 1;
        zzahbVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzahb zzahbVar, zzaga zzagaVar) {
        zzagaVar.getClass();
        zzahbVar.zzh = zzagaVar;
        zzahbVar.zzf |= 2;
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
            return new zzahb();
        }
        zzaha zzahaVar = null;
        if (i10 == 4) {
            return new zzagz(zzahaVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahb.class) {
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
