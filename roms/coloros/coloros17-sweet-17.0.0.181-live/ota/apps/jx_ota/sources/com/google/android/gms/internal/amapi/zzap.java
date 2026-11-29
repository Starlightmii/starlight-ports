package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzap extends zzarm implements zzass {
    private static final zzap zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";

    static {
        zzap zzapVar = new zzap();
        zzb = zzapVar;
        zzarm.zzaH(zzap.class, zzapVar);
    }

    private zzap() {
    }

    public static zzan zza() {
        return (zzan) zzb.zzas();
    }

    public static zzap zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzap zzapVar, String str) {
        str.getClass();
        zzapVar.zzf |= 1;
        zzapVar.zzg = str;
    }

    public final String zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzap();
        }
        zzao zzaoVar = null;
        if (i10 == 4) {
            return new zzan(zzaoVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzap.class) {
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
