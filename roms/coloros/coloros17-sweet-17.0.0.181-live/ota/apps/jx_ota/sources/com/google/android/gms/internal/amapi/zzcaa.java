package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcaa extends zzarm implements zzass {
    private static final zzcaa zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private int zzi;
    private int zzj;

    static {
        zzcaa zzcaaVar = new zzcaa();
        zzb = zzcaaVar;
        zzarm.zzaH(zzcaa.class, zzcaaVar);
    }

    private zzcaa() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzceu.zza(), "zzj", zzcdy.zzb(), zzbzx.class, zzbzz.class, zzbzv.class});
        }
        if (i10 == 3) {
            return new zzcaa();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbzt(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcaa.class) {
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
