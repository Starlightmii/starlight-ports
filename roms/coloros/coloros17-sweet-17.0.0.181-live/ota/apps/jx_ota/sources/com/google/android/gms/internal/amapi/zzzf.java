package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzzf extends zzarm implements zzass {
    private static final zzzf zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg = 0;
    private Object zzh;
    private zzavb zzi;

    static {
        zzzf zzzfVar = new zzzf();
        zzb = zzzfVar;
        zzarm.zzaH(zzzf.class, zzzfVar);
    }

    private zzzf() {
    }

    public static zzze zza() {
        return (zzze) zzb.zzas();
    }

    public static zzzf zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzzf zzzfVar, zzzd zzzdVar) {
        zzzdVar.getClass();
        zzzfVar.zzh = zzzdVar;
        zzzfVar.zzg = 1;
    }

    public static /* synthetic */ void zzg(zzzf zzzfVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzzfVar.zzi = zzavbVar;
        zzzfVar.zzf |= 1;
    }

    public final zzavb zzd() {
        zzavb zzavbVar = this.zzi;
        return zzavbVar == null ? zzavb.zze() : zzavbVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0001\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002ဉ\u0000", new Object[]{"zzh", "zzg", "zzf", zzzd.class, "zzi"});
        }
        if (i10 == 3) {
            return new zzzf();
        }
        zzzs zzzsVar = null;
        if (i10 == 4) {
            return new zzze(zzzsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzzf.class) {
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

    public final boolean zzh() {
        return this.zzg == 1;
    }

    public final boolean zzi() {
        return (this.zzf & 1) != 0;
    }
}
