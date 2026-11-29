package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzia extends zzarm implements zzass {
    private static final zzia zzb;
    private static volatile zzasy zze;
    private zzasl zzf = zzasl.zza();

    static {
        zzia zziaVar = new zzia();
        zzb = zziaVar;
        zzarm.zzaH(zzia.class, zziaVar);
    }

    private zzia() {
    }

    public static zzhv zza() {
        return (zzhv) zzb.zzas();
    }

    public static zzia zzc() {
        return zzb;
    }

    public static /* synthetic */ Map zzd(zzia zziaVar) {
        if (!zziaVar.zzf.zze()) {
            zziaVar.zzf = zziaVar.zzf.zzb();
        }
        return zziaVar.zzf;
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
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzf", zzhz.zza});
        }
        if (i10 == 3) {
            return new zzia();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzhv(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzia.class) {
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
