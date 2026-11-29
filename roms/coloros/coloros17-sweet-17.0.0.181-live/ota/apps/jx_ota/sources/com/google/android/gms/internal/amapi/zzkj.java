package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzkj extends zzarm implements zzass {
    private static final zzkj zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzkj zzkjVar = new zzkj();
        zzb = zzkjVar;
        zzarm.zzaH(zzkj.class, zzkjVar);
    }

    private zzkj() {
    }

    public static zzki zza() {
        return (zzki) zzb.zzas();
    }

    public static zzkj zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzkj zzkjVar, Iterable iterable) {
        zzart zzartVar = zzkjVar.zzf;
        if (!zzartVar.zzc()) {
            zzkjVar.zzf = zzarm.zzaB(zzartVar);
        }
        zzaps.zzao(iterable, zzkjVar.zzf);
    }

    public final List zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzkj();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzki(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzkj.class) {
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
