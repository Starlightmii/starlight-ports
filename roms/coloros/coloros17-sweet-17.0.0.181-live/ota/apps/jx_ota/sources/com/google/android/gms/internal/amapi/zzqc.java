package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzqc extends zzarm implements zzass {
    private static final zzqc zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private zzpm zzh;
    private zzart zzi = zzarm.zzaA();
    private zzpm zzj;

    static {
        zzqc zzqcVar = new zzqc();
        zzb = zzqcVar;
        zzarm.zzaH(zzqc.class, zzqcVar);
    }

    private zzqc() {
    }

    public static zzpw zzc() {
        return (zzpw) zzb.zzas();
    }

    public static /* synthetic */ void zzh(zzqc zzqcVar, zzqb zzqbVar) {
        zzqbVar.getClass();
        zzart zzartVar = zzqcVar.zzi;
        if (!zzartVar.zzc()) {
            zzqcVar.zzi = zzarm.zzaB(zzartVar);
        }
        zzqcVar.zzi.add(zzqbVar);
    }

    public static /* synthetic */ void zzj(zzqc zzqcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqcVar.zzh = zzpmVar;
        zzqcVar.zzf |= 1;
    }

    public static /* synthetic */ void zzk(zzqc zzqcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqcVar.zzj = zzpmVar;
        zzqcVar.zzf |= 2;
    }

    public final zzpm zza() {
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzb() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpx zzd() {
        zzpx zzpxVar;
        int i9 = this.zzg;
        if (i9 == 0) {
            zzpxVar = zzpx.SECURITY_PATCH_COMPONENT_UNSPECIFIED;
        } else if (i9 == 1) {
            zzpxVar = zzpx.SYSTEM;
        } else if (i9 == 2) {
            zzpxVar = zzpx.SYSTEM_MODULES;
        } else if (i9 == 3) {
            zzpxVar = zzpx.VENDOR;
        } else if (i9 != 4) {
            zzpxVar = i9 != 5 ? null : zzpx.WEBVIEW;
        } else {
            zzpxVar = zzpx.KERNEL;
        }
        return zzpxVar == null ? zzpx.UNRECOGNIZED : zzpxVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0000\u0001\u0001✒\u0004\u0000\u0001\u0000\u0001\f\u0002\u001b✑ဉ\u0000✒ဉ\u0001", new Object[]{"zzf", "zzg", "zzi", zzqb.class, "zzh", "zzj"});
        }
        if (i10 == 3) {
            return new zzqc();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpw(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqc.class) {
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

    public final List zzg() {
        return this.zzi;
    }

    public final boolean zzl() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzm() {
        return (this.zzf & 2) != 0;
    }
}
