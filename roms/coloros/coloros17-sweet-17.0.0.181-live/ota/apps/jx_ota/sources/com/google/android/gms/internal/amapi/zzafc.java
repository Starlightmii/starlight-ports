package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzafc extends zzarm implements zzass {
    private static final zzafc zzb;
    private static volatile zzasy zze;

    static {
        zzafc zzafcVar = new zzafc();
        zzb = zzafcVar;
        zzarm.zzaH(zzafc.class, zzafcVar);
    }

    private zzafc() {
    }

    public static zzafa zza() {
        return (zzafa) zzb.zzas();
    }

    public static zzafc zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzafb zzafbVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzafc();
        }
        if (i10 == 4) {
            return new zzafa(zzafbVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzafc.class) {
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
