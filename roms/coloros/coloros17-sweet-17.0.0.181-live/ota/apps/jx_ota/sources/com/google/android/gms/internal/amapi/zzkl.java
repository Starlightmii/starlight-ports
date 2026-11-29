package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzkl extends zzarm implements zzass {
    private static final zzkl zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzit zzg;

    static {
        zzkl zzklVar = new zzkl();
        zzb = zzklVar;
        zzarm.zzaH(zzkl.class, zzklVar);
    }

    private zzkl() {
    }

    public static zzkk zzb() {
        return (zzkk) zzb.zzas();
    }

    public static zzkl zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzkl zzklVar, zzit zzitVar) {
        zzitVar.getClass();
        zzklVar.zzg = zzitVar;
        zzklVar.zzf |= 1;
    }

    public final zzit zza() {
        zzit zzitVar = this.zzg;
        return zzitVar == null ? zzit.zzc() : zzitVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzkl();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzkk(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzkl.class) {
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
