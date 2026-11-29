package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcck extends zzarm implements zzass {
    private static final zzcck zzb;
    private static volatile zzasy zze;

    static {
        zzcck zzcckVar = new zzcck();
        zzb = zzcckVar;
        zzarm.zzaH(zzcck.class, zzcckVar);
    }

    private zzcck() {
    }

    public static zzccj zzc() {
        return (zzccj) zzb.zzas();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzccn zzccnVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzcck();
        }
        if (i10 == 4) {
            return new zzccj(zzccnVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcck.class) {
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
