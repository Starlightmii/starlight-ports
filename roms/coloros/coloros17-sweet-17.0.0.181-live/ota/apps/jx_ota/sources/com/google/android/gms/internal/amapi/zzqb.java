package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzqb extends zzarm implements zzass {
    private static final zzqb zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private zzpm zzi;
    private zzpm zzj;

    static {
        zzqb zzqbVar = new zzqb();
        zzb = zzqbVar;
        zzarm.zzaH(zzqb.class, zzqbVar);
    }

    private zzqb() {
    }

    public static zzpy zzc() {
        return (zzpy) zzb.zzas();
    }

    public static /* synthetic */ void zzh(zzqb zzqbVar, String str) {
        str.getClass();
        zzqbVar.zzg = 2;
        zzqbVar.zzh = str;
    }

    public static /* synthetic */ void zzi(zzqb zzqbVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqbVar.zzj = zzpmVar;
        zzqbVar.zzf |= 2;
    }

    public static /* synthetic */ void zzj(zzqb zzqbVar, zzqa zzqaVar) {
        zzqaVar.getClass();
        zzqbVar.zzh = zzqaVar;
        zzqbVar.zzg = 1;
    }

    public static /* synthetic */ void zzk(zzqb zzqbVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqbVar.zzi = zzpmVar;
        zzqbVar.zzf |= 1;
    }

    public final zzpm zza() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzb() {
        zzpm zzpmVar = this.zzi;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzqa zzd() {
        return this.zzg == 1 ? (zzqa) this.zzh : zzqa.zzh();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0001\u0001✒\u0004\u0000\u0000\u0000\u0001<\u0000\u0002Ȼ\u0000✑ဉ\u0000✒ဉ\u0001", new Object[]{"zzh", "zzg", "zzf", zzqa.class, "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new zzqb();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpy(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqb.class) {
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
            return 3;
        }
        int i10 = 1;
        if (i9 != 1) {
            i10 = 2;
            if (i9 != 2) {
                return 0;
            }
        }
        return i10;
    }
}
