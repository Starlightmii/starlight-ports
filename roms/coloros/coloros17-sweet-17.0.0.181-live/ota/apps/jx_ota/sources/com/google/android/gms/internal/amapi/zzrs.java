package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzrs extends zzarm implements zzass {
    private static final zzarr zzb = new zzrn();
    private static final zzrs zze;
    private static volatile zzasy zzf;
    private int zzg;
    private zzarq zzh = zzarm.zzay();
    private zzrl zzi;
    private int zzj;
    private zzrl zzk;
    private int zzl;
    private zzrl zzm;

    static {
        zzrs zzrsVar = new zzrs();
        zze = zzrsVar;
        zzarm.zzaH(zzrs.class, zzrsVar);
    }

    private zzrs() {
    }

    public static zzro zzd() {
        return (zzro) zze.zzas();
    }

    public static /* synthetic */ void zzj(zzrs zzrsVar, zzrp zzrpVar) {
        zzrpVar.getClass();
        zzarq zzarqVar = zzrsVar.zzh;
        if (!zzarqVar.zzc()) {
            zzrsVar.zzh = zzarm.zzaz(zzarqVar);
        }
        zzrsVar.zzh.zzh(zzrpVar.zza());
    }

    public static /* synthetic */ void zzk(zzrs zzrsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrsVar.zzi = zzrlVar;
        zzrsVar.zzg |= 1;
    }

    public static /* synthetic */ void zzm(zzrs zzrsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrsVar.zzm = zzrlVar;
        zzrsVar.zzg |= 4;
    }

    public static /* synthetic */ void zzo(zzrs zzrsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrsVar.zzk = zzrlVar;
        zzrsVar.zzg |= 2;
    }

    public final zzrl zza() {
        zzrl zzrlVar = this.zzi;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzb() {
        zzrl zzrlVar = this.zzm;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzc() {
        zzrl zzrlVar = this.zzk;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrq zze() {
        zzrq zzrqVar;
        int i9 = this.zzl;
        if (i9 == 0) {
            zzrqVar = zzrq.PRIVATE_DNS_STATE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzrqVar = i9 != 2 ? null : zzrq.INACTIVE;
        } else {
            zzrqVar = zzrq.ACTIVE;
        }
        return zzrqVar == null ? zzrq.UNRECOGNIZED : zzrqVar;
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
            return new zzrs();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzro(zzsgVar);
        }
        if (i10 == 5) {
            return zze;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zzf;
        if (zzariVar == null) {
            synchronized (zzrs.class) {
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

    public final zzrr zzg() {
        zzrr zzrrVar;
        int i9 = this.zzj;
        if (i9 == 0) {
            zzrrVar = zzrr.WIFI_SECURITY_UNSPECIFIED;
        } else if (i9 == 1) {
            zzrrVar = zzrr.OPEN;
        } else if (i9 == 2) {
            zzrrVar = zzrr.PERSONAL;
        } else if (i9 != 3) {
            zzrrVar = i9 != 4 ? null : zzrr.ENTERPRISE_192;
        } else {
            zzrrVar = zzrr.ENTERPRISE_EAP;
        }
        return zzrrVar == null ? zzrr.UNRECOGNIZED : zzrrVar;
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
