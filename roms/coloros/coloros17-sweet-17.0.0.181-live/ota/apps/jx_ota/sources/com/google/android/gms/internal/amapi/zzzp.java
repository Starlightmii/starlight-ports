package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzzp extends zzarm implements zzass {
    private static final zzzp zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzavb zzg;
    private zzlt zzh;
    private zzart zzi = zzarm.zzaA();

    static {
        zzzp zzzpVar = new zzzp();
        zzb = zzzpVar;
        zzarm.zzaH(zzzp.class, zzzpVar);
    }

    private zzzp() {
    }

    public static zzzo zza() {
        return (zzzo) zzb.zzas();
    }

    public static zzzp zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzzp zzzpVar, zzlw zzlwVar) {
        zzlwVar.getClass();
        zzart zzartVar = zzzpVar.zzi;
        if (!zzartVar.zzc()) {
            zzzpVar.zzi = zzarm.zzaB(zzartVar);
        }
        zzzpVar.zzi.add(zzlwVar);
    }

    public static /* synthetic */ void zzg(zzzp zzzpVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzzpVar.zzg = zzavbVar;
        zzzpVar.zzf |= 1;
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
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzf", "zzg", "zzh", "zzi", zzlw.class});
        }
        if (i10 == 3) {
            return new zzzp();
        }
        zzzs zzzsVar = null;
        if (i10 == 4) {
            return new zzzo(zzzsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzzp.class) {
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
