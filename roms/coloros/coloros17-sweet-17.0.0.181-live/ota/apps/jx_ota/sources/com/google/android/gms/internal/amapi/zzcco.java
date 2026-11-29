package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzcco extends zzarm implements zzass {
    private static final zzcco zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private int zzi;
    private int zzg = 0;
    private zzart zzj = zzarm.zzaA();

    static {
        zzcco zzccoVar = new zzcco();
        zzb = zzccoVar;
        zzarm.zzaH(zzcco.class, zzccoVar);
    }

    private zzcco() {
    }

    public static zzcce zzd() {
        return (zzcce) zzb.zzas();
    }

    public static /* synthetic */ void zzg(zzcco zzccoVar, Iterable iterable) {
        zzart zzartVar = zzccoVar.zzj;
        if (!zzartVar.zzc()) {
            zzccoVar.zzj = zzarm.zzaB(zzartVar);
        }
        zzaps.zzao(iterable, zzccoVar.zzj);
    }

    public static /* synthetic */ void zzh(zzcco zzccoVar, zzcdy zzcdyVar) {
        zzccoVar.zzi = zzcdyVar.zza();
        zzccoVar.zzf |= 1;
    }

    public static /* synthetic */ void zzi(zzcco zzccoVar, zzcci zzcciVar) {
        zzcciVar.getClass();
        zzccoVar.zzh = zzcciVar;
        zzccoVar.zzg = 5;
    }

    public static /* synthetic */ void zzj(zzcco zzccoVar, zzcck zzcckVar) {
        zzcckVar.getClass();
        zzccoVar.zzh = zzcckVar;
        zzccoVar.zzg = 3;
    }

    public static /* synthetic */ void zzk(zzcco zzccoVar, zzccm zzccmVar) {
        zzccmVar.getClass();
        zzccoVar.zzh = zzccmVar;
        zzccoVar.zzg = 4;
    }

    public final List zzc() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzcdy.zzb(), "zzj", zzlk.class, zzcck.class, zzccm.class, zzcci.class});
        }
        if (i10 == 3) {
            return new zzcco();
        }
        zzccn zzccnVar = null;
        if (i10 == 4) {
            return new zzcce(zzccnVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcco.class) {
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
