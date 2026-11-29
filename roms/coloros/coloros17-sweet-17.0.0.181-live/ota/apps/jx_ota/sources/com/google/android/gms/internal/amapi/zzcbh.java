package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzcbh extends zzarm implements zzass {
    private static final zzcbh zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private Object zzj;
    private int zzk;
    private int zzg = 0;
    private int zzi = 0;
    private zzart zzl = zzarm.zzaA();

    static {
        zzcbh zzcbhVar = new zzcbh();
        zzb = zzcbhVar;
        zzarm.zzaH(zzcbh.class, zzcbhVar);
    }

    private zzcbh() {
    }

    public static zzcau zzd() {
        return (zzcau) zzb.zzas();
    }

    public static /* synthetic */ void zzg(zzcbh zzcbhVar, Iterable iterable) {
        zzart zzartVar = zzcbhVar.zzl;
        if (!zzartVar.zzc()) {
            zzcbhVar.zzl = zzarm.zzaB(zzartVar);
        }
        zzaps.zzao(iterable, zzcbhVar.zzl);
    }

    public static /* synthetic */ void zzh(zzcbh zzcbhVar, zzcdy zzcdyVar) {
        zzcbhVar.zzk = zzcdyVar.zza();
        zzcbhVar.zzf |= 1;
    }

    public static /* synthetic */ void zzi(zzcbh zzcbhVar, zzcay zzcayVar) {
        zzcayVar.getClass();
        zzcbhVar.zzh = zzcayVar;
        zzcbhVar.zzg = 4;
    }

    public static /* synthetic */ void zzj(zzcbh zzcbhVar, zzcba zzcbaVar) {
        zzcbaVar.getClass();
        zzcbhVar.zzh = zzcbaVar;
        zzcbhVar.zzg = 2;
    }

    public static /* synthetic */ void zzk(zzcbh zzcbhVar, zzcbg zzcbgVar) {
        zzcbgVar.getClass();
        zzcbhVar.zzh = zzcbgVar;
        zzcbhVar.zzg = 3;
    }

    public final List zzc() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0006\u0002\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0001\u0006\u001b", new Object[]{"zzh", "zzg", "zzj", "zzi", "zzf", "zzk", zzcdy.zzb(), zzcba.class, zzcbg.class, zzcay.class, zzcaw.class, "zzl", zzlk.class});
        }
        if (i10 == 3) {
            return new zzcbh();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzcau(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcbh.class) {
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
