package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbzh extends zzarm implements zzass {
    private static final zzbzh zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;

    static {
        zzbzh zzbzhVar = new zzbzh();
        zzb = zzbzhVar;
        zzarm.zzaH(zzbzh.class, zzbzhVar);
    }

    private zzbzh() {
    }

    public static zzbzg zzc() {
        return (zzbzg) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbzh zzbzhVar, zzbzj zzbzjVar) {
        zzbzhVar.zzg = zzbzjVar.zza();
        zzbzhVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzf", "zzg", zzbzi.zza});
        }
        if (i10 == 3) {
            return new zzbzh();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbzg(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbzh.class) {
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
