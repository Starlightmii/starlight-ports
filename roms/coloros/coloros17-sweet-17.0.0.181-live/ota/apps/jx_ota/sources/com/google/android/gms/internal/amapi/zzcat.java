package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcat extends zzarm implements zzass {
    private static final zzcat zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private int zzi;

    static {
        zzcat zzcatVar = new zzcat();
        zzb = zzcatVar;
        zzarm.zzaH(zzcat.class, zzcatVar);
    }

    private zzcat() {
    }

    public static zzcaj zzc() {
        return (zzcaj) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzcat zzcatVar, zzcdy zzcdyVar) {
        zzcatVar.zzi = zzcdyVar.zza();
        zzcatVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzcat zzcatVar, zzcam zzcamVar) {
        zzcamVar.getClass();
        zzcatVar.zzh = zzcamVar;
        zzcatVar.zzg = 4;
    }

    public static /* synthetic */ void zzh(zzcat zzcatVar, zzcaq zzcaqVar) {
        zzcaqVar.getClass();
        zzcatVar.zzh = zzcaqVar;
        zzcatVar.zzg = 2;
    }

    public static /* synthetic */ void zzi(zzcat zzcatVar, zzcas zzcasVar) {
        zzcasVar.getClass();
        zzcatVar.zzh = zzcasVar;
        zzcatVar.zzg = 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzcdy.zzb(), zzcaq.class, zzcas.class, zzcam.class});
        }
        if (i10 == 3) {
            return new zzcat();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzcaj(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcat.class) {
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
