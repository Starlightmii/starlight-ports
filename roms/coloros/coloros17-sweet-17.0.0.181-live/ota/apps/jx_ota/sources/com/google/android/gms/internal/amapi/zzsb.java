package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzsb extends zzarm implements zzass {
    private static final zzsb zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzg;
    private zzrl zzh;
    private zzart zzi = zzarm.zzaA();
    private zzrl zzj;

    static {
        zzsb zzsbVar = new zzsb();
        zzb = zzsbVar;
        zzarm.zzaH(zzsb.class, zzsbVar);
    }

    private zzsb() {
    }

    public static zzrv zzc() {
        return (zzrv) zzb.zzas();
    }

    public static /* synthetic */ void zzh(zzsb zzsbVar, zzsa zzsaVar) {
        zzsaVar.getClass();
        zzart zzartVar = zzsbVar.zzi;
        if (!zzartVar.zzc()) {
            zzsbVar.zzi = zzarm.zzaB(zzartVar);
        }
        zzsbVar.zzi.add(zzsaVar);
    }

    public static /* synthetic */ void zzj(zzsb zzsbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsbVar.zzh = zzrlVar;
        zzsbVar.zzf |= 1;
    }

    public static /* synthetic */ void zzk(zzsb zzsbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsbVar.zzj = zzrlVar;
        zzsbVar.zzf |= 2;
    }

    public final zzrl zza() {
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzb() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrw zzd() {
        zzrw zzrwVar;
        int i9 = this.zzg;
        if (i9 == 0) {
            zzrwVar = zzrw.SECURITY_PATCH_COMPONENT_UNSPECIFIED;
        } else if (i9 == 1) {
            zzrwVar = zzrw.SYSTEM;
        } else if (i9 == 2) {
            zzrwVar = zzrw.SYSTEM_MODULES;
        } else if (i9 == 3) {
            zzrwVar = zzrw.VENDOR;
        } else if (i9 != 4) {
            zzrwVar = i9 != 5 ? null : zzrw.WEBVIEW;
        } else {
            zzrwVar = zzrw.KERNEL;
        }
        return zzrwVar == null ? zzrw.UNRECOGNIZED : zzrwVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0000\u0001\u0001✒\u0004\u0000\u0001\u0000\u0001\f\u0002\u001b✑ဉ\u0000✒ဉ\u0001", new Object[]{"zzf", "zzg", "zzi", zzsa.class, "zzh", "zzj"});
        }
        if (i10 == 3) {
            return new zzsb();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzrv(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzsb.class) {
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
