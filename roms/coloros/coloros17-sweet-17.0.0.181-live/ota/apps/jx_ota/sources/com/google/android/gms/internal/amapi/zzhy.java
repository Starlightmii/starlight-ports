package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzhy extends zzarm implements zzass {
    private static final zzhy zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzhy zzhyVar = new zzhy();
        zzb = zzhyVar;
        zzarm.zzaH(zzhy.class, zzhyVar);
    }

    private zzhy() {
    }

    public static zzhw zza() {
        return (zzhw) zzb.zzas();
    }

    public static zzhy zzd() {
        return zzb;
    }

    public final zzhx zzb() {
        zzhx zzhxVar;
        int i9 = this.zzf;
        if (i9 == 0) {
            zzhxVar = zzhx.UNSPECIFIED;
        } else if (i9 == 1) {
            zzhxVar = zzhx.SUCCESS;
        } else if (i9 == 2) {
            zzhxVar = zzhx.APP_NOT_FOUND;
        } else if (i9 != 3) {
            zzhxVar = i9 != 4 ? null : zzhx.API_LEVEL;
        } else {
            zzhxVar = zzhx.APP_PROTECTED;
        }
        return zzhxVar == null ? zzhx.UNRECOGNIZED : zzhxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzhy();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzhw(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzhy.class) {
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
