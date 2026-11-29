package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzacj extends zzarm implements zzass {
    private static final zzacj zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;

    static {
        zzacj zzacjVar = new zzacj();
        zzb = zzacjVar;
        zzarm.zzaH(zzacj.class, zzacjVar);
    }

    private zzacj() {
    }

    public static zzach zza() {
        return (zzach) zzb.zzas();
    }

    public static zzacj zzc() {
        return zzb;
    }

    public final int zzd() {
        int iZza = zzaci.zza(this.zzg);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    public final int zze() {
        int iZza = zzaci.zza(this.zzf);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\f", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzacj();
        }
        zzadx zzadxVar = null;
        if (i10 == 4) {
            return new zzach(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzacj.class) {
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
}
