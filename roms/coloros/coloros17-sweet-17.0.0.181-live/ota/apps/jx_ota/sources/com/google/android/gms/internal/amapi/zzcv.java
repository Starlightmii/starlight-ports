package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcv extends zzarm implements zzass {
    private static final zzcv zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private zzap zzj;
    private zzap zzk;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzcv zzcvVar = new zzcv();
        zzb = zzcvVar;
        zzarm.zzaH(zzcv.class, zzcvVar);
    }

    private zzcv() {
    }

    public static zzcp zze() {
        return (zzcp) zzb.zzas();
    }

    public static /* synthetic */ void zzk(zzcv zzcvVar, zzcm zzcmVar) {
        zzcmVar.getClass();
        zzcvVar.zzh = zzcmVar;
        zzcvVar.zzg = 3;
    }

    public static /* synthetic */ void zzl(zzcv zzcvVar, zzcs zzcsVar) {
        zzcsVar.getClass();
        zzcvVar.zzh = zzcsVar;
        zzcvVar.zzg = 4;
    }

    public static /* synthetic */ void zzm(zzcv zzcvVar, zzap zzapVar) {
        zzapVar.getClass();
        zzcvVar.zzk = zzapVar;
        zzcvVar.zzf |= 2;
    }

    public static /* synthetic */ void zzn(zzcv zzcvVar, zzco zzcoVar) {
        zzcoVar.getClass();
        zzcvVar.zzh = zzcoVar;
        zzcvVar.zzg = 5;
    }

    public static /* synthetic */ void zzo(zzcv zzcvVar, zzcu zzcuVar) {
        zzcuVar.getClass();
        zzcvVar.zzh = zzcuVar;
        zzcvVar.zzg = 2;
    }

    public static /* synthetic */ void zzp(zzcv zzcvVar, String str) {
        str.getClass();
        zzcvVar.zzi = str;
    }

    public static /* synthetic */ void zzq(zzcv zzcvVar, zzap zzapVar) {
        zzapVar.getClass();
        zzcvVar.zzj = zzapVar;
        zzcvVar.zzf |= 1;
    }

    public final zzap zza() {
        zzap zzapVar = this.zzk;
        return zzapVar == null ? zzap.zzc() : zzapVar;
    }

    public final zzap zzb() {
        zzap zzapVar = this.zzj;
        return zzapVar == null ? zzap.zzc() : zzapVar;
    }

    public final zzcm zzc() {
        return this.zzg == 3 ? (zzcm) this.zzh : zzcm.zzd();
    }

    public final zzco zzd() {
        return this.zzg == 5 ? (zzco) this.zzh : zzco.zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0000\u0007ဉ\u0001", new Object[]{"zzh", "zzg", "zzf", "zzi", zzcu.class, zzcm.class, zzcs.class, zzco.class, "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new zzcv();
        }
        zzcw zzcwVar = null;
        if (i10 == 4) {
            return new zzcp(zzcwVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcv.class) {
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

    public final zzcs zzg() {
        return this.zzg == 4 ? (zzcs) this.zzh : zzcs.zzd();
    }

    public final zzcu zzh() {
        return this.zzg == 2 ? (zzcu) this.zzh : zzcu.zzc();
    }

    public final String zzj() {
        return this.zzi;
    }

    public final boolean zzr() {
        return this.zzg == 3;
    }

    public final boolean zzs() {
        return this.zzg == 4;
    }

    public final boolean zzt() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzu() {
        return this.zzg == 5;
    }

    public final boolean zzv() {
        return this.zzg == 2;
    }

    public final boolean zzw() {
        return (this.zzf & 1) != 0;
    }

    public final int zzx() {
        int i9 = this.zzg;
        if (i9 == 0) {
            return 5;
        }
        if (i9 == 2) {
            return 1;
        }
        if (i9 == 3) {
            return 2;
        }
        if (i9 != 4) {
            return i9 != 5 ? 0 : 4;
        }
        return 3;
    }
}
