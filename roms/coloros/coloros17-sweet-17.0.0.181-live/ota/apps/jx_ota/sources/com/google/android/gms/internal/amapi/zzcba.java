package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcba extends zzarm implements zzass {
    private static final zzcba zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;

    static {
        zzcba zzcbaVar = new zzcba();
        zzb = zzcbaVar;
        zzarm.zzaH(zzcba.class, zzcbaVar);
    }

    private zzcba() {
    }

    public static zzcaz zzc() {
        return (zzcaz) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzcba zzcbaVar, zzcbc zzcbcVar) {
        zzcbaVar.zzg = zzcbcVar.zza();
        zzcbaVar.zzf |= 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzf", "zzg", zzcbb.zza});
        }
        if (i10 == 3) {
            return new zzcba();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzcaz(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcba.class) {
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
