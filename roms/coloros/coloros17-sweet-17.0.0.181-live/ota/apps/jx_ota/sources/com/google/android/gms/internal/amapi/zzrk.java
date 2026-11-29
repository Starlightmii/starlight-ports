package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzrk extends zzarm implements zzass {
    private static final zzrk zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;
    private int zzh;
    private int zzi;

    static {
        zzrk zzrkVar = new zzrk();
        zzb = zzrkVar;
        zzarm.zzaH(zzrk.class, zzrkVar);
    }

    private zzrk() {
    }

    public static zzrf zza() {
        return (zzrf) zzb.zzas();
    }

    public static /* synthetic */ void zzg(zzrk zzrkVar, zzrh zzrhVar) {
        zzrhVar.getClass();
        zzrkVar.zzg = zzrhVar;
        zzrkVar.zzf = 3;
    }

    public final zzrh zzb() {
        return this.zzf == 3 ? (zzrh) this.zzg : zzrh.zzc();
    }

    public final zzri zzc() {
        zzri zzriVar;
        int i9 = this.zzi;
        if (i9 == 0) {
            zzriVar = zzri.ISSUE_LEVEL_UNSPECIFIED;
        } else if (i9 != 1) {
            zzriVar = i9 != 2 ? null : zzri.ERROR;
        } else {
            zzriVar = zzri.WARNING;
        }
        return zzriVar == null ? zzri.UNRECOGNIZED : zzriVar;
    }

    public final zzrj zzd() {
        zzrj zzrjVar;
        int i9 = this.zzh;
        if (i9 == 0) {
            zzrjVar = zzrj.ISSUE_TYPE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzrjVar = zzrj.PERMISSION_ISSUE;
        } else if (i9 == 2) {
            zzrjVar = zzrj.UNSUPPORTED_ON_CURRENT_VERSION;
        } else if (i9 == 3) {
            zzrjVar = zzrj.CACHED_DATA_USED;
        } else if (i9 != 4) {
            zzrjVar = i9 != 5 ? null : zzrj.SIGNAL_UNDETERMINED;
        } else {
            zzrjVar = zzrj.INTERNAL_ERROR;
        }
        return zzrjVar == null ? zzrj.UNRECOGNIZED : zzrjVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003<\u0000", new Object[]{"zzg", "zzf", "zzh", "zzi", zzrh.class});
        }
        if (i10 == 3) {
            return new zzrk();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzrf(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzrk.class) {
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

    public final boolean zzj() {
        return this.zzf == 3;
    }

    public final int zzk() {
        int i9 = this.zzf;
        if (i9 != 0) {
            return i9 != 3 ? 0 : 4;
        }
        return 1;
    }
}
