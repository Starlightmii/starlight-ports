package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzym extends zzarm implements zzass {
    private static final zzym zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzart zzg = zzarm.zzaA();
    private zzap zzh;

    static {
        zzym zzymVar = new zzym();
        zzb = zzymVar;
        zzarm.zzaH(zzym.class, zzymVar);
    }

    private zzym() {
    }

    public static zzyl zza() {
        return (zzyl) zzb.zzas();
    }

    public static /* synthetic */ void zzd(zzym zzymVar, Iterable iterable) {
        zzymVar.zzh();
        zzaps.zzao(iterable, zzymVar.zzg);
    }

    public static /* synthetic */ void zze(zzym zzymVar, zzlk zzlkVar) {
        zzlkVar.getClass();
        zzymVar.zzh();
        zzymVar.zzg.add(zzlkVar);
    }

    public static /* synthetic */ void zzg(zzym zzymVar, zzap zzapVar) {
        zzapVar.getClass();
        zzymVar.zzh = zzapVar;
        zzymVar.zzf |= 1;
    }

    private final void zzh() {
        zzart zzartVar = this.zzg;
        if (zzartVar.zzc()) {
            return;
        }
        this.zzg = zzarm.zzaB(zzartVar);
    }

    public final List zzc() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzf", "zzg", zzlk.class, "zzh"});
        }
        if (i10 == 3) {
            return new zzym();
        }
        zzyn zzynVar = null;
        if (i10 == 4) {
            return new zzyl(zzynVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzym.class) {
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
