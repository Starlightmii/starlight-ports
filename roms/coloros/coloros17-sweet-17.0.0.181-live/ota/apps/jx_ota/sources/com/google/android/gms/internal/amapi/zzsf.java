package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzsf extends zzarm implements zzass {
    private static final zzsf zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzrl zzh;
    private int zzi;
    private zzrl zzj;
    private zzrl zzl;
    private int zzm;
    private zzrl zzn;
    private zzse zzo;
    private zzrl zzp;
    private zzrl zzr;
    private zzrl zzt;
    private zzrl zzv;
    private String zzg = "";
    private String zzk = "";
    private String zzq = "";
    private zzart zzs = zzarm.zzaA();
    private zzart zzu = zzarm.zzaA();

    static {
        zzsf zzsfVar = new zzsf();
        zzb = zzsfVar;
        zzarm.zzaH(zzsf.class, zzsfVar);
    }

    private zzsf() {
    }

    public static /* synthetic */ void zzB(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzn = zzrlVar;
        zzsfVar.zzf |= 8;
    }

    public static /* synthetic */ void zzC(zzsf zzsfVar, String str) {
        str.getClass();
        zzsfVar.zzg = str;
    }

    public static /* synthetic */ void zzD(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzh = zzrlVar;
        zzsfVar.zzf |= 1;
    }

    public static /* synthetic */ void zzE(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzv = zzrlVar;
        zzsfVar.zzf |= 256;
    }

    public static /* synthetic */ void zzF(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzt = zzrlVar;
        zzsfVar.zzf |= 128;
    }

    public static /* synthetic */ void zzG(zzsf zzsfVar, zzse zzseVar) {
        zzseVar.getClass();
        zzsfVar.zzo = zzseVar;
        zzsfVar.zzf |= 16;
    }

    public static /* synthetic */ void zzH(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzp = zzrlVar;
        zzsfVar.zzf |= 32;
    }

    public static /* synthetic */ void zzI(zzsf zzsfVar, String str) {
        str.getClass();
        zzsfVar.zzq = str;
    }

    public static /* synthetic */ void zzJ(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzr = zzrlVar;
        zzsfVar.zzf |= 64;
    }

    public static zzru zzl() {
        return (zzru) zzb.zzas();
    }

    public static zzsf zzo() {
        return zzb;
    }

    public static /* synthetic */ void zzu(zzsf zzsfVar, zzsb zzsbVar) {
        zzsbVar.getClass();
        zzart zzartVar = zzsfVar.zzu;
        if (!zzartVar.zzc()) {
            zzsfVar.zzu = zzarm.zzaB(zzartVar);
        }
        zzsfVar.zzu.add(zzsbVar);
    }

    public static /* synthetic */ void zzv(zzsf zzsfVar, zzsb zzsbVar) {
        zzsbVar.getClass();
        zzart zzartVar = zzsfVar.zzs;
        if (!zzartVar.zzc()) {
            zzsfVar.zzs = zzarm.zzaB(zzartVar);
        }
        zzsfVar.zzs.add(zzsbVar);
    }

    public static /* synthetic */ void zzx(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzj = zzrlVar;
        zzsfVar.zzf |= 2;
    }

    public static /* synthetic */ void zzy(zzsf zzsfVar, String str) {
        str.getClass();
        zzsfVar.zzk = str;
    }

    public static /* synthetic */ void zzz(zzsf zzsfVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzsfVar.zzl = zzrlVar;
        zzsfVar.zzf |= 4;
    }

    public final boolean zzK() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzL() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzM() {
        return (this.zzf & 8) != 0;
    }

    public final boolean zzN() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzO() {
        return (this.zzf & 256) != 0;
    }

    public final boolean zzP() {
        return (this.zzf & 128) != 0;
    }

    public final boolean zzQ() {
        return (this.zzf & 16) != 0;
    }

    public final boolean zzR() {
        return (this.zzf & 32) != 0;
    }

    public final boolean zzS() {
        return (this.zzf & 64) != 0;
    }

    public final int zza() {
        return this.zzi;
    }

    public final int zzb() {
        return this.zzm;
    }

    public final zzrl zzc() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzd() {
        zzrl zzrlVar = this.zzl;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zze() {
        zzrl zzrlVar = this.zzn;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0010\u0000\u0001\u0001✚\u0010\u0000\u0002\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0006\u0004\u0007ဉ\u0004\bȈ\t\u001b\n\u001b✑ဉ\u0000✒ဉ\u0001✓ဉ\u0002✖ဉ\u0003✗ဉ\u0005✘ဉ\u0006✙ဉ\u0007✚ဉ\b", new Object[]{"zzf", "zzg", "zzi", "zzk", "zzm", "zzo", "zzq", "zzs", zzsb.class, "zzu", zzsb.class, "zzh", "zzj", "zzl", "zzn", "zzp", "zzr", "zzt", "zzv"});
        }
        if (i10 == 3) {
            return new zzsf();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzru(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzsf.class) {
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
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzh() {
        zzrl zzrlVar = this.zzv;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzi() {
        zzrl zzrlVar = this.zzt;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzj() {
        zzrl zzrlVar = this.zzp;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzk() {
        zzrl zzrlVar = this.zzr;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzse zzm() {
        zzse zzseVar = this.zzo;
        return zzseVar == null ? zzse.zzg() : zzseVar;
    }

    public final String zzp() {
        return this.zzk;
    }

    public final String zzq() {
        return this.zzg;
    }

    public final String zzr() {
        return this.zzq;
    }

    public final List zzs() {
        return this.zzu;
    }

    public final List zzt() {
        return this.zzs;
    }
}
