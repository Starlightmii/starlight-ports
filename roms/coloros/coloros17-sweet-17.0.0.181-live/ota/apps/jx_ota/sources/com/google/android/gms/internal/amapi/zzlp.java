package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzlp extends zzarm implements zzass {
    private static final zzlp zzb;
    private static volatile zzasy zze;
    private zzasl zzf = zzasl.zza();

    static {
        zzlp zzlpVar = new zzlp();
        zzb = zzlpVar;
        zzarm.zzaH(zzlp.class, zzlpVar);
    }

    private zzlp() {
    }

    public static zzln zza() {
        return (zzln) zzb.zzas();
    }

    public static zzlp zzc() {
        return zzb;
    }

    public static /* synthetic */ Map zzd(zzlp zzlpVar) {
        if (!zzlpVar.zzf.zze()) {
            zzlpVar.zzf = zzlpVar.zzf.zzb();
        }
        return zzlpVar.zzf;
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
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzf", zzlo.zza});
        }
        if (i10 == 3) {
            return new zzlp();
        }
        zzlx zzlxVar = null;
        if (i10 == 4) {
            return new zzln(zzlxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzlp.class) {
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
