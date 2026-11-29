package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzzn extends zzarm implements zzass {
    private static final zzzn zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzavb zzg;
    private zzart zzh = zzarm.zzaA();

    static {
        zzzn zzznVar = new zzzn();
        zzb = zzznVar;
        zzarm.zzaH(zzzn.class, zzznVar);
    }

    private zzzn() {
    }

    public static zzzm zza() {
        return (zzzm) zzb.zzas();
    }

    public static zzzn zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzzn zzznVar, zzlw zzlwVar) {
        zzlwVar.getClass();
        zzart zzartVar = zzznVar.zzh;
        if (!zzartVar.zzc()) {
            zzznVar.zzh = zzarm.zzaB(zzartVar);
        }
        zzznVar.zzh.add(zzlwVar);
    }

    public static /* synthetic */ void zzg(zzzn zzznVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzznVar.zzg = zzavbVar;
        zzznVar.zzf |= 1;
    }

    public final List zzd() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzf", "zzg", "zzh", zzlw.class});
        }
        if (i10 == 3) {
            return new zzzn();
        }
        zzzs zzzsVar = null;
        if (i10 == 4) {
            return new zzzm(zzzsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzzn.class) {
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
