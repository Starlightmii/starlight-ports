package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzfd extends zzarm implements zzass {
    private static final zzfd zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private zzavb zzj;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzfd zzfdVar = new zzfd();
        zzb = zzfdVar;
        zzarm.zzaH(zzfd.class, zzfdVar);
    }

    private zzfd() {
    }

    public static zzfa zza() {
        return (zzfa) zzb.zzas();
    }

    public static zzfd zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzfd zzfdVar, String str) {
        str.getClass();
        zzfdVar.zzi = str;
    }

    public static /* synthetic */ void zze(zzfd zzfdVar, zzez zzezVar) {
        zzezVar.getClass();
        zzfdVar.zzh = zzezVar;
        zzfdVar.zzg = 2;
    }

    public static /* synthetic */ void zzg(zzfd zzfdVar, zzavb zzavbVar) {
        zzfdVar.zzj = zzavbVar;
        zzfdVar.zzf |= 1;
    }

    public static /* synthetic */ void zzh(zzfd zzfdVar, zzfc zzfcVar) {
        zzfcVar.getClass();
        zzfdVar.zzh = zzfcVar;
        zzfdVar.zzg = 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003<\u0000\u0004ဉ\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzez.class, zzfc.class, "zzj"});
        }
        if (i10 == 3) {
            return new zzfd();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzfa(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzfd.class) {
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
