package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzuj extends zzarm implements zzass {
    private static final zzuj zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzlt zzh;
    private zzavb zzj;
    private zzlt zzk;
    private String zzg = "";
    private zzart zzi = zzarm.zzaA();

    static {
        zzuj zzujVar = new zzuj();
        zzb = zzujVar;
        zzarm.zzaH(zzuj.class, zzujVar);
    }

    private zzuj() {
    }

    public static zzui zza() {
        return (zzui) zzb.zzas();
    }

    public static zzuj zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzuj zzujVar, Iterable iterable) {
        zzart zzartVar = zzujVar.zzi;
        if (!zzartVar.zzc()) {
            zzujVar.zzi = zzarm.zzaB(zzartVar);
        }
        zzaps.zzao(iterable, zzujVar.zzi);
    }

    public static /* synthetic */ void zzg(zzuj zzujVar, zzlt zzltVar) {
        zzltVar.getClass();
        zzujVar.zzk = zzltVar;
        zzujVar.zzf |= 4;
    }

    public static /* synthetic */ void zzh(zzuj zzujVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzujVar.zzj = zzavbVar;
        zzujVar.zzf |= 2;
    }

    public static /* synthetic */ void zzi(zzuj zzujVar, String str) {
        str.getClass();
        zzujVar.zzg = str;
    }

    public static /* synthetic */ void zzj(zzuj zzujVar, zzlt zzltVar) {
        zzltVar.getClass();
        zzujVar.zzh = zzltVar;
        zzujVar.zzf |= 1;
    }

    public final List zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u001b\u0004ဉ\u0001\u0005ဉ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi", zzvf.class, "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new zzuj();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zzui(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzuj.class) {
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
