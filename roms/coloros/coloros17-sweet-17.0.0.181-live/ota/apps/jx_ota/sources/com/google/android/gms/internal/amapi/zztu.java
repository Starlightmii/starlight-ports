package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zztu extends zzarm implements zzass {
    private static final zztu zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();
    private boolean zzg;

    static {
        zztu zztuVar = new zztu();
        zzb = zztuVar;
        zzarm.zzaH(zztu.class, zztuVar);
    }

    private zztu() {
    }

    public static zztu zzb() {
        return zzb;
    }

    public final List zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"zzf", zzvf.class, "zzg"});
        }
        if (i10 == 3) {
            return new zztu();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zztt(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zztu.class) {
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
