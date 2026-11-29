package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzio extends zzarm implements zzass {
    private static final zzio zzb;
    private static volatile zzasy zze;
    private String zzf = "";

    static {
        zzio zzioVar = new zzio();
        zzb = zzioVar;
        zzarm.zzaH(zzio.class, zzioVar);
    }

    private zzio() {
    }

    public static zzin zza() {
        return (zzin) zzb.zzas();
    }

    public static /* synthetic */ void zzd(zzio zzioVar, String str) {
        str.getClass();
        zzioVar.zzf = str;
    }

    public final String zzc() {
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
            return new zzio();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzin(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzio.class) {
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
