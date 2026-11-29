package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaew extends zzarm implements zzass {
    private static final zzaew zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzavb zzg;

    static {
        zzaew zzaewVar = new zzaew();
        zzb = zzaewVar;
        zzarm.zzaH(zzaew.class, zzaewVar);
    }

    private zzaew() {
    }

    public static zzaeu zza() {
        return (zzaeu) zzb.zzas();
    }

    public static zzaew zzc() {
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
            return new zzaew();
        }
        zzaev zzaevVar = null;
        if (i10 == 4) {
            return new zzaeu(zzaevVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaew.class) {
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
