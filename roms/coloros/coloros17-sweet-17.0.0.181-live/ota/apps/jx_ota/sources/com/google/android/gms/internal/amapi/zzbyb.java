package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbyb extends zzarm implements zzass {
    private static final zzbyb zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private String zzh = "";
    private int zzi;

    static {
        zzbyb zzbybVar = new zzbyb();
        zzb = zzbybVar;
        zzarm.zzaH(zzbyb.class, zzbybVar);
    }

    private zzbyb() {
    }

    public static zzbxy zzc() {
        return (zzbxy) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbyb zzbybVar, int i9) {
        zzbybVar.zzf |= 1;
        zzbybVar.zzg = i9;
    }

    public static /* synthetic */ void zzg(zzbyb zzbybVar, zzbya zzbyaVar) {
        zzbybVar.zzi = zzbyaVar.zza();
        zzbybVar.zzf |= 4;
    }

    public static /* synthetic */ void zzh(zzbyb zzbybVar, String str) {
        str.getClass();
        zzbybVar.zzf |= 2;
        zzbybVar.zzh = str;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003᠌\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi", zzbxz.zza});
        }
        if (i10 == 3) {
            return new zzbyb();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbxy(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbyb.class) {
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
