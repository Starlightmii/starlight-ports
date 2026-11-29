package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzju extends zzarm implements zzass {
    private static final zzju zzb;
    private static volatile zzasy zze;
    private zzasl zzf = zzasl.zza();

    static {
        zzju zzjuVar = new zzju();
        zzb = zzjuVar;
        zzarm.zzaH(zzju.class, zzjuVar);
    }

    private zzju() {
    }

    public static zzjp zza() {
        return (zzjp) zzb.zzas();
    }

    public static zzju zzc() {
        return zzb;
    }

    public static /* synthetic */ Map zzd(zzju zzjuVar) {
        if (!zzjuVar.zzf.zze()) {
            zzjuVar.zzf = zzjuVar.zzf.zzb();
        }
        return zzjuVar.zzf;
    }

    public final Map zze() {
        return Collections.unmodifiableMap(this.zzf);
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzf", zzjt.zza});
        }
        if (i10 == 3) {
            return new zzju();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzjp(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzju.class) {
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
