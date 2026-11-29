package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbzs extends zzarm implements zzass {
    private static final zzbzs zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private Object zzj;
    private int zzk;
    private int zzl;
    private int zzg = 0;
    private int zzi = 0;

    static {
        zzbzs zzbzsVar = new zzbzs();
        zzb = zzbzsVar;
        zzarm.zzaH(zzbzs.class, zzbzsVar);
    }

    private zzbzs() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0006\u0002\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006;\u0001", new Object[]{"zzh", "zzg", "zzj", "zzi", "zzf", "zzk", zzceq.zza(), "zzl", zzcdy.zzb(), zzbzp.class, zzbzr.class, zzbzn.class});
        }
        if (i10 == 3) {
            return new zzbzs();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbzl(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbzs.class) {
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
