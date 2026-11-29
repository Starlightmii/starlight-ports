package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzsa extends zzarm implements zzass {
    private static final zzsa zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private zzrl zzi;
    private zzrl zzj;

    static {
        zzsa zzsaVar = new zzsa();
        zzb = zzsaVar;
        zzarm.zzaH(zzsa.class, zzsaVar);
    }

    private zzsa() {
    }

    public static zzrx zzc() {
        return (zzrx) zzb.zzas();
    }

    public static /* synthetic */ void zzh(zzsa zzsaVar, String str) {
        str.getClass();
        zzsaVar.zzg = 2;
        zzsaVar.zzh = str;
    }

    public static /* synthetic */ void zzi(zzsa zzsaVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsaVar.zzj = zzrlVar;
        zzsaVar.zzf |= 2;
    }

    public static /* synthetic */ void zzj(zzsa zzsaVar, zzrz zzrzVar) {
        zzrzVar.getClass();
        zzsaVar.zzh = zzrzVar;
        zzsaVar.zzg = 1;
    }

    public static /* synthetic */ void zzk(zzsa zzsaVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsaVar.zzi = zzrlVar;
        zzsaVar.zzf |= 1;
    }

    public final zzrl zza() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzb() {
        zzrl zzrlVar = this.zzi;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrz zzd() {
        return this.zzg == 1 ? (zzrz) this.zzh : zzrz.zzh();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0001\u0001✒\u0004\u0000\u0000\u0000\u0001<\u0000\u0002Ȼ\u0000✑ဉ\u0000✒ဉ\u0001", new Object[]{"zzh", "zzg", "zzf", zzrz.class, "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new zzsa();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzrx(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzsa.class) {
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

    public final String zzg() {
        return this.zzg == 2 ? (String) this.zzh : "";
    }

    public final boolean zzl() {
        return this.zzg == 2;
    }

    public final boolean zzm() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzn() {
        return this.zzg == 1;
    }

    public final boolean zzo() {
        return (this.zzf & 1) != 0;
    }

    public final int zzp() {
        int i9 = this.zzg;
        if (i9 == 0) {
            return 1;
        }
        if (i9 != 1) {
            return i9 != 2 ? 0 : 3;
        }
        return 2;
    }
}
