package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcm extends zzarm implements zzass {
    private static final zzcm zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzcm zzcmVar = new zzcm();
        zzb = zzcmVar;
        zzarm.zzaH(zzcm.class, zzcmVar);
    }

    private zzcm() {
    }

    public static zzcl zzb() {
        return (zzcl) zzb.zzas();
    }

    public static zzcm zzd() {
        return zzb;
    }

    public final zzck zza() {
        zzck zzckVar;
        int i9 = this.zzf;
        if (i9 == 0) {
            zzckVar = zzck.ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED;
        } else if (i9 == 1) {
            zzckVar = zzck.ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN;
        } else if (i9 == 2) {
            zzckVar = zzck.ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED;
        } else if (i9 != 3) {
            zzckVar = i9 != 4 ? null : zzck.ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE;
        } else {
            zzckVar = zzck.ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE;
        }
        return zzckVar == null ? zzck.UNRECOGNIZED : zzckVar;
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
            return new zzcm();
        }
        zzcw zzcwVar = null;
        if (i10 == 4) {
            return new zzcl(zzcwVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcm.class) {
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
