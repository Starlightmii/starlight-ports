package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbwu extends zzarm implements zzass {
    private static final zzbwu zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;

    static {
        zzbwu zzbwuVar = new zzbwu();
        zzb = zzbwuVar;
        zzarm.zzaH(zzbwu.class, zzbwuVar);
    }

    private zzbwu() {
    }

    public static zzbwr zzc() {
        return (zzbwr) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbwu zzbwuVar, zzbwt zzbwtVar) {
        zzbwuVar.zzg = zzbwtVar.zza();
        zzbwuVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzf", "zzg", zzbws.zza});
        }
        if (i10 == 3) {
            return new zzbwu();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbwr(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbwu.class) {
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
