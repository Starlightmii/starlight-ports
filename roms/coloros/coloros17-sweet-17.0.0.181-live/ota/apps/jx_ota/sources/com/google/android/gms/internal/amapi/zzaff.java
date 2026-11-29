package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaff extends zzarm implements zzass {
    private static final zzaff zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzavb zzg;

    static {
        zzaff zzaffVar = new zzaff();
        zzb = zzaffVar;
        zzarm.zzaH(zzaff.class, zzaffVar);
    }

    private zzaff() {
    }

    public static zzafd zza() {
        return (zzafd) zzb.zzas();
    }

    public static zzaff zzc() {
        return zzb;
    }

    public final zzavb zzd() {
        zzavb zzavbVar = this.zzg;
        return zzavbVar == null ? zzavb.zze() : zzavbVar;
    }

    public final boolean zze() {
        return (this.zzf & 1) != 0;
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
            return new zzaff();
        }
        zzafe zzafeVar = null;
        if (i10 == 4) {
            return new zzafd(zzafeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaff.class) {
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
