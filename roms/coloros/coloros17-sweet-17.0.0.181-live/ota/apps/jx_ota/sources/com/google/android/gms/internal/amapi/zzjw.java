package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzjw extends zzarm implements zzass {
    private static final zzjw zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzic zzg;

    static {
        zzjw zzjwVar = new zzjw();
        zzb = zzjwVar;
        zzarm.zzaH(zzjw.class, zzjwVar);
    }

    private zzjw() {
    }

    public static zzjv zzb() {
        return (zzjv) zzb.zzas();
    }

    public static zzjw zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzjw zzjwVar, zzic zzicVar) {
        zzicVar.getClass();
        zzjwVar.zzg = zzicVar;
        zzjwVar.zzf |= 1;
    }

    public final zzic zza() {
        zzic zzicVar = this.zzg;
        return zzicVar == null ? zzic.zzb() : zzicVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzjw();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzjv(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzjw.class) {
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
