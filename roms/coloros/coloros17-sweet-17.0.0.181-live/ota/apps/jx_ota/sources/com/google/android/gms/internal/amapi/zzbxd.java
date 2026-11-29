package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbxd extends zzarm implements zzass {
    private static final zzbxd zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        zzbxd zzbxdVar = new zzbxd();
        zzb = zzbxdVar;
        zzarm.zzaH(zzbxd.class, zzbxdVar);
    }

    private zzbxd() {
    }

    public static zzbxc zzc() {
        return (zzbxc) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbxd zzbxdVar, zzcdy zzcdyVar) {
        zzbxdVar.zzj = zzcdyVar.zza();
        zzbxdVar.zzf |= 8;
    }

    public static /* synthetic */ void zzg(zzbxd zzbxdVar, zzcec zzcecVar) {
        zzbxdVar.zzg = zzcecVar.zza();
        zzbxdVar.zzf |= 1;
    }

    public static /* synthetic */ void zzh(zzbxd zzbxdVar, zzcea zzceaVar) {
        zzbxdVar.zzh = zzceaVar.zza();
        zzbxdVar.zzf |= 2;
    }

    public static /* synthetic */ void zzi(zzbxd zzbxdVar, zzceg zzcegVar) {
        zzbxdVar.zzi = zzcegVar.zza();
        zzbxdVar.zzf |= 4;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"zzf", "zzg", zzcec.zzb(), "zzh", zzcea.zzb(), "zzi", zzceg.zzb(), "zzj", zzcdy.zzb()});
        }
        if (i10 == 3) {
            return new zzbxd();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbxc(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbxd.class) {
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
