package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahz extends zzarm implements zzass {
    private static final zzahz zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzafx zzh;

    static {
        zzahz zzahzVar = new zzahz();
        zzb = zzahzVar;
        zzarm.zzaH(zzahz.class, zzahzVar);
    }

    private zzahz() {
    }

    public static zzahx zza() {
        return (zzahx) zzb.zzas();
    }

    public static zzahz zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzahz zzahzVar, String str) {
        str.getClass();
        zzahzVar.zzf |= 1;
        zzahzVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzahz zzahzVar, zzafx zzafxVar) {
        zzafxVar.getClass();
        zzahzVar.zzh = zzafxVar;
        zzahzVar.zzf |= 2;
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
            return new zzahz();
        }
        zzahy zzahyVar = null;
        if (i10 == 4) {
            return new zzahx(zzahyVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahz.class) {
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
