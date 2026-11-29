package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzoy extends zzarm implements zzass {
    private static final zzoy zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private zzpm zzh;
    private int zzi;
    private zzpm zzj;
    private int zzk;
    private zzpm zzl;

    static {
        zzoy zzoyVar = new zzoy();
        zzb = zzoyVar;
        zzarm.zzaH(zzoy.class, zzoyVar);
    }

    private zzoy() {
    }

    public static zzou zza() {
        return (zzou) zzb.zzas();
    }

    public static zzoy zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzl(zzoy zzoyVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzoyVar.zzj = zzpmVar;
        zzoyVar.zzf |= 2;
    }

    public static /* synthetic */ void zzn(zzoy zzoyVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzoyVar.zzl = zzpmVar;
        zzoyVar.zzf |= 4;
    }

    public static /* synthetic */ void zzp(zzoy zzoyVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzoyVar.zzh = zzpmVar;
        zzoyVar.zzf |= 1;
    }

    public final zzov zzb() {
        zzov zzovVar;
        switch (this.zzi) {
            case 0:
                zzovVar = zzov.ENCRYPTION_STATUS_UNSPECIFIED;
                break;
            case 1:
                zzovVar = zzov.UNSUPPORTED;
                break;
            case 2:
                zzovVar = zzov.INACTIVE;
                break;
            case 3:
                zzovVar = zzov.ACTIVATING;
                break;
            case 4:
                zzovVar = zzov.ACTIVE;
                break;
            case 5:
                zzovVar = zzov.ACTIVE_DEFAULT_KEY;
                break;
            case 6:
                zzovVar = zzov.ACTIVE_PER_USER;
                break;
            default:
                zzovVar = null;
                break;
        }
        return zzovVar == null ? zzov.UNRECOGNIZED : zzovVar;
    }

    public final zzow zzc() {
        zzow zzowVar;
        int i9 = this.zzk;
        if (i9 == 0) {
            zzowVar = zzow.GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzowVar = zzow.ENFORCED_BY_POLICY;
        } else if (i9 != 2) {
            zzowVar = i9 != 3 ? null : zzow.DISABLED;
        } else {
            zzowVar = zzow.ENABLED;
        }
        return zzowVar == null ? zzow.UNRECOGNIZED : zzowVar;
    }

    public final zzox zzd() {
        zzox zzoxVar;
        int i9 = this.zzg;
        if (i9 == 0) {
            zzoxVar = zzox.COMPLEXITY_UNSPECIFIED;
        } else if (i9 == 1) {
            zzoxVar = zzox.NONE;
        } else if (i9 == 2) {
            zzoxVar = zzox.LOW;
        } else if (i9 != 3) {
            zzoxVar = i9 != 4 ? null : zzox.HIGH;
        } else {
            zzoxVar = zzox.MEDIUM;
        }
        return zzoxVar == null ? zzox.UNRECOGNIZED : zzoxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0006\u0000\u0001\u0001✓\u0006\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f✑ဉ\u0000✒ဉ\u0001✓ဉ\u0002", new Object[]{"zzf", "zzg", "zzi", "zzk", "zzh", "zzj", "zzl"});
        }
        if (i10 == 3) {
            return new zzoy();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzou(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzoy.class) {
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

    public final zzpm zzh() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzi() {
        zzpm zzpmVar = this.zzl;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzj() {
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final boolean zzq() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzr() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzs() {
        return (this.zzf & 1) != 0;
    }
}
