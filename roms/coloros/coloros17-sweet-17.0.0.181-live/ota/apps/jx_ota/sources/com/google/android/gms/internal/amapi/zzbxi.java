package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbxi extends zzarm implements zzass {
    private static final zzbxi zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzbxi zzbxiVar = new zzbxi();
        zzb = zzbxiVar;
        zzarm.zzaH(zzbxi.class, zzbxiVar);
    }

    private zzbxi() {
    }

    public static zzbxh zzc() {
        return (zzbxh) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbxi zzbxiVar, zzbxg zzbxgVar) {
        zzbxiVar.zzg = zzbxgVar.zza();
        zzbxiVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzbxi zzbxiVar, int i9) {
        zzbxiVar.zzf |= 2;
        zzbxiVar.zzh = i9;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzf", "zzg", zzbxf.zza, "zzh"});
        }
        if (i10 == 3) {
            return new zzbxi();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbxh(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbxi.class) {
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
