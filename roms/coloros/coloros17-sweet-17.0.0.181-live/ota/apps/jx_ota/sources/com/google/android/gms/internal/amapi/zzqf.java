package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzqf extends zzarm implements zzass {
    private static final zzqf zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private zzpm zzh;
    private zzatq zzi;
    private zzpm zzj;

    static {
        zzqf zzqfVar = new zzqf();
        zzb = zzqfVar;
        zzarm.zzaH(zzqf.class, zzqfVar);
    }

    private zzqf() {
    }

    public static zzqd zzc() {
        return (zzqd) zzb.zzas();
    }

    public static zzqf zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzi(zzqf zzqfVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzqfVar.zzi = zzatqVar;
        zzqfVar.zzf |= 2;
    }

    public static /* synthetic */ void zzj(zzqf zzqfVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqfVar.zzj = zzpmVar;
        zzqfVar.zzf |= 4;
    }

    public static /* synthetic */ void zzl(zzqf zzqfVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqfVar.zzh = zzpmVar;
        zzqfVar.zzf |= 1;
    }

    public final zzpm zza() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzb() {
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzqe zzd() {
        zzqe zzqeVar;
        int i9 = this.zzg;
        if (i9 == 0) {
            zzqeVar = zzqe.UPDATE_STATUS_UNKNOWN;
        } else if (i9 == 1) {
            zzqeVar = zzqe.UP_TO_DATE;
        } else if (i9 == 2) {
            zzqeVar = zzqe.UNKNOWN_UPDATE_AVAILABLE;
        } else if (i9 != 3) {
            zzqeVar = i9 != 4 ? null : zzqe.OS_UPDATE_AVAILABLE;
        } else {
            zzqeVar = zzqe.SECURITY_UPDATE_AVAILABLE;
        }
        return zzqeVar == null ? zzqe.UNRECOGNIZED : zzqeVar;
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
            return new zzqf();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzqd(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqf.class) {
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
