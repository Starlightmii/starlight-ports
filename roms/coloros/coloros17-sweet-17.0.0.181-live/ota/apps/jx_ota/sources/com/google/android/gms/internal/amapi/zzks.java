package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzks extends zzarm implements zzass {
    private static final zzks zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private zzavb zzi;

    static {
        zzks zzksVar = new zzks();
        zzb = zzksVar;
        zzarm.zzaH(zzks.class, zzksVar);
    }

    private zzks() {
    }

    public static zzkh zza() {
        return (zzkh) zzb.zzas();
    }

    public static zzks zzi() {
        return zzb;
    }

    public static /* synthetic */ void zzj(zzks zzksVar, zzkj zzkjVar) {
        zzkjVar.getClass();
        zzksVar.zzh = zzkjVar;
        zzksVar.zzg = 1;
    }

    public static /* synthetic */ void zzk(zzks zzksVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzksVar.zzi = zzavbVar;
        zzksVar.zzf |= 1;
    }

    public static /* synthetic */ void zzl(zzks zzksVar, zzkl zzklVar) {
        zzklVar.getClass();
        zzksVar.zzh = zzklVar;
        zzksVar.zzg = 3;
    }

    public static /* synthetic */ void zzm(zzks zzksVar, zzkn zzknVar) {
        zzknVar.getClass();
        zzksVar.zzh = zzknVar;
        zzksVar.zzg = 5;
    }

    public static /* synthetic */ void zzn(zzks zzksVar, zzkp zzkpVar) {
        zzkpVar.getClass();
        zzksVar.zzh = zzkpVar;
        zzksVar.zzg = 6;
    }

    public static /* synthetic */ void zzo(zzks zzksVar, zzkr zzkrVar) {
        zzkrVar.getClass();
        zzksVar.zzh = zzkrVar;
        zzksVar.zzg = 4;
    }

    public final zzkj zzb() {
        return this.zzg == 1 ? (zzkj) this.zzh : zzkj.zzc();
    }

    public final zzkl zzc() {
        return this.zzg == 3 ? (zzkl) this.zzh : zzkl.zzd();
    }

    public final zzkn zzd() {
        return this.zzg == 5 ? (zzkn) this.zzh : zzkn.zzd();
    }

    public final zzkp zze() {
        return this.zzg == 6 ? (zzkp) this.zzh : zzkp.zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002ဉ\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zzh", "zzg", "zzf", zzkj.class, "zzi", zzkl.class, zzkr.class, zzkn.class, zzkp.class});
        }
        if (i10 == 3) {
            return new zzks();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzkh(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzks.class) {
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

    public final zzkr zzg() {
        return this.zzg == 4 ? (zzkr) this.zzh : zzkr.zzd();
    }

    public final boolean zzp() {
        return this.zzg == 1;
    }

    public final boolean zzq() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzr() {
        return this.zzg == 3;
    }

    public final boolean zzs() {
        return this.zzg == 5;
    }

    public final boolean zzt() {
        return this.zzg == 6;
    }

    public final boolean zzu() {
        return this.zzg == 4;
    }

    public final int zzv() {
        int i9 = this.zzg;
        if (i9 == 0) {
            return 1;
        }
        if (i9 == 1) {
            return 2;
        }
        if (i9 == 3) {
            return 4;
        }
        if (i9 == 4) {
            return 5;
        }
        if (i9 != 5) {
            return i9 != 6 ? 0 : 7;
        }
        return 6;
    }
}
