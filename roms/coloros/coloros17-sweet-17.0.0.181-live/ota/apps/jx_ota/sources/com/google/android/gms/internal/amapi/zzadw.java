package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzadw extends zzarm implements zzass {
    private static final zzadw zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzadw zzadwVar = new zzadw();
        zzb = zzadwVar;
        zzarm.zzaH(zzadw.class, zzadwVar);
    }

    private zzadw() {
    }

    public static zzadv zza() {
        return (zzadv) zzb.zzas();
    }

    public static zzadw zzc() {
        return zzb;
    }

    public final int zzd() {
        int i9 = this.zzf;
        int i10 = 2;
        if (i9 != 0) {
            if (i9 == 1) {
                i10 = 3;
            } else if (i9 != 2) {
                i10 = i9 != 3 ? 0 : 5;
            } else {
                i10 = 4;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzadw();
        }
        zzadx zzadxVar = null;
        if (i10 == 4) {
            return new zzadv(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzadw.class) {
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
