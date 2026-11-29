package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzrb extends zzarm implements zzass {
    private static final zzrb zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzrl zzh;
    private zzrl zzj;
    private zzrl zzl;
    private zzrl zzn;
    private zzrl zzp;
    private zzrl zzr;
    private zzrl zzt;
    private String zzg = "";
    private String zzi = "";
    private String zzk = "";
    private String zzm = "";
    private String zzo = "";
    private String zzq = "";
    private String zzs = "";

    static {
        zzrb zzrbVar = new zzrb();
        zzb = zzrbVar;
        zzarm.zzaH(zzrb.class, zzrbVar);
    }

    private zzrb() {
    }

    public static /* synthetic */ void zzA(zzrb zzrbVar, String str) {
        str.getClass();
        zzrbVar.zzk = str;
    }

    public static /* synthetic */ void zzB(zzrb zzrbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrbVar.zzl = zzrlVar;
        zzrbVar.zzf |= 4;
    }

    public static /* synthetic */ void zzC(zzrb zzrbVar, String str) {
        str.getClass();
        zzrbVar.zzm = str;
    }

    public static /* synthetic */ void zzD(zzrb zzrbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrbVar.zzn = zzrlVar;
        zzrbVar.zzf |= 8;
    }

    public static /* synthetic */ void zzE(zzrb zzrbVar, String str) {
        str.getClass();
        zzrbVar.zzq = str;
    }

    public static /* synthetic */ void zzF(zzrb zzrbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrbVar.zzr = zzrlVar;
        zzrbVar.zzf |= 32;
    }

    public static zzra zza() {
        return (zzra) zzb.zzas();
    }

    public static zzrb zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzs(zzrb zzrbVar, String str) {
        str.getClass();
        zzrbVar.zzg = str;
    }

    public static /* synthetic */ void zzt(zzrb zzrbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrbVar.zzh = zzrlVar;
        zzrbVar.zzf |= 1;
    }

    public static /* synthetic */ void zzu(zzrb zzrbVar, String str) {
        str.getClass();
        zzrbVar.zzo = str;
    }

    public static /* synthetic */ void zzv(zzrb zzrbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrbVar.zzp = zzrlVar;
        zzrbVar.zzf |= 16;
    }

    public static /* synthetic */ void zzw(zzrb zzrbVar, String str) {
        str.getClass();
        zzrbVar.zzs = str;
    }

    public static /* synthetic */ void zzx(zzrb zzrbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrbVar.zzt = zzrlVar;
        zzrbVar.zzf |= 64;
    }

    public static /* synthetic */ void zzy(zzrb zzrbVar, String str) {
        str.getClass();
        zzrbVar.zzi = str;
    }

    public static /* synthetic */ void zzz(zzrb zzrbVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzrbVar.zzj = zzrlVar;
        zzrbVar.zzf |= 2;
    }

    public final boolean zzG() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzH() {
        return (this.zzf & 16) != 0;
    }

    public final boolean zzI() {
        return (this.zzf & 64) != 0;
    }

    public final boolean zzJ() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzK() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzL() {
        return (this.zzf & 8) != 0;
    }

    public final boolean zzM() {
        return (this.zzf & 32) != 0;
    }

    public final zzrl zzd() {
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zze() {
        zzrl zzrlVar = this.zzp;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u000e\u0000\u0001\u0001✗\u000e\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ✑ဉ\u0000✒ဉ\u0001✓ဉ\u0002✔ဉ\u0003✕ဉ\u0004✖ဉ\u0005✗ဉ\u0006", new Object[]{"zzf", "zzg", "zzi", "zzk", "zzm", "zzo", "zzq", "zzs", "zzh", "zzj", "zzl", "zzn", "zzp", "zzr", "zzt"});
        }
        if (i10 == 3) {
            return new zzrb();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzra(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzrb.class) {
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
        zzrl zzrlVar = this.zzt;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzh() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzi() {
        zzrl zzrlVar = this.zzl;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzj() {
        zzrl zzrlVar = this.zzn;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzk() {
        zzrl zzrlVar = this.zzr;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final String zzl() {
        return this.zzg;
    }

    public final String zzm() {
        return this.zzo;
    }

    public final String zzn() {
        return this.zzs;
    }

    public final String zzo() {
        return this.zzi;
    }

    public final String zzp() {
        return this.zzk;
    }

    public final String zzq() {
        return this.zzm;
    }

    public final String zzr() {
        return this.zzq;
    }
}
