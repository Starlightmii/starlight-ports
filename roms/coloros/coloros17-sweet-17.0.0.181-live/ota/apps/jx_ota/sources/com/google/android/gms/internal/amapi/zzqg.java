package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzqg extends zzarm implements zzass {
    private static final zzqg zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzpm zzh;
    private int zzi;
    private zzpm zzj;
    private zzpm zzl;
    private int zzm;
    private zzpm zzn;
    private zzqf zzo;
    private zzpm zzp;
    private zzpm zzr;
    private zzpm zzt;
    private zzpm zzv;
    private String zzg = "";
    private String zzk = "";
    private String zzq = "";
    private zzart zzs = zzarm.zzaA();
    private zzart zzu = zzarm.zzaA();

    static {
        zzqg zzqgVar = new zzqg();
        zzb = zzqgVar;
        zzarm.zzaH(zzqg.class, zzqgVar);
    }

    private zzqg() {
    }

    public static /* synthetic */ void zzB(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzn = zzpmVar;
        zzqgVar.zzf |= 8;
    }

    public static /* synthetic */ void zzC(zzqg zzqgVar, String str) {
        str.getClass();
        zzqgVar.zzg = str;
    }

    public static /* synthetic */ void zzD(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzh = zzpmVar;
        zzqgVar.zzf |= 1;
    }

    public static /* synthetic */ void zzE(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzv = zzpmVar;
        zzqgVar.zzf |= 256;
    }

    public static /* synthetic */ void zzF(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzt = zzpmVar;
        zzqgVar.zzf |= 128;
    }

    public static /* synthetic */ void zzG(zzqg zzqgVar, zzqf zzqfVar) {
        zzqfVar.getClass();
        zzqgVar.zzo = zzqfVar;
        zzqgVar.zzf |= 16;
    }

    public static /* synthetic */ void zzH(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzp = zzpmVar;
        zzqgVar.zzf |= 32;
    }

    public static /* synthetic */ void zzI(zzqg zzqgVar, String str) {
        str.getClass();
        zzqgVar.zzq = str;
    }

    public static /* synthetic */ void zzJ(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzr = zzpmVar;
        zzqgVar.zzf |= 64;
    }

    public static zzpv zzl() {
        return (zzpv) zzb.zzas();
    }

    public static zzqg zzo() {
        return zzb;
    }

    public static /* synthetic */ void zzu(zzqg zzqgVar, zzqc zzqcVar) {
        zzqcVar.getClass();
        zzart zzartVar = zzqgVar.zzu;
        if (!zzartVar.zzc()) {
            zzqgVar.zzu = zzarm.zzaB(zzartVar);
        }
        zzqgVar.zzu.add(zzqcVar);
    }

    public static /* synthetic */ void zzv(zzqg zzqgVar, zzqc zzqcVar) {
        zzqcVar.getClass();
        zzart zzartVar = zzqgVar.zzs;
        if (!zzartVar.zzc()) {
            zzqgVar.zzs = zzarm.zzaB(zzartVar);
        }
        zzqgVar.zzs.add(zzqcVar);
    }

    public static /* synthetic */ void zzx(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzj = zzpmVar;
        zzqgVar.zzf |= 2;
    }

    public static /* synthetic */ void zzy(zzqg zzqgVar, String str) {
        str.getClass();
        zzqgVar.zzk = str;
    }

    public static /* synthetic */ void zzz(zzqg zzqgVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzqgVar.zzl = zzpmVar;
        zzqgVar.zzf |= 4;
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

    public final zzpm zzc() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzd() {
        zzpm zzpmVar = this.zzl;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zze() {
        zzpm zzpmVar = this.zzn;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0010\u0000\u0001\u0001✚\u0010\u0000\u0002\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0006\u0004\u0007ဉ\u0004\bȈ\t\u001b\n\u001b✑ဉ\u0000✒ဉ\u0001✓ဉ\u0002✖ဉ\u0003✗ဉ\u0005✘ဉ\u0006✙ဉ\u0007✚ဉ\b", new Object[]{"zzf", "zzg", "zzi", "zzk", "zzm", "zzo", "zzq", "zzs", zzqc.class, "zzu", zzqc.class, "zzh", "zzj", "zzl", "zzn", "zzp", "zzr", "zzt", "zzv"});
        }
        if (i10 == 3) {
            return new zzqg();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpv(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqg.class) {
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
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzh() {
        zzpm zzpmVar = this.zzv;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzi() {
        zzpm zzpmVar = this.zzt;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzj() {
        zzpm zzpmVar = this.zzp;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzk() {
        zzpm zzpmVar = this.zzr;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzqf zzm() {
        zzqf zzqfVar = this.zzo;
        return zzqfVar == null ? zzqf.zzg() : zzqfVar;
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
