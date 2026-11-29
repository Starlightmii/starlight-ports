package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbyn extends zzarm implements zzass {
    private static final zzbyn zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private int zzi;

    static {
        zzbyn zzbynVar = new zzbyn();
        zzb = zzbynVar;
        zzarm.zzaH(zzbyn.class, zzbynVar);
    }

    private zzbyn() {
    }

    public static zzbye zzc() {
        return (zzbye) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbyn zzbynVar, zzcdy zzcdyVar) {
        zzbynVar.zzi = zzcdyVar.zza();
        zzbynVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzbyn zzbynVar, zzbyg zzbygVar) {
        zzbygVar.getClass();
        zzbynVar.zzh = zzbygVar;
        zzbynVar.zzg = 4;
    }

    public static /* synthetic */ void zzh(zzbyn zzbynVar, zzbyk zzbykVar) {
        zzbykVar.getClass();
        zzbynVar.zzh = zzbykVar;
        zzbynVar.zzg = 2;
    }

    public static /* synthetic */ void zzi(zzbyn zzbynVar, zzbym zzbymVar) {
        zzbymVar.getClass();
        zzbynVar.zzh = zzbymVar;
        zzbynVar.zzg = 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzcdy.zzb(), zzbyk.class, zzbym.class, zzbyg.class});
        }
        if (i10 == 3) {
            return new zzbyn();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbye(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbyn.class) {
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
