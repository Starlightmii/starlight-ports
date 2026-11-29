package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzrd extends zzarm implements zzass {
    private static final zzrd zzb;
    private static volatile zzasy zze;
    private String zzf = "";

    static {
        zzrd zzrdVar = new zzrd();
        zzb = zzrdVar;
        zzarm.zzaH(zzrd.class, zzrdVar);
    }

    private zzrd() {
    }

    public static zzrc zza() {
        return (zzrc) zzb.zzas();
    }

    public static zzrd zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzrd zzrdVar, String str) {
        str.getClass();
        zzrdVar.zzf = str;
    }

    public final String zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzrd();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzrc(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzrd.class) {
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
