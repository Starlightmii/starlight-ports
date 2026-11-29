package com.google.android.gms.internal.amapi;

import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class zzot extends zzarm implements zzass {
    private static final zzot zzb;
    private static volatile zzasy zze;
    private zzpm zzB;
    private int zzf;
    private zzqg zzg;
    private zzpm zzh;
    private zzpc zzi;
    private zzpm zzj;
    private zzpm zzl;
    private zzpu zzm;
    private zzpm zzn;
    private zzoy zzo;
    private zzpm zzp;
    private int zzq;
    private zzpm zzr;
    private int zzs;
    private zzpm zzt;
    private zzpm zzv;
    private int zzw;
    private zzpm zzx;
    private zzpe zzy;
    private zzpm zzz;
    private zzart zzk = zzarm.zzaA();
    private String zzu = "";
    private String zzA = "";

    static {
        zzot zzotVar = new zzot();
        zzb = zzotVar;
        zzarm.zzaH(zzot.class, zzotVar);
    }

    private zzot() {
    }

    public static /* synthetic */ void zzA(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzl = zzpmVar;
        zzotVar.zzf |= 16;
    }

    public static /* synthetic */ void zzB(zzot zzotVar, zzoy zzoyVar) {
        zzoyVar.getClass();
        zzotVar.zzo = zzoyVar;
        zzotVar.zzf |= 128;
    }

    public static /* synthetic */ void zzC(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzp = zzpmVar;
        zzotVar.zzf |= 256;
    }

    public static /* synthetic */ void zzD(zzot zzotVar, zzpc zzpcVar) {
        zzpcVar.getClass();
        zzotVar.zzi = zzpcVar;
        zzotVar.zzf |= 4;
    }

    public static /* synthetic */ void zzE(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzj = zzpmVar;
        zzotVar.zzf |= 8;
    }

    public static /* synthetic */ void zzF(zzot zzotVar, String str) {
        str.getClass();
        zzotVar.zzu = str;
    }

    public static /* synthetic */ void zzG(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzv = zzpmVar;
        zzotVar.zzf |= 2048;
    }

    public static /* synthetic */ void zzI(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzt = zzpmVar;
        zzotVar.zzf |= Segment.SHARE_MINIMUM;
    }

    public static /* synthetic */ void zzJ(zzot zzotVar, zzpe zzpeVar) {
        zzpeVar.getClass();
        zzotVar.zzy = zzpeVar;
        zzotVar.zzf |= Segment.SIZE;
    }

    public static /* synthetic */ void zzK(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzz = zzpmVar;
        zzotVar.zzf |= 16384;
    }

    public static /* synthetic */ void zzL(zzot zzotVar, zzpu zzpuVar) {
        zzpuVar.getClass();
        zzotVar.zzm = zzpuVar;
        zzotVar.zzf |= 32;
    }

    public static /* synthetic */ void zzM(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzn = zzpmVar;
        zzotVar.zzf |= 64;
    }

    public static /* synthetic */ void zzO(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzr = zzpmVar;
        zzotVar.zzf |= 512;
    }

    public static /* synthetic */ void zzP(zzot zzotVar, zzqg zzqgVar) {
        zzqgVar.getClass();
        zzotVar.zzg = zzqgVar;
        zzotVar.zzf |= 1;
    }

    public static /* synthetic */ void zzQ(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzh = zzpmVar;
        zzotVar.zzf |= 2;
    }

    public static /* synthetic */ void zzR(zzot zzotVar, String str) {
        str.getClass();
        zzotVar.zzA = str;
    }

    public static /* synthetic */ void zzS(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzB = zzpmVar;
        zzotVar.zzf |= 32768;
    }

    public static /* synthetic */ void zzU(zzot zzotVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzotVar.zzx = zzpmVar;
        zzotVar.zzf |= 4096;
    }

    public static zzop zza() {
        return (zzop) zzb.zzas();
    }

    public static /* synthetic */ void zzz(zzot zzotVar, zzoo zzooVar) {
        zzooVar.getClass();
        zzart zzartVar = zzotVar.zzk;
        if (!zzartVar.zzc()) {
            zzotVar.zzk = zzarm.zzaB(zzartVar);
        }
        zzotVar.zzk.add(zzooVar);
    }

    public final boolean zzV() {
        return (this.zzf & 16) != 0;
    }

    public final boolean zzW() {
        return (this.zzf & 128) != 0;
    }

    public final boolean zzX() {
        return (this.zzf & 256) != 0;
    }

    public final boolean zzY() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzZ() {
        return (this.zzf & 8) != 0;
    }

    public final boolean zzaa() {
        return (this.zzf & 2048) != 0;
    }

    public final boolean zzab() {
        return (this.zzf & Segment.SHARE_MINIMUM) != 0;
    }

    public final boolean zzac() {
        return (this.zzf & Segment.SIZE) != 0;
    }

    public final boolean zzad() {
        return (this.zzf & 16384) != 0;
    }

    public final boolean zzae() {
        return (this.zzf & 32) != 0;
    }

    public final boolean zzaf() {
        return (this.zzf & 64) != 0;
    }

    public final boolean zzag() {
        return (this.zzf & 512) != 0;
    }

    public final boolean zzah() {
        return (this.zzf & 1) != 0;
    }

    public final boolean zzai() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzaj() {
        return (this.zzf & 32768) != 0;
    }

    public final boolean zzak() {
        return (this.zzf & 4096) != 0;
    }

    public final zzoq zzb() {
        zzoq zzoqVar;
        int i9 = this.zzs;
        if (i9 == 0) {
            zzoqVar = zzoq.MANAGEMENT_MODE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzoqVar = zzoq.DEVICE_OWNER;
        } else if (i9 != 2) {
            zzoqVar = i9 != 3 ? null : zzoq.UNMANAGED;
        } else {
            zzoqVar = zzoq.PROFILE_OWNER;
        }
        return zzoqVar == null ? zzoq.UNRECOGNIZED : zzoqVar;
    }

    public final zzor zzc() {
        zzor zzorVar;
        int i9 = this.zzq;
        if (i9 == 0) {
            zzorVar = zzor.OWNERSHIP_UNSPECIFIED;
        } else if (i9 != 1) {
            zzorVar = i9 != 2 ? null : zzor.PERSONALLY_OWNED;
        } else {
            zzorVar = zzor.COMPANY_OWNED;
        }
        return zzorVar == null ? zzor.UNRECOGNIZED : zzorVar;
    }

    public final zzos zzd() {
        zzos zzosVar;
        int i9 = this.zzw;
        if (i9 == 0) {
            zzosVar = zzos.WORK_PROFILE_STATE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzosVar = i9 != 2 ? null : zzos.WORK_PROFILE_NOT_PRESENT;
        } else {
            zzosVar = zzos.WORK_PROFILE_PRESENT;
        }
        return zzosVar == null ? zzos.UNRECOGNIZED : zzosVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0016\u0000\u0001\u0001✜\u0016\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0002\u0003\u001b\u0004ဉ\u0005\u0005ဉ\u0007\u0006\f\u0007\f\bȈ\t\f\u000bဉ\r\fȈ✑ဉ\u0001✒ဉ\u0003✓ဉ\u0004✔ဉ\u0006✕ဉ\b✖ဉ\t✗ဉ\n✘ဉ\u000b✙ဉ\f✛ဉ\u000e✜ဉ\u000f", new Object[]{"zzf", "zzg", "zzi", "zzk", zzoo.class, "zzm", "zzo", "zzq", "zzs", "zzu", "zzw", "zzy", "zzA", "zzh", "zzj", "zzl", "zzn", "zzp", "zzr", "zzt", "zzv", "zzx", "zzz", "zzB"});
        }
        if (i10 == 3) {
            return new zzot();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzop(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzot.class) {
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

    public final zzoy zzg() {
        zzoy zzoyVar = this.zzo;
        return zzoyVar == null ? zzoy.zzg() : zzoyVar;
    }

    public final zzpc zzh() {
        zzpc zzpcVar = this.zzi;
        return zzpcVar == null ? zzpc.zzc() : zzpcVar;
    }

    public final zzpe zzi() {
        zzpe zzpeVar = this.zzy;
        return zzpeVar == null ? zzpe.zzc() : zzpeVar;
    }

    public final zzpm zzj() {
        zzpm zzpmVar = this.zzl;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzk() {
        zzpm zzpmVar = this.zzp;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzl() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzm() {
        zzpm zzpmVar = this.zzv;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzn() {
        zzpm zzpmVar = this.zzt;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzo() {
        zzpm zzpmVar = this.zzz;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzp() {
        zzpm zzpmVar = this.zzn;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzq() {
        zzpm zzpmVar = this.zzr;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzr() {
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzs() {
        zzpm zzpmVar = this.zzB;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzt() {
        zzpm zzpmVar = this.zzx;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpu zzu() {
        zzpu zzpuVar = this.zzm;
        return zzpuVar == null ? zzpu.zzd() : zzpuVar;
    }

    public final zzqg zzv() {
        zzqg zzqgVar = this.zzg;
        return zzqgVar == null ? zzqg.zzo() : zzqgVar;
    }

    public final String zzw() {
        return this.zzu;
    }

    public final String zzx() {
        return this.zzA;
    }

    public final List zzy() {
        return this.zzk;
    }
}
