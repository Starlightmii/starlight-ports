package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbyd extends zzarm implements zzass {
    private static final zzbyd zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private Object zzj;
    private Object zzl;
    private int zzm;
    private int zzn;
    private int zzg = 0;
    private int zzi = 0;
    private int zzk = 0;

    static {
        zzbyd zzbydVar = new zzbyd();
        zzb = zzbydVar;
        zzarm.zzaH(zzbyd.class, zzbydVar);
    }

    private zzbyd() {
    }

    public static zzbxq zzc() {
        return (zzbxq) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbyd zzbydVar, zzcdy zzcdyVar) {
        zzbydVar.zzn = zzcdyVar.zza();
        zzbydVar.zzf |= 2;
    }

    public static /* synthetic */ void zzg(zzbyd zzbydVar, zzbxp zzbxpVar) {
        zzbxpVar.getClass();
        zzbydVar.zzl = zzbxpVar;
        zzbydVar.zzk = 8;
    }

    public static /* synthetic */ void zzh(zzbyd zzbydVar, zzcek zzcekVar) {
        zzbydVar.zzm = zzcekVar.zza();
        zzbydVar.zzf |= 1;
    }

    public static /* synthetic */ void zzi(zzbyd zzbydVar, zzbxs zzbxsVar) {
        zzbxsVar.getClass();
        zzbydVar.zzh = zzbxsVar;
        zzbydVar.zzg = 5;
    }

    public static /* synthetic */ void zzj(zzbyd zzbydVar, String str) {
        str.getClass();
        zzbydVar.zzi = 7;
        zzbydVar.zzj = str;
    }

    public static /* synthetic */ void zzk(zzbyd zzbydVar, String str) {
        zzbydVar.zzi = 6;
        zzbydVar.zzj = str;
    }

    public static /* synthetic */ void zzl(zzbyd zzbydVar, zzbxu zzbxuVar) {
        zzbxuVar.getClass();
        zzbydVar.zzh = zzbxuVar;
        zzbydVar.zzg = 3;
    }

    public static /* synthetic */ void zzm(zzbyd zzbydVar, zzbxw zzbxwVar) {
        zzbxwVar.getClass();
        zzbydVar.zzh = zzbxwVar;
        zzbydVar.zzg = 4;
    }

    public static /* synthetic */ void zzn(zzbyd zzbydVar, zzbyc zzbycVar) {
        zzbycVar.getClass();
        zzbydVar.zzl = zzbycVar;
        zzbydVar.zzk = 9;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\t\u0003\u0001\u0001\t\t\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006;\u0001\u0007;\u0001\b<\u0002\t<\u0002", new Object[]{"zzh", "zzg", "zzj", "zzi", "zzl", "zzk", "zzf", "zzm", zzcek.zzb(), "zzn", zzcdy.zzb(), zzbxu.class, zzbxw.class, zzbxs.class, zzbxp.class, zzbyc.class});
        }
        if (i10 == 3) {
            return new zzbyd();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbxq(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbyd.class) {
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
