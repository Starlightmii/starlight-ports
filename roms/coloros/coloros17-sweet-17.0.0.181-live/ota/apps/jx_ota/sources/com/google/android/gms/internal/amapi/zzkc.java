package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzkc extends zzarm implements zzass {
    private static final zzkc zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private zzatq zzj;
    private zzatq zzk;
    private int zzl;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzkc zzkcVar = new zzkc();
        zzb = zzkcVar;
        zzarm.zzaH(zzkc.class, zzkcVar);
    }

    private zzkc() {
    }

    public static zzjo zza() {
        return (zzjo) zzb.zzas();
    }

    public static zzkc zzj() {
        return zzb;
    }

    public static /* synthetic */ void zzn(zzkc zzkcVar, zzju zzjuVar) {
        zzjuVar.getClass();
        zzkcVar.zzh = zzjuVar;
        zzkcVar.zzg = 5;
    }

    public static /* synthetic */ void zzo(zzkc zzkcVar, String str) {
        str.getClass();
        zzkcVar.zzi = str;
    }

    public static /* synthetic */ void zzp(zzkc zzkcVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzkcVar.zzk = zzatqVar;
        zzkcVar.zzf |= 2;
    }

    public static /* synthetic */ void zzq(zzkc zzkcVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzkcVar.zzj = zzatqVar;
        zzkcVar.zzf |= 1;
    }

    public static /* synthetic */ void zzr(zzkc zzkcVar, zzjw zzjwVar) {
        zzjwVar.getClass();
        zzkcVar.zzh = zzjwVar;
        zzkcVar.zzg = 7;
    }

    public static /* synthetic */ void zzs(zzkc zzkcVar, zzjy zzjyVar) {
        zzjyVar.getClass();
        zzkcVar.zzh = zzjyVar;
        zzkcVar.zzg = 6;
    }

    public static /* synthetic */ void zzu(zzkc zzkcVar, zzjw zzjwVar) {
        zzjwVar.getClass();
        zzkcVar.zzh = zzjwVar;
        zzkcVar.zzg = 8;
    }

    public final boolean zzA() {
        return this.zzg == 9;
    }

    public final boolean zzB() {
        return this.zzg == 8;
    }

    public final int zzC() {
        int i9 = this.zzg;
        if (i9 == 0) {
            return 1;
        }
        switch (i9) {
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            default:
                return 0;
        }
    }

    public final zzju zzb() {
        return this.zzg == 5 ? (zzju) this.zzh : zzju.zzc();
    }

    public final zzjw zzc() {
        return this.zzg == 7 ? (zzjw) this.zzh : zzjw.zzd();
    }

    public final zzjw zzd() {
        return this.zzg == 8 ? (zzjw) this.zzh : zzjw.zzd();
    }

    public final zzjy zze() {
        return this.zzg == 6 ? (zzjy) this.zzh : zzjy.zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\t\u0001\u0001\u0001\t\t\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004\f\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", "zzj", "zzk", "zzl", zzju.class, zzjy.class, zzjw.class, zzjw.class, zzka.class});
        }
        if (i10 == 3) {
            return new zzkc();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzjo(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzkc.class) {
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

    public final zzka zzg() {
        return this.zzg == 9 ? (zzka) this.zzh : zzka.zzd();
    }

    public final zzkb zzh() {
        zzkb zzkbVar;
        int i9 = this.zzl;
        if (i9 == 0) {
            zzkbVar = zzkb.UNSPECIFIED;
        } else if (i9 == 1) {
            zzkbVar = zzkb.GENERIC_ERROR;
        } else if (i9 != 2) {
            zzkbVar = i9 != 3 ? null : zzkb.COMPLETE;
        } else {
            zzkbVar = zzkb.PENDING;
        }
        return zzkbVar == null ? zzkb.UNRECOGNIZED : zzkbVar;
    }

    public final zzatq zzk() {
        zzatq zzatqVar = this.zzk;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final zzatq zzl() {
        zzatq zzatqVar = this.zzj;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final String zzm() {
        return this.zzi;
    }

    public final boolean zzv() {
        return this.zzg == 5;
    }

    public final boolean zzw() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzx() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzy() {
        return this.zzg == 7;
    }

    public final boolean zzz() {
        return this.zzg == 6;
    }
}
