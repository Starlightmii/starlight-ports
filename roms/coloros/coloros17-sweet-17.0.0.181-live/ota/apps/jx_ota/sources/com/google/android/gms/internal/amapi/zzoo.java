package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzoo extends zzarm implements zzass {
    private static final zzoo zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzpm zzh;
    private zzpm zzj;
    private long zzk;
    private zzpm zzl;
    private zzpm zzn;
    private zzatq zzo;
    private zzpm zzp;
    private zzpm zzr;
    private int zzs;
    private zzpm zzt;
    private String zzg = "";
    private String zzi = "";
    private zzart zzm = zzarm.zzaA();
    private String zzq = "";

    static {
        zzoo zzooVar = new zzoo();
        zzb = zzooVar;
        zzarm.zzaH(zzoo.class, zzooVar);
    }

    private zzoo() {
    }

    public static /* synthetic */ void zzA(zzoo zzooVar, String str) {
        str.getClass();
        zzooVar.zzg = str;
    }

    public static /* synthetic */ void zzB(zzoo zzooVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzooVar.zzh = zzpmVar;
        zzooVar.zzf |= 1;
    }

    public static /* synthetic */ void zzC(zzoo zzooVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzooVar.zzn = zzpmVar;
        zzooVar.zzf |= 8;
    }

    public static /* synthetic */ void zzD(zzoo zzooVar, String str) {
        str.getClass();
        zzooVar.zzi = str;
    }

    public static /* synthetic */ void zzE(zzoo zzooVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzooVar.zzj = zzpmVar;
        zzooVar.zzf |= 2;
    }

    public static zzon zzc() {
        return (zzon) zzb.zzas();
    }

    public static /* synthetic */ void zzr(zzoo zzooVar, Iterable iterable) {
        zzart zzartVar = zzooVar.zzm;
        if (!zzartVar.zzc()) {
            zzooVar.zzm = zzarm.zzaB(zzartVar);
        }
        zzaps.zzao(iterable, zzooVar.zzm);
    }

    public static /* synthetic */ void zzt(zzoo zzooVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzooVar.zzt = zzpmVar;
        zzooVar.zzf |= 128;
    }

    public static /* synthetic */ void zzu(zzoo zzooVar, String str) {
        str.getClass();
        zzooVar.zzq = str;
    }

    public static /* synthetic */ void zzv(zzoo zzooVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzooVar.zzr = zzpmVar;
        zzooVar.zzf |= 64;
    }

    public static /* synthetic */ void zzw(zzoo zzooVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzooVar.zzo = zzatqVar;
        zzooVar.zzf |= 16;
    }

    public static /* synthetic */ void zzx(zzoo zzooVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzooVar.zzp = zzpmVar;
        zzooVar.zzf |= 32;
    }

    public static /* synthetic */ void zzz(zzoo zzooVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzooVar.zzl = zzpmVar;
        zzooVar.zzf |= 4;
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

    public final zzom zzb() {
        zzom zzomVar;
        int i9 = this.zzs;
        if (i9 == 0) {
            zzomVar = zzom.APPLICATION_SOURCE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzomVar = zzom.SYSTEM_APP_FACTORY_VERSION;
        } else if (i9 == 2) {
            zzomVar = zzom.SYSTEM_APP_UPDATED_VERSION;
        } else if (i9 != 3) {
            zzomVar = i9 != 4 ? null : zzom.CUSTOM;
        } else {
            zzomVar = zzom.INSTALLED_FROM_PLAY_STORE;
        }
        return zzomVar == null ? zzom.UNRECOGNIZED : zzomVar;
    }

    public final zzpm zze() {
        zzpm zzpmVar = this.zzt;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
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
            return new zzoo();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzon(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzoo.class) {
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

    public final zzpm zzg() {
        zzpm zzpmVar = this.zzr;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzh() {
        zzpm zzpmVar = this.zzp;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzi() {
        zzpm zzpmVar = this.zzl;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzj() {
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzk() {
        zzpm zzpmVar = this.zzn;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzl() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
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
