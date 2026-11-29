package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzrt extends zzarm implements zzass {
    private static final zzrt zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzart zzg = zzarm.zzaA();
    private zzrl zzh;

    static {
        zzrt zzrtVar = new zzrt();
        zzb = zzrtVar;
        zzarm.zzaH(zzrt.class, zzrtVar);
    }

    private zzrt() {
    }

    public static zzrm zzb() {
        return (zzrm) zzb.zzas();
    }

    public static zzrt zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzrt zzrtVar, zzrs zzrsVar) {
        zzrsVar.getClass();
        zzart zzartVar = zzrtVar.zzg;
        if (!zzartVar.zzc()) {
            zzrtVar.zzg = zzarm.zzaB(zzartVar);
        }
        zzrtVar.zzg.add(zzrsVar);
    }

    public static /* synthetic */ void zzh(zzrt zzrtVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrtVar.zzh = zzrlVar;
        zzrtVar.zzf |= 1;
    }

    public final zzrl zza() {
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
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
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001✑\u0002\u0000\u0001\u0000\u0001\u001b✑ဉ\u0000", new Object[]{"zzf", "zzg", zzrs.class, "zzh"});
        }
        if (i10 == 3) {
            return new zzrt();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzrm(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzrt.class) {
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

    public final boolean zzi() {
        return (this.zzf & 1) != 0;
    }
}
