package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbzk extends zzarm implements zzass {
    private static final zzbzk zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private int zzj;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzbzk zzbzkVar = new zzbzk();
        zzb = zzbzkVar;
        zzarm.zzaH(zzbzk.class, zzbzkVar);
    }

    private zzbzk() {
    }

    public static zzbyx zzc() {
        return (zzbyx) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbzk zzbzkVar, zzcdy zzcdyVar) {
        zzbzkVar.zzj = zzcdyVar.zza();
        zzbzkVar.zzf |= 2;
    }

    public static /* synthetic */ void zzg(zzbzk zzbzkVar, String str) {
        str.getClass();
        zzbzkVar.zzf |= 1;
        zzbzkVar.zzi = str;
    }

    public static /* synthetic */ void zzh(zzbzk zzbzkVar, zzbzb zzbzbVar) {
        zzbzbVar.getClass();
        zzbzkVar.zzh = zzbzbVar;
        zzbzkVar.zzg = 3;
    }

    public static /* synthetic */ void zzi(zzbzk zzbzkVar, zzbzf zzbzfVar) {
        zzbzfVar.getClass();
        zzbzkVar.zzh = zzbzfVar;
        zzbzkVar.zzg = 1;
    }

    public static /* synthetic */ void zzj(zzbzk zzbzkVar, zzbzh zzbzhVar) {
        zzbzhVar.getClass();
        zzbzkVar.zzh = zzbzhVar;
        zzbzkVar.zzg = 2;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004ဈ\u0000\u0005᠌\u0001", new Object[]{"zzh", "zzg", "zzf", zzbzf.class, zzbzh.class, zzbzb.class, "zzi", "zzj", zzcdy.zzb()});
        }
        if (i10 == 3) {
            return new zzbzk();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbyx(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbzk.class) {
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
