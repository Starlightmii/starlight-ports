package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzagj extends zzarm implements zzass {
    private static final zzagj zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";

    static {
        zzagj zzagjVar = new zzagj();
        zzb = zzagjVar;
        zzarm.zzaH(zzagj.class, zzagjVar);
    }

    private zzagj() {
    }

    public static zzagh zza() {
        return (zzagh) zzb.zzas();
    }

    public static zzagj zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzagj zzagjVar, String str) {
        str.getClass();
        zzagjVar.zzf |= 1;
        zzagjVar.zzg = str;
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
            return new zzagj();
        }
        zzagi zzagiVar = null;
        if (i10 == 4) {
            return new zzagh(zzagiVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzagj.class) {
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
