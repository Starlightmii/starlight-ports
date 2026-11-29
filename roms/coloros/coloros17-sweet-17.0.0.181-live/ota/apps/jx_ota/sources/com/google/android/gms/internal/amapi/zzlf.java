package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzlf extends zzarm implements zzass {
    private static final zzlf zzb;
    private static volatile zzasy zze;
    private zzasl zzf = zzasl.zza();

    static {
        zzlf zzlfVar = new zzlf();
        zzb = zzlfVar;
        zzarm.zzaH(zzlf.class, zzlfVar);
    }

    private zzlf() {
    }

    public static zzld zza() {
        return (zzld) zzb.zzas();
    }

    public static zzlf zzc() {
        return zzb;
    }

    public static /* synthetic */ Map zzd(zzlf zzlfVar) {
        if (!zzlfVar.zzf.zze()) {
            zzlfVar.zzf = zzlfVar.zzf.zzb();
        }
        return zzlfVar.zzf;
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
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzf", zzle.zza});
        }
        if (i10 == 3) {
            return new zzlf();
        }
        zzll zzllVar = null;
        if (i10 == 4) {
            return new zzld(zzllVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzlf.class) {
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
