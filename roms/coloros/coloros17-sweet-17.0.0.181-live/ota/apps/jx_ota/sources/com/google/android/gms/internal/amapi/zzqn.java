package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzqn extends zzarm implements zzass {
    private static final zzqn zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzrl zzh;
    private zzrl zzj;
    private long zzk;
    private zzrl zzl;
    private zzrl zzn;
    private zzatq zzo;
    private zzrl zzp;
    private zzrl zzr;
    private int zzs;
    private zzrl zzt;
    private String zzg = "";
    private String zzi = "";
    private zzart zzm = zzarm.zzaA();
    private String zzq = "";

    static {
        zzqn zzqnVar = new zzqn();
        zzb = zzqnVar;
        zzarm.zzaH(zzqn.class, zzqnVar);
    }

    private zzqn() {
    }

    public static /* synthetic */ void zzA(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzg = str;
    }

    public static /* synthetic */ void zzB(zzqn zzqnVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqnVar.zzh = zzrlVar;
        zzqnVar.zzf |= 1;
    }

    public static /* synthetic */ void zzC(zzqn zzqnVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqnVar.zzn = zzrlVar;
        zzqnVar.zzf |= 8;
    }

    public static /* synthetic */ void zzD(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzi = str;
    }

    public static /* synthetic */ void zzE(zzqn zzqnVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqnVar.zzj = zzrlVar;
        zzqnVar.zzf |= 2;
    }

    public static zzqm zzc() {
        return (zzqm) zzb.zzas();
    }

    public static /* synthetic */ void zzr(zzqn zzqnVar, Iterable iterable) {
        zzart zzartVar = zzqnVar.zzm;
        if (!zzartVar.zzc()) {
            zzqnVar.zzm = zzarm.zzaB(zzartVar);
        }
        zzaps.zzao(iterable, zzqnVar.zzm);
    }

    public static /* synthetic */ void zzt(zzqn zzqnVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqnVar.zzt = zzrlVar;
        zzqnVar.zzf |= 128;
    }

    public static /* synthetic */ void zzu(zzqn zzqnVar, String str) {
        str.getClass();
        zzqnVar.zzq = str;
    }

    public static /* synthetic */ void zzv(zzqn zzqnVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqnVar.zzr = zzrlVar;
        zzqnVar.zzf |= 64;
    }

    public static /* synthetic */ void zzw(zzqn zzqnVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzqnVar.zzo = zzatqVar;
        zzqnVar.zzf |= 16;
    }

    public static /* synthetic */ void zzx(zzqn zzqnVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqnVar.zzp = zzrlVar;
        zzqnVar.zzf |= 32;
    }

    public static /* synthetic */ void zzz(zzqn zzqnVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqnVar.zzl = zzrlVar;
        zzqnVar.zzf |= 4;
    }

    public final boolean zzF() {
        return (this.zzf & 128) != 0;
    }

    public final boolean zzG() {
        return (this.zzf & 64) != 0;
    }

    public final boolean zzH() {
        return (this.zzf & 16) != 0;
    }

    public final boolean zzI() {
        return (this.zzf & 32) != 0;
    }

    public final boolean zzJ() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzK() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzL() {
        return (this.zzf & 8) != 0;
    }

    public final boolean zzM() {
        return (this.zzf & 2) != 0;
    }

    public final long zza() {
        return this.zzk;
    }

    public final zzql zzb() {
        zzql zzqlVar;
        int i9 = this.zzs;
        if (i9 == 0) {
            zzqlVar = zzql.APPLICATION_SOURCE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzqlVar = zzql.SYSTEM_APP_FACTORY_VERSION;
        } else if (i9 == 2) {
            zzqlVar = zzql.SYSTEM_APP_UPDATED_VERSION;
        } else if (i9 != 3) {
            zzqlVar = i9 != 4 ? null : zzql.CUSTOM;
        } else {
            zzqlVar = zzql.INSTALLED_FROM_PLAY_STORE;
        }
        return zzqlVar == null ? zzql.UNRECOGNIZED : zzqlVar;
    }

    public final zzrl zze() {
        zzrl zzrlVar = this.zzt;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u000e\u0000\u0001\u0001✗\u000e\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0002\u0004Ț\u0005ဉ\u0004\u0006Ȉ\u0007\f✑ဉ\u0000✒ဉ\u0001✓ဉ\u0002✔ဉ\u0003✕ဉ\u0005✖ဉ\u0006✗ဉ\u0007", new Object[]{"zzf", "zzg", "zzi", "zzk", "zzm", "zzo", "zzq", "zzs", "zzh", "zzj", "zzl", "zzn", "zzp", "zzr", "zzt"});
        }
        if (i10 == 3) {
            return new zzqn();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzqm(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqn.class) {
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

    public final zzrl zzg() {
        zzrl zzrlVar = this.zzr;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzh() {
        zzrl zzrlVar = this.zzp;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzi() {
        zzrl zzrlVar = this.zzl;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzj() {
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzk() {
        zzrl zzrlVar = this.zzn;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzl() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzatq zzm() {
        zzatq zzatqVar = this.zzo;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final String zzn() {
        return this.zzq;
    }

    public final String zzo() {
        return this.zzg;
    }

    public final String zzp() {
        return this.zzi;
    }

    public final List zzq() {
        return this.zzm;
    }
}
