package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbwx extends zzarm implements zzass {
    private static final zzbwx zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private int zzj;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzbwx zzbwxVar = new zzbwx();
        zzb = zzbwxVar;
        zzarm.zzaH(zzbwx.class, zzbwxVar);
    }

    private zzbwx() {
    }

    public static zzbwm zzc() {
        return (zzbwm) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbwx zzbwxVar, zzcdy zzcdyVar) {
        zzbwxVar.zzj = zzcdyVar.zza();
        zzbwxVar.zzf |= 2;
    }

    public static /* synthetic */ void zzg(zzbwx zzbwxVar, zzbwq zzbwqVar) {
        zzbwqVar.getClass();
        zzbwxVar.zzh = zzbwqVar;
        zzbwxVar.zzg = 3;
    }

    public static /* synthetic */ void zzh(zzbwx zzbwxVar, zzbwu zzbwuVar) {
        zzbwuVar.getClass();
        zzbwxVar.zzh = zzbwuVar;
        zzbwxVar.zzg = 1;
    }

    public static /* synthetic */ void zzi(zzbwx zzbwxVar, zzbww zzbwwVar) {
        zzbwwVar.getClass();
        zzbwxVar.zzh = zzbwwVar;
        zzbwxVar.zzg = 2;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004ဈ\u0000\u0005᠌\u0001", new Object[]{"zzh", "zzg", "zzf", zzbwu.class, zzbww.class, zzbwq.class, "zzi", "zzj", zzcdy.zzb()});
        }
        if (i10 == 3) {
            return new zzbwx();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbwm(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbwx.class) {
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
