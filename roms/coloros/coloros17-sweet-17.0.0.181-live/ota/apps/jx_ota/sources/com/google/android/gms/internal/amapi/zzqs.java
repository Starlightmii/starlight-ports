package com.google.android.gms.internal.amapi;

import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class zzqs extends zzarm implements zzass {
    private static final zzqs zzb;
    private static volatile zzasy zze;
    private zzrl zzB;
    private int zzf;
    private zzsf zzg;
    private zzrl zzh;
    private zzrb zzi;
    private zzrl zzj;
    private zzrl zzl;
    private zzrt zzm;
    private zzrl zzn;
    private zzqx zzo;
    private zzrl zzp;
    private int zzq;
    private zzrl zzr;
    private int zzs;
    private zzrl zzt;
    private zzrl zzv;
    private int zzw;
    private zzrl zzx;
    private zzrd zzy;
    private zzrl zzz;
    private zzart zzk = zzarm.zzaA();
    private String zzu = "";
    private String zzA = "";

    static {
        zzqs zzqsVar = new zzqs();
        zzb = zzqsVar;
        zzarm.zzaH(zzqs.class, zzqsVar);
    }

    private zzqs() {
    }

    public static /* synthetic */ void zzA(zzqs zzqsVar, zzqn zzqnVar) {
        zzqnVar.getClass();
        zzart zzartVar = zzqsVar.zzk;
        if (!zzartVar.zzc()) {
            zzqsVar.zzk = zzarm.zzaB(zzartVar);
        }
        zzqsVar.zzk.add(zzqnVar);
    }

    public static /* synthetic */ void zzB(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzl = zzrlVar;
        zzqsVar.zzf |= 16;
    }

    public static /* synthetic */ void zzC(zzqs zzqsVar, zzqx zzqxVar) {
        zzqxVar.getClass();
        zzqsVar.zzo = zzqxVar;
        zzqsVar.zzf |= 128;
    }

    public static /* synthetic */ void zzD(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzp = zzrlVar;
        zzqsVar.zzf |= 256;
    }

    public static /* synthetic */ void zzE(zzqs zzqsVar, zzrb zzrbVar) {
        zzrbVar.getClass();
        zzqsVar.zzi = zzrbVar;
        zzqsVar.zzf |= 4;
    }

    public static /* synthetic */ void zzF(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzj = zzrlVar;
        zzqsVar.zzf |= 8;
    }

    public static /* synthetic */ void zzG(zzqs zzqsVar, String str) {
        str.getClass();
        zzqsVar.zzu = str;
    }

    public static /* synthetic */ void zzH(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzv = zzrlVar;
        zzqsVar.zzf |= 2048;
    }

    public static /* synthetic */ void zzJ(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzt = zzrlVar;
        zzqsVar.zzf |= Segment.SHARE_MINIMUM;
    }

    public static /* synthetic */ void zzK(zzqs zzqsVar, zzrd zzrdVar) {
        zzrdVar.getClass();
        zzqsVar.zzy = zzrdVar;
        zzqsVar.zzf |= Segment.SIZE;
    }

    public static /* synthetic */ void zzL(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzz = zzrlVar;
        zzqsVar.zzf |= 16384;
    }

    public static /* synthetic */ void zzM(zzqs zzqsVar, zzrt zzrtVar) {
        zzrtVar.getClass();
        zzqsVar.zzm = zzrtVar;
        zzqsVar.zzf |= 32;
    }

    public static /* synthetic */ void zzN(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzn = zzrlVar;
        zzqsVar.zzf |= 64;
    }

    public static /* synthetic */ void zzP(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzr = zzrlVar;
        zzqsVar.zzf |= 512;
    }

    public static /* synthetic */ void zzQ(zzqs zzqsVar, zzsf zzsfVar) {
        zzsfVar.getClass();
        zzqsVar.zzg = zzsfVar;
        zzqsVar.zzf |= 1;
    }

    public static /* synthetic */ void zzR(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzh = zzrlVar;
        zzqsVar.zzf |= 2;
    }

    public static /* synthetic */ void zzS(zzqs zzqsVar, String str) {
        str.getClass();
        zzqsVar.zzA = str;
    }

    public static /* synthetic */ void zzT(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzB = zzrlVar;
        zzqsVar.zzf |= 32768;
    }

    public static /* synthetic */ void zzV(zzqs zzqsVar, zzrl zzrlVar) {
        zzrlVar.getClass();
        zzqsVar.zzx = zzrlVar;
        zzqsVar.zzf |= 4096;
    }

    public static zzqo zza() {
        return (zzqo) zzb.zzas();
    }

    public static zzqs zzg() {
        return zzb;
    }

    public final boolean zzW() {
        return (this.zzf & 16) != 0;
    }

    public final boolean zzX() {
        return (this.zzf & 128) != 0;
    }

    public final boolean zzY() {
        return (this.zzf & 256) != 0;
    }

    public final boolean zzZ() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzaa() {
        return (this.zzf & 8) != 0;
    }

    public final boolean zzab() {
        return (this.zzf & 2048) != 0;
    }

    public final boolean zzac() {
        return (this.zzf & Segment.SHARE_MINIMUM) != 0;
    }

    public final boolean zzad() {
        return (this.zzf & Segment.SIZE) != 0;
    }

    public final boolean zzae() {
        return (this.zzf & 16384) != 0;
    }

    public final boolean zzaf() {
        return (this.zzf & 32) != 0;
    }

    public final boolean zzag() {
        return (this.zzf & 64) != 0;
    }

    public final boolean zzah() {
        return (this.zzf & 512) != 0;
    }

    public final boolean zzai() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzaj() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzak() {
        return (this.zzf & 32768) != 0;
    }

    public final boolean zzal() {
        return (this.zzf & 4096) != 0;
    }

    public final zzqp zzb() {
        zzqp zzqpVar;
        int i9 = this.zzs;
        if (i9 == 0) {
            zzqpVar = zzqp.MANAGEMENT_MODE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzqpVar = zzqp.DEVICE_OWNER;
        } else if (i9 != 2) {
            zzqpVar = i9 != 3 ? null : zzqp.UNMANAGED;
        } else {
            zzqpVar = zzqp.PROFILE_OWNER;
        }
        return zzqpVar == null ? zzqp.UNRECOGNIZED : zzqpVar;
    }

    public final zzqq zzc() {
        zzqq zzqqVar;
        int i9 = this.zzq;
        if (i9 == 0) {
            zzqqVar = zzqq.OWNERSHIP_UNSPECIFIED;
        } else if (i9 != 1) {
            zzqqVar = i9 != 2 ? null : zzqq.PERSONALLY_OWNED;
        } else {
            zzqqVar = zzqq.COMPANY_OWNED;
        }
        return zzqqVar == null ? zzqq.UNRECOGNIZED : zzqqVar;
    }

    public final zzqr zzd() {
        zzqr zzqrVar;
        int i9 = this.zzw;
        if (i9 == 0) {
            zzqrVar = zzqr.WORK_PROFILE_STATE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzqrVar = i9 != 2 ? null : zzqr.WORK_PROFILE_NOT_PRESENT;
        } else {
            zzqrVar = zzqr.WORK_PROFILE_PRESENT;
        }
        return zzqrVar == null ? zzqr.UNRECOGNIZED : zzqrVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0016\u0000\u0001\u0001✜\u0016\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0002\u0003\u001b\u0004ဉ\u0005\u0005ဉ\u0007\u0006\f\u0007\f\bȈ\t\f\u000bဉ\r\fȈ✑ဉ\u0001✒ဉ\u0003✓ဉ\u0004✔ဉ\u0006✕ဉ\b✖ဉ\t✗ဉ\n✘ဉ\u000b✙ဉ\f✛ဉ\u000e✜ဉ\u000f", new Object[]{"zzf", "zzg", "zzi", "zzk", zzqn.class, "zzm", "zzo", "zzq", "zzs", "zzu", "zzw", "zzy", "zzA", "zzh", "zzj", "zzl", "zzn", "zzp", "zzr", "zzt", "zzv", "zzx", "zzz", "zzB"});
        }
        if (i10 == 3) {
            return new zzqs();
        }
        zzsg zzsgVar = null;
        if (i10 == 4) {
            return new zzqo(zzsgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzqs.class) {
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

    public final zzqx zzh() {
        zzqx zzqxVar = this.zzo;
        return zzqxVar == null ? zzqx.zzg() : zzqxVar;
    }

    public final zzrb zzi() {
        zzrb zzrbVar = this.zzi;
        return zzrbVar == null ? zzrb.zzc() : zzrbVar;
    }

    public final zzrd zzj() {
        zzrd zzrdVar = this.zzy;
        return zzrdVar == null ? zzrd.zzc() : zzrdVar;
    }

    public final zzrl zzk() {
        zzrl zzrlVar = this.zzl;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzl() {
        zzrl zzrlVar = this.zzp;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzm() {
        zzrl zzrlVar = this.zzj;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzn() {
        zzrl zzrlVar = this.zzv;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzo() {
        zzrl zzrlVar = this.zzt;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzp() {
        zzrl zzrlVar = this.zzz;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzq() {
        zzrl zzrlVar = this.zzn;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzr() {
        zzrl zzrlVar = this.zzr;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzs() {
        zzrl zzrlVar = this.zzh;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzt() {
        zzrl zzrlVar = this.zzB;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrl zzu() {
        zzrl zzrlVar = this.zzx;
        return zzrlVar == null ? zzrl.zzc() : zzrlVar;
    }

    public final zzrt zzv() {
        zzrt zzrtVar = this.zzm;
        return zzrtVar == null ? zzrt.zzd() : zzrtVar;
    }

    public final zzsf zzw() {
        zzsf zzsfVar = this.zzg;
        return zzsfVar == null ? zzsf.zzo() : zzsfVar;
    }

    public final String zzx() {
        return this.zzu;
    }

    public final String zzy() {
        return this.zzA;
    }

    public final List zzz() {
        return this.zzk;
    }
}
