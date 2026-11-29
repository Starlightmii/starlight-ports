package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahq extends zzarm implements zzass {
    private static final zzahq zzb;
    private static volatile zzasy zze;

    static {
        zzahq zzahqVar = new zzahq();
        zzb = zzahqVar;
        zzarm.zzaH(zzahq.class, zzahqVar);
    }

    private zzahq() {
    }

    public static zzaho zza() {
        return (zzaho) zzb.zzas();
    }

    public static zzahq zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzahp zzahpVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzahq();
        }
        if (i10 == 4) {
            return new zzaho(zzahpVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahq.class) {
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
