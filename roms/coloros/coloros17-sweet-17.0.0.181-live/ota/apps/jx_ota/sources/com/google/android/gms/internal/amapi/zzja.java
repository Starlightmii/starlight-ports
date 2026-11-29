package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzja extends zzarm implements zzass {
    private static final zzja zzb;
    private static volatile zzasy zze;
    private String zzf = "";

    static {
        zzja zzjaVar = new zzja();
        zzb = zzjaVar;
        zzarm.zzaH(zzja.class, zzjaVar);
    }

    private zzja() {
    }

    public static zziz zza() {
        return (zziz) zzb.zzas();
    }

    public static zzja zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzja zzjaVar, String str) {
        str.getClass();
        zzjaVar.zzf = str;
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
            return new zzja();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zziz(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzja.class) {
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
