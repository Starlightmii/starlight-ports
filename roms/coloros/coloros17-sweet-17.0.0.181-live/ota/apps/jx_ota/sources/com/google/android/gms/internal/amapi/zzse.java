package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzse extends zzarm implements zzass {
    private static final zzse zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private zzrl zzh;
    private zzatq zzi;
    private zzrl zzj;

    static {
        zzse zzseVar = new zzse();
        zzb = zzseVar;
        zzarm.zzaH(zzse.class, zzseVar);
    }

    private zzse() {
    }

    public static zzsc zzc() {
        return (zzsc) zzb.zzas();
    }

    public static zzse zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzse zzseVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzseVar.zzi = zzatqVar;
        zzseVar.zzf |= 2;
    }

    public static /* synthetic */ void zzj(zzse zzseVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzseVar.zzj = zzrlVar;
        zzseVar.zzf |= 4;
    }

    public static /* synthetic */ void zzl(zzse zzseVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzseVar.zzh = zzrlVar;
        zzseVar.zzf |= 1;
    }

    public final zzrl zza() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzb() {
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzsd zzd() {
        zzsd zzsdVar;
        int i9 = this.zzg;
        if (i9 == 0) {
            zzsdVar = zzsd.UPDATE_STATUS_UNKNOWN;
        } else if (i9 == 1) {
            zzsdVar = zzsd.UP_TO_DATE;
        } else if (i9 == 2) {
            zzsdVar = zzsd.UNKNOWN_UPDATE_AVAILABLE;
        } else if (i9 != 3) {
            zzsdVar = i9 != 4 ? null : zzsd.OS_UPDATE_AVAILABLE;
        } else {
            zzsdVar = zzsd.SECURITY_UPDATE_AVAILABLE;
        }
        return zzsdVar == null ? zzsd.UNRECOGNIZED : zzsdVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0000\u0001\u0001✒\u0004\u0000\u0000\u0000\u0001\f\u0002ဉ\u0001✑ဉ\u0000✒ဉ\u0002", new Object[]{"zzf", "zzg", "zzi", "zzh", "zzj"});
        }
        if (i10 == 3) {
            return new zzse();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzsc(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzse.class) {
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

    public final zzatq zzh() {
        zzatq zzatqVar = this.zzi;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final boolean zzm() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzn() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzo() {
        return (this.zzf & 1) != 0;
    }
}
