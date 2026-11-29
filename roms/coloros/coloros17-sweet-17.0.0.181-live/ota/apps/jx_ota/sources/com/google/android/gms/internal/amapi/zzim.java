package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzim extends zzarm implements zzass {
    private static final zzim zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private zzatq zzj;
    private zzatq zzk;
    private int zzl;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzim zzimVar = new zzim();
        zzb = zzimVar;
        zzarm.zzaH(zzim.class, zzimVar);
    }

    private zzim() {
    }

    public static zzhu zza() {
        return (zzhu) zzb.zzas();
    }

    public static /* synthetic */ void zzm(zzim zzimVar, zzia zziaVar) {
        zziaVar.getClass();
        zzimVar.zzh = zziaVar;
        zzimVar.zzg = 5;
    }

    public static /* synthetic */ void zzn(zzim zzimVar, String str) {
        str.getClass();
        zzimVar.zzi = str;
    }

    public static /* synthetic */ void zzo(zzim zzimVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzimVar.zzk = zzatqVar;
        zzimVar.zzf |= 2;
    }

    public static /* synthetic */ void zzp(zzim zzimVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzimVar.zzj = zzatqVar;
        zzimVar.zzf |= 1;
    }

    public static /* synthetic */ void zzq(zzim zzimVar, zzic zzicVar) {
        zzicVar.getClass();
        zzimVar.zzh = zzicVar;
        zzimVar.zzg = 7;
    }

    public static /* synthetic */ void zzr(zzim zzimVar, zzie zzieVar) {
        zzieVar.getClass();
        zzimVar.zzh = zzieVar;
        zzimVar.zzg = 6;
    }

    public static /* synthetic */ void zzs(zzim zzimVar, zzik zzikVar) {
        zzikVar.getClass();
        zzimVar.zzh = zzikVar;
        zzimVar.zzg = 9;
    }

    public static /* synthetic */ void zzu(zzim zzimVar, zzic zzicVar) {
        zzicVar.getClass();
        zzimVar.zzh = zzicVar;
        zzimVar.zzg = 8;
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
            return 6;
        }
        switch (i9) {
            case 5:
                return 1;
            case 6:
                return 2;
            case 7:
                return 3;
            case 8:
                return 4;
            case 9:
                return 5;
            default:
                return 0;
        }
    }

    public final zzia zzb() {
        return this.zzg == 5 ? (zzia) this.zzh : zzia.zzc();
    }

    public final zzic zzc() {
        return this.zzg == 7 ? (zzic) this.zzh : zzic.zzb();
    }

    public final zzic zzd() {
        return this.zzg == 8 ? (zzic) this.zzh : zzic.zzb();
    }

    public final zzie zze() {
        return this.zzg == 6 ? (zzie) this.zzh : zzie.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\t\u0001\u0001\u0001\t\t\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004\f\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", "zzj", "zzk", "zzl", zzia.class, zzie.class, zzic.class, zzic.class, zzik.class});
        }
        if (i10 == 3) {
            return new zzim();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzhu(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzim.class) {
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

    public final zzik zzg() {
        return this.zzg == 9 ? (zzik) this.zzh : zzik.zzc();
    }

    public final zzil zzh() {
        zzil zzilVar;
        int i9 = this.zzl;
        if (i9 == 0) {
            zzilVar = zzil.UNSPECIFIED;
        } else if (i9 == 1) {
            zzilVar = zzil.GENERIC_ERROR;
        } else if (i9 != 2) {
            zzilVar = i9 != 3 ? null : zzil.COMPLETE;
        } else {
            zzilVar = zzil.PENDING;
        }
        return zzilVar == null ? zzil.UNRECOGNIZED : zzilVar;
    }

    public final zzatq zzj() {
        zzatq zzatqVar = this.zzk;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final zzatq zzk() {
        zzatq zzatqVar = this.zzj;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final String zzl() {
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
