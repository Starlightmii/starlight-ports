package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcay extends zzarm implements zzass {
    private static final zzcay zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzcay zzcayVar = new zzcay();
        zzb = zzcayVar;
        zzarm.zzaH(zzcay.class, zzcayVar);
    }

    private zzcay() {
    }

    public static zzcax zzc() {
        return (zzcax) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzcay zzcayVar, zzcbe zzcbeVar) {
        zzcayVar.zzg = zzcbeVar.zza();
        zzcayVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzcay zzcayVar, int i9) {
        zzcayVar.zzf |= 2;
        zzcayVar.zzh = i9;
    }

    public static /* synthetic */ void zzh(zzcay zzcayVar, int i9) {
        zzcayVar.zzf |= 4;
        zzcayVar.zzi = i9;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzf", "zzg", zzcbd.zza, "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new zzcay();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzcax(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcay.class) {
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
