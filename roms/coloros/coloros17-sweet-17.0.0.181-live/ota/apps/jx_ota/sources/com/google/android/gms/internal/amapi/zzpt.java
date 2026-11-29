package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzpt extends zzarm implements zzass {
    private static final zzarr zzb = new zzpo();
    private static final zzpt zze;
    private static volatile zzasy zzf;
    private int zzg;
    private zzarq zzh = zzarm.zzay();
    private zzpm zzi;
    private int zzj;
    private zzpm zzk;
    private int zzl;
    private zzpm zzm;

    static {
        zzpt zzptVar = new zzpt();
        zze = zzptVar;
        zzarm.zzaH(zzpt.class, zzptVar);
    }

    private zzpt() {
    }

    public static zzpp zzd() {
        return (zzpp) zze.zzas();
    }

    public static /* synthetic */ void zzj(zzpt zzptVar, zzpq zzpqVar) {
        zzpqVar.getClass();
        zzarq zzarqVar = zzptVar.zzh;
        if (!zzarqVar.zzc()) {
            zzptVar.zzh = zzarm.zzaz(zzarqVar);
        }
        zzptVar.zzh.zzh(zzpqVar.zza());
    }

    public static /* synthetic */ void zzk(zzpt zzptVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzptVar.zzi = zzpmVar;
        zzptVar.zzg |= 1;
    }

    public static /* synthetic */ void zzm(zzpt zzptVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzptVar.zzm = zzpmVar;
        zzptVar.zzg |= 4;
    }

    public static /* synthetic */ void zzo(zzpt zzptVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzptVar.zzk = zzpmVar;
        zzptVar.zzg |= 2;
    }

    public final zzpm zza() {
        zzpm zzpmVar = this.zzi;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzb() {
        zzpm zzpmVar = this.zzm;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzc() {
        zzpm zzpmVar = this.zzk;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpr zze() {
        zzpr zzprVar;
        int i9 = this.zzl;
        if (i9 == 0) {
            zzprVar = zzpr.PRIVATE_DNS_STATE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzprVar = i9 != 2 ? null : zzpr.INACTIVE;
        } else {
            zzprVar = zzpr.ACTIVE;
        }
        return zzprVar == null ? zzpr.UNRECOGNIZED : zzprVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zze, "\u0004\u0006\u0000\u0001\u0001✓\u0006\u0000\u0001\u0000\u0001,\u0002\f\u0003\f✑ဉ\u0000✒ဉ\u0001✓ဉ\u0002", new Object[]{"zzg", "zzh", "zzj", "zzl", "zzi", "zzk", "zzm"});
        }
        if (i10 == 3) {
            return new zzpt();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpp(zzqhVar);
        }
        if (i10 == 5) {
            return zze;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zzf;
        if (zzariVar == null) {
            synchronized (zzpt.class) {
                try {
                    zzariVar = zzf;
                    if (zzariVar == null) {
                        zzariVar = new zzari(zze);
                        zzf = zzariVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzariVar;
    }

    public final zzps zzg() {
        zzps zzpsVar;
        int i9 = this.zzj;
        if (i9 == 0) {
            zzpsVar = zzps.WIFI_SECURITY_UNSPECIFIED;
        } else if (i9 == 1) {
            zzpsVar = zzps.OPEN;
        } else if (i9 == 2) {
            zzpsVar = zzps.PERSONAL;
        } else if (i9 != 3) {
            zzpsVar = i9 != 4 ? null : zzps.ENTERPRISE_192;
        } else {
            zzpsVar = zzps.ENTERPRISE_EAP;
        }
        return zzpsVar == null ? zzps.UNRECOGNIZED : zzpsVar;
    }

    public final List zzi() {
        return new zzars(this.zzh, zzb);
    }

    public final boolean zzp() {
        return (this.zzg & 1) != 0;
    }

    public final boolean zzq() {
        return (this.zzg & 4) != 0;
    }

    public final boolean zzr() {
        return (this.zzg & 2) != 0;
    }
}
