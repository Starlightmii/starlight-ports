package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahk extends zzarm implements zzass {
    private static final zzahk zzb;
    private static volatile zzasy zze;

    static {
        zzahk zzahkVar = new zzahk();
        zzb = zzahkVar;
        zzarm.zzaH(zzahk.class, zzahkVar);
    }

    private zzahk() {
    }

    public static zzahi zza() {
        return (zzahi) zzb.zzas();
    }

    public static zzahk zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzahj zzahjVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzahk();
        }
        if (i10 == 4) {
            return new zzahi(zzahjVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahk.class) {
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
