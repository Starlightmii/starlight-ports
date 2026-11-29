package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcbs extends zzarm implements zzass {
    private static final zzcbs zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private int zzi;

    static {
        zzcbs zzcbsVar = new zzcbs();
        zzb = zzcbsVar;
        zzarm.zzaH(zzcbs.class, zzcbsVar);
    }

    private zzcbs() {
    }

    public static zzcbi zzc() {
        return (zzcbi) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzcbs zzcbsVar, zzcdy zzcdyVar) {
        zzcbsVar.zzi = zzcdyVar.zza();
        zzcbsVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzcbs zzcbsVar, zzcbl zzcblVar) {
        zzcblVar.getClass();
        zzcbsVar.zzh = zzcblVar;
        zzcbsVar.zzg = 4;
    }

    public static /* synthetic */ void zzh(zzcbs zzcbsVar, zzcbp zzcbpVar) {
        zzcbpVar.getClass();
        zzcbsVar.zzh = zzcbpVar;
        zzcbsVar.zzg = 2;
    }

    public static /* synthetic */ void zzi(zzcbs zzcbsVar, zzcbr zzcbrVar) {
        zzcbrVar.getClass();
        zzcbsVar.zzh = zzcbrVar;
        zzcbsVar.zzg = 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzcdy.zzb(), zzcbp.class, zzcbr.class, zzcbl.class});
        }
        if (i10 == 3) {
            return new zzcbs();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzcbi(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcbs.class) {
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
