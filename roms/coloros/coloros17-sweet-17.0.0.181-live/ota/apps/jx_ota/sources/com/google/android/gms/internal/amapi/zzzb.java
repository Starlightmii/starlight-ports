package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzzb extends zzarm implements zzass {
    private static final zzzb zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;

    static {
        zzzb zzzbVar = new zzzb();
        zzb = zzzbVar;
        zzarm.zzaH(zzzb.class, zzzbVar);
    }

    private zzzb() {
    }

    public static zzyy zza() {
        return (zzyy) zzb.zzas();
    }

    public static zzzb zze() {
        return zzb;
    }

    public final zzyz zzb() {
        zzyz zzyzVar;
        int i9 = this.zzf;
        if (i9 == 0) {
            zzyzVar = zzyz.STATE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzyzVar = i9 != 3 ? null : zzyz.PREPARED;
        } else {
            zzyzVar = zzyz.NOT_PREPARED;
        }
        return zzyzVar == null ? zzyz.UNRECOGNIZED : zzyzVar;
    }

    public final zzza zzc() {
        zzza zzzaVar;
        int i9 = this.zzg;
        if (i9 == 0) {
            zzzaVar = zzza.VERSION_UNSPECIFIED;
        } else if (i9 != 1) {
            zzzaVar = i9 != 2 ? null : zzza.UP_TO_DATE;
        } else {
            zzzaVar = zzza.NOT_UP_TO_DATE;
        }
        return zzzaVar == null ? zzza.UNRECOGNIZED : zzzaVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\f", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzzb();
        }
        zzzs zzzsVar = null;
        if (i10 == 4) {
            return new zzyy(zzzsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzzb.class) {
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
