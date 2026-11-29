package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzpu extends zzarm implements zzass {
    private static final zzpu zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzart zzg = zzarm.zzaA();
    private zzpm zzh;

    static {
        zzpu zzpuVar = new zzpu();
        zzb = zzpuVar;
        zzarm.zzaH(zzpu.class, zzpuVar);
    }

    private zzpu() {
    }

    public static zzpn zzb() {
        return (zzpn) zzb.zzas();
    }

    public static zzpu zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzpu zzpuVar, zzpt zzptVar) {
        zzptVar.getClass();
        zzart zzartVar = zzpuVar.zzg;
        if (!zzartVar.zzc()) {
            zzpuVar.zzg = zzarm.zzaB(zzartVar);
        }
        zzpuVar.zzg.add(zzptVar);
    }

    public static /* synthetic */ void zzh(zzpu zzpuVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpuVar.zzh = zzpmVar;
        zzpuVar.zzf |= 1;
    }

    public final zzpm zza() {
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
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
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001✑\u0002\u0000\u0001\u0000\u0001\u001b✑ဉ\u0000", new Object[]{"zzf", "zzg", zzpt.class, "zzh"});
        }
        if (i10 == 3) {
            return new zzpu();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpn(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzpu.class) {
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
