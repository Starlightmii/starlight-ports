package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzvd extends zzarm implements zzass {
    private static final zzvd zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzvd zzvdVar = new zzvd();
        zzb = zzvdVar;
        zzarm.zzaH(zzvd.class, zzvdVar);
    }

    private zzvd() {
    }

    public static zzvd zzc() {
        return zzb;
    }

    public final zztv zza() {
        return this.zzf == 1 ? (zztv) this.zzg : zztv.zzg();
    }

    public final boolean zzd() {
        return this.zzf == 4;
    }

    public final boolean zze() {
        return this.zzf == 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\n\u0001\u0000\u0001\n\n\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000", new Object[]{"zzg", "zzf", zztv.class, zzva.class, zzvc.class, zzum.class, zzuq.class, zzuw.class, zzus.class, zzuu.class, zzuo.class, zzuy.class});
        }
        if (i10 == 3) {
            return new zzvd();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zzuk(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzvd.class) {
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

    public final boolean zzg() {
        return this.zzf == 9;
    }

    public final boolean zzh() {
        return this.zzf == 5;
    }

    public final boolean zzi() {
        return this.zzf == 7;
    }

    public final boolean zzj() {
        return this.zzf == 8;
    }

    public final boolean zzk() {
        return this.zzf == 6;
    }

    public final boolean zzl() {
        return this.zzf == 10;
    }

    public final boolean zzm() {
        return this.zzf == 2;
    }

    public final boolean zzn() {
        return this.zzf == 3;
    }
}
