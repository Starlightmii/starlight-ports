package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzccc extends zzarm implements zzass {
    private static final zzccc zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private int zzi;

    static {
        zzccc zzcccVar = new zzccc();
        zzb = zzcccVar;
        zzarm.zzaH(zzccc.class, zzcccVar);
    }

    private zzccc() {
    }

    public static zzcbt zzc() {
        return (zzcbt) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzccc zzcccVar, zzcdy zzcdyVar) {
        zzcccVar.zzi = zzcdyVar.zza();
        zzcccVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzccc zzcccVar, zzcbv zzcbvVar) {
        zzcbvVar.getClass();
        zzcccVar.zzh = zzcbvVar;
        zzcccVar.zzg = 4;
    }

    public static /* synthetic */ void zzh(zzccc zzcccVar, zzcbx zzcbxVar) {
        zzcbxVar.getClass();
        zzcccVar.zzh = zzcbxVar;
        zzcccVar.zzg = 2;
    }

    public static /* synthetic */ void zzi(zzccc zzcccVar, zzcbz zzcbzVar) {
        zzcbzVar.getClass();
        zzcccVar.zzh = zzcbzVar;
        zzcccVar.zzg = 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzcdy.zzb(), zzcbx.class, zzcbz.class, zzcbv.class});
        }
        if (i10 == 3) {
            return new zzccc();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzcbt(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzccc.class) {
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
