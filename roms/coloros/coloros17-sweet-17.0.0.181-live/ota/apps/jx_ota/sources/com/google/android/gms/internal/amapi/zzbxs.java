package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbxs extends zzarm implements zzass {
    private static final zzbxs zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;

    static {
        zzbxs zzbxsVar = new zzbxs();
        zzb = zzbxsVar;
        zzarm.zzaH(zzbxs.class, zzbxsVar);
    }

    private zzbxs() {
    }

    public static zzbxr zzc() {
        return (zzbxr) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbxs zzbxsVar, zzcem zzcemVar) {
        zzbxsVar.zzg = zzcemVar.zza();
        zzbxsVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzf", "zzg", zzcem.zzb()});
        }
        if (i10 == 3) {
            return new zzbxs();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbxr(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbxs.class) {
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
