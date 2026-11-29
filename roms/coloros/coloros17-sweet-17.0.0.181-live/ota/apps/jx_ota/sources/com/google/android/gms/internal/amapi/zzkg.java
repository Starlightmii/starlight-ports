package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzkg extends zzarm implements zzass {
    private static final zzkg zzb;
    private static volatile zzasy zze;
    private String zzf = "";

    static {
        zzkg zzkgVar = new zzkg();
        zzb = zzkgVar;
        zzarm.zzaH(zzkg.class, zzkgVar);
    }

    private zzkg() {
    }

    public static zzkf zza() {
        return (zzkf) zzb.zzas();
    }

    public static zzkg zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzkg zzkgVar, String str) {
        str.getClass();
        zzkgVar.zzf = str;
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
            return new zzkg();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzkf(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzkg.class) {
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
