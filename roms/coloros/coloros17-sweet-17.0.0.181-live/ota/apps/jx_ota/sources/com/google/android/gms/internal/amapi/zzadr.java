package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzadr extends zzarm implements zzass {
    private static final zzadr zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private String zzh = "";

    static {
        zzadr zzadrVar = new zzadr();
        zzb = zzadrVar;
        zzarm.zzaH(zzadr.class, zzadrVar);
    }

    private zzadr() {
    }

    public static zzadq zzb() {
        return (zzadq) zzb.zzas();
    }

    public static zzadr zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzh(zzadr zzadrVar, String str) {
        str.getClass();
        zzadrVar.zzh = str;
    }

    public final int zza() {
        return this.zzg;
    }

    public final String zze() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\u0004\u0003Ȉ", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zzadr();
        }
        zzadx zzadxVar = null;
        if (i10 == 4) {
            return new zzadq(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzadr.class) {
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

    public final int zzi() {
        int i9 = this.zzf;
        int i10 = 2;
        if (i9 != 0) {
            if (i9 == 1) {
                i10 = 3;
            } else if (i9 == 2) {
                i10 = 4;
            } else if (i9 != 3) {
                i10 = i9 != 4 ? 0 : 6;
            } else {
                i10 = 5;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }
}
