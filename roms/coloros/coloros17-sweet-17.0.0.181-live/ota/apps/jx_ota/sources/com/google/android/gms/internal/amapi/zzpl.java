package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzpl extends zzarm implements zzass {
    private static final zzpl zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;
    private int zzh;
    private int zzi;

    static {
        zzpl zzplVar = new zzpl();
        zzb = zzplVar;
        zzarm.zzaH(zzpl.class, zzplVar);
    }

    private zzpl() {
    }

    public static zzpg zza() {
        return (zzpg) zzb.zzas();
    }

    public static /* synthetic */ void zzg(zzpl zzplVar, zzpi zzpiVar) {
        zzpiVar.getClass();
        zzplVar.zzg = zzpiVar;
        zzplVar.zzf = 3;
    }

    public final zzpi zzb() {
        return this.zzf == 3 ? (zzpi) this.zzg : zzpi.zzc();
    }

    public final zzpj zzc() {
        zzpj zzpjVar;
        int i9 = this.zzi;
        if (i9 == 0) {
            zzpjVar = zzpj.ISSUE_LEVEL_UNSPECIFIED;
        } else if (i9 != 1) {
            zzpjVar = i9 != 2 ? null : zzpj.ERROR;
        } else {
            zzpjVar = zzpj.WARNING;
        }
        return zzpjVar == null ? zzpj.UNRECOGNIZED : zzpjVar;
    }

    public final zzpk zzd() {
        zzpk zzpkVar;
        int i9 = this.zzh;
        if (i9 == 0) {
            zzpkVar = zzpk.ISSUE_TYPE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzpkVar = zzpk.PERMISSION_ISSUE;
        } else if (i9 == 2) {
            zzpkVar = zzpk.UNSUPPORTED_ON_CURRENT_VERSION;
        } else if (i9 == 3) {
            zzpkVar = zzpk.CACHED_DATA_USED;
        } else if (i9 != 4) {
            zzpkVar = i9 != 5 ? null : zzpk.SIGNAL_UNDETERMINED;
        } else {
            zzpkVar = zzpk.INTERNAL_ERROR;
        }
        return zzpkVar == null ? zzpk.UNRECOGNIZED : zzpkVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003<\u0000", new Object[]{"zzg", "zzf", "zzh", "zzi", zzpi.class});
        }
        if (i10 == 3) {
            return new zzpl();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpg(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzpl.class) {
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
            return i9 != 3 ? 0 : 1;
        }
        return 2;
    }
}
