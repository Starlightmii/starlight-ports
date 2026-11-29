package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcas extends zzarm implements zzass {
    private static final zzcas zzb;
    private static volatile zzasy zze;

    static {
        zzcas zzcasVar = new zzcas();
        zzb = zzcasVar;
        zzarm.zzaH(zzcas.class, zzcasVar);
    }

    private zzcas() {
    }

    public static zzcar zzc() {
        return (zzcar) zzb.zzas();
    }

    public static zzcas zze() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        zzccd zzccdVar = null;
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0000", null);
        }
        if (i10 == 3) {
            return new zzcas();
        }
        if (i10 == 4) {
            return new zzcar(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcas.class) {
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
