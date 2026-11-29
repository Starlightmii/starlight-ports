package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzqx extends zzarm implements zzass {
    private static final zzqx zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private zzrl zzh;
    private int zzi;
    private zzrl zzj;
    private int zzk;
    private zzrl zzl;

    static {
        zzqx zzqxVar = new zzqx();
        zzb = zzqxVar;
        zzarm.zzaH(zzqx.class, zzqxVar);
    }

    private zzqx() {
    }

    public static zzqt zza() {
        return (zzqt) zzb.zzas();
    }

    public static zzqx zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzl(zzqx zzqxVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqxVar.zzj = zzrlVar;
        zzqxVar.zzf |= 2;
    }

    public static /* synthetic */ void zzn(zzqx zzqxVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqxVar.zzl = zzrlVar;
        zzqxVar.zzf |= 4;
    }

    public static /* synthetic */ void zzp(zzqx zzqxVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqxVar.zzh = zzrlVar;
        zzqxVar.zzf |= 1;
    }

    public final zzqu zzb() {
        zzqu zzquVar;
        switch (this.zzi) {
            case 0:
                zzquVar = zzqu.ENCRYPTION_STATUS_UNSPECIFIED;
                break;
            case 1:
                zzquVar = zzqu.UNSUPPORTED;
                break;
            case 2:
                zzquVar = zzqu.INACTIVE;
                break;
            case 3:
                zzquVar = zzqu.ACTIVATING;
                break;
            case 4:
                zzquVar = zzqu.ACTIVE;
                break;
            case 5:
                zzquVar = zzqu.ACTIVE_DEFAULT_KEY;
                break;
            case 6:
                zzquVar = zzqu.ACTIVE_PER_USER;
                break;
            default:
                zzquVar = null;
                break;
        }
        return zzquVar == null ? zzqu.UNRECOGNIZED : zzquVar;
    }

    public final zzqv zzc() {
        zzqv zzqvVar;
        int i9 = this.zzk;
        if (i9 == 0) {
            zzqvVar = zzqv.GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzqvVar = zzqv.ENFORCED_BY_POLICY;
        } else if (i9 != 2) {
            zzqvVar = i9 != 3 ? null : zzqv.DISABLED;
        } else {
            zzqvVar = zzqv.ENABLED;
        }
        return zzqvVar == null ? zzqv.UNRECOGNIZED : zzqvVar;
    }

    public final zzqw zzd() {
        zzqw zzqwVar;
        int i9 = this.zzg;
        if (i9 == 0) {
            zzqwVar = zzqw.COMPLEXITY_UNSPECIFIED;
        } else if (i9 == 1) {
            zzqwVar = zzqw.NONE;
        } else if (i9 == 2) {
            zzqwVar = zzqw.LOW;
        } else if (i9 != 3) {
            zzqwVar = i9 != 4 ? null : zzqw.HIGH;
        } else {
            zzqwVar = zzqw.MEDIUM;
        }
        return zzqwVar == null ? zzqw.UNRECOGNIZED : zzqwVar;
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
            return new zzqx();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzqt(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqx.class) {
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

    public final zzrl zzh() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzi() {
        zzrl zzrlVar = this.zzl;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzj() {
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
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
