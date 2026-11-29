package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzyk extends zzarm implements zzass {
    private static final zzyk zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzyk zzykVar = new zzyk();
        zzb = zzykVar;
        zzarm.zzaH(zzyk.class, zzykVar);
    }

    private zzyk() {
    }

    public static zzyj zza() {
        return (zzyj) zzb.zzas();
    }

    public static /* synthetic */ void zzd(zzyk zzykVar, Iterable iterable) {
        zzykVar.zzg();
        zzaps.zzao(iterable, zzykVar.zzf);
    }

    public static /* synthetic */ void zze(zzyk zzykVar, zzlk zzlkVar) {
        zzlkVar.getClass();
        zzykVar.zzg();
        zzykVar.zzf.add(zzlkVar);
    }

    private final void zzg() {
        zzart zzartVar = this.zzf;
        if (zzartVar.zzc()) {
            return;
        }
        this.zzf = zzarm.zzaB(zzartVar);
    }

    public final List zzc() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzf", zzlk.class});
        }
        if (i10 == 3) {
            return new zzyk();
        }
        zzyn zzynVar = null;
        if (i10 == 4) {
            return new zzyj(zzynVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzyk.class) {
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
