package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbyw extends zzarm implements zzass {
    private static final zzbyw zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private int zzi;
    private int zzj;

    static {
        zzbyw zzbywVar = new zzbyw();
        zzb = zzbywVar;
        zzarm.zzaH(zzbyw.class, zzbywVar);
    }

    private zzbyw() {
    }

    public static zzbyo zzc() {
        return (zzbyo) zzb.zzas();
    }

    public static /* synthetic */ void zzg(zzbyw zzbywVar, zzbyt zzbytVar) {
        zzbytVar.getClass();
        zzbywVar.zzh = zzbytVar;
        zzbywVar.zzg = 3;
    }

    public static /* synthetic */ void zzh(zzbyw zzbywVar, zzbyv zzbyvVar) {
        zzbywVar.zzi = zzbyvVar.zza();
        zzbywVar.zzf |= 1;
    }

    public static /* synthetic */ void zzi(zzbyw zzbywVar, int i9) {
        zzbywVar.zzf |= 2;
        zzbywVar.zzj = i9;
    }

    public final zzbyv zzd() {
        zzbyv zzbyvVarZzb = zzbyv.zzb(this.zzi);
        return zzbyvVarZzb == null ? zzbyv.STATUS_UNSPECIFIED : zzbyvVarZzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzbyu.zza, "zzj", zzbyt.class});
        }
        if (i10 == 3) {
            return new zzbyw();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbyo(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbyw.class) {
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
