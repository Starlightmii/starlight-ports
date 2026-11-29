package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzdu extends zzarm implements zzass {
    private static final zzdu zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzdu zzduVar = new zzdu();
        zzb = zzduVar;
        zzarm.zzaH(zzdu.class, zzduVar);
    }

    private zzdu() {
    }

    public static zzdt zzb() {
        return (zzdt) zzb.zzas();
    }

    public static zzdu zzd() {
        return zzb;
    }

    public final zzds zza() {
        zzds zzdsVar;
        int i9 = this.zzf;
        if (i9 == 0) {
            zzdsVar = zzds.ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED;
        } else if (i9 == 1) {
            zzdsVar = zzds.ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN;
        } else if (i9 == 2) {
            zzdsVar = zzds.ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED;
        } else if (i9 != 3) {
            zzdsVar = i9 != 4 ? null : zzds.ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE;
        } else {
            zzdsVar = zzds.ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE;
        }
        return zzdsVar == null ? zzds.UNRECOGNIZED : zzdsVar;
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
            return new zzdu();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzdt(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzdu.class) {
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
