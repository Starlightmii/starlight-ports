package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzez extends zzarm implements zzass {
    private static final zzez zzb;
    private static volatile zzasy zze;
    private String zzf = "";

    static {
        zzez zzezVar = new zzez();
        zzb = zzezVar;
        zzarm.zzaH(zzez.class, zzezVar);
    }

    private zzez() {
    }

    public static zzey zza() {
        return (zzey) zzb.zzas();
    }

    public static /* synthetic */ void zzc(zzez zzezVar, String str) {
        str.getClass();
        zzezVar.zzf = str;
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
            return new zzez();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzey(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzez.class) {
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
