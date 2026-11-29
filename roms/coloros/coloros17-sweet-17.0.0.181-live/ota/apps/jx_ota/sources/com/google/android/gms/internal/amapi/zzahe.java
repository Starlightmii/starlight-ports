package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahe extends zzarm implements zzass {
    private static final zzahe zzb;
    private static volatile zzasy zze;

    static {
        zzahe zzaheVar = new zzahe();
        zzb = zzaheVar;
        zzarm.zzaH(zzahe.class, zzaheVar);
    }

    private zzahe() {
    }

    public static zzahc zza() {
        return (zzahc) zzb.zzas();
    }

    public static zzahe zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzahd zzahdVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzahe();
        }
        if (i10 == 4) {
            return new zzahc(zzahdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahe.class) {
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
