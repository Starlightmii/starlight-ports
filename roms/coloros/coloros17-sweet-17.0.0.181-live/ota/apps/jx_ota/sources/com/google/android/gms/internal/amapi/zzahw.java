package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahw extends zzarm implements zzass {
    private static final zzahw zzb;
    private static volatile zzasy zze;

    static {
        zzahw zzahwVar = new zzahw();
        zzb = zzahwVar;
        zzarm.zzaH(zzahw.class, zzahwVar);
    }

    private zzahw() {
    }

    public static zzahu zza() {
        return (zzahu) zzb.zzas();
    }

    public static zzahw zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzahv zzahvVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzahw();
        }
        if (i10 == 4) {
            return new zzahu(zzahvVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahw.class) {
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
