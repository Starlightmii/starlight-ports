package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzafr extends zzarm implements zzass {
    private static final zzafr zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzart zzg = zzarm.zzaA();
    private zzavb zzh;

    static {
        zzafr zzafrVar = new zzafr();
        zzb = zzafrVar;
        zzarm.zzaH(zzafr.class, zzafrVar);
    }

    private zzafr() {
    }

    public static zzafp zza() {
        return (zzafp) zzb.zzas();
    }

    public static zzafr zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzafr zzafrVar, zzaik zzaikVar) {
        zzaikVar.getClass();
        zzart zzartVar = zzafrVar.zzg;
        if (!zzartVar.zzc()) {
            zzafrVar.zzg = zzarm.zzaB(zzartVar);
        }
        zzafrVar.zzg.add(zzaikVar);
    }

    public final zzavb zzd() {
        zzavb zzavbVar = this.zzh;
        return zzavbVar == null ? zzavb.zze() : zzavbVar;
    }

    public final List zze() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzf", "zzg", zzaik.class, "zzh"});
        }
        if (i10 == 3) {
            return new zzafr();
        }
        zzafq zzafqVar = null;
        if (i10 == 4) {
            return new zzafp(zzafqVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzafr.class) {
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

    public final boolean zzh() {
        return (this.zzf & 1) != 0;
    }
}
