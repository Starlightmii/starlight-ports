package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzpc extends zzarm implements zzass {
    private static final zzpc zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzpm zzh;
    private zzpm zzj;
    private zzpm zzl;
    private zzpm zzn;
    private zzpm zzp;
    private zzpm zzr;
    private zzpm zzt;
    private String zzg = "";
    private String zzi = "";
    private String zzk = "";
    private String zzm = "";
    private String zzo = "";
    private String zzq = "";
    private String zzs = "";

    static {
        zzpc zzpcVar = new zzpc();
        zzb = zzpcVar;
        zzarm.zzaH(zzpc.class, zzpcVar);
    }

    private zzpc() {
    }

    public static /* synthetic */ void zzA(zzpc zzpcVar, String str) {
        str.getClass();
        zzpcVar.zzk = str;
    }

    public static /* synthetic */ void zzB(zzpc zzpcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpcVar.zzl = zzpmVar;
        zzpcVar.zzf |= 4;
    }

    public static /* synthetic */ void zzC(zzpc zzpcVar, String str) {
        str.getClass();
        zzpcVar.zzm = str;
    }

    public static /* synthetic */ void zzD(zzpc zzpcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpcVar.zzn = zzpmVar;
        zzpcVar.zzf |= 8;
    }

    public static /* synthetic */ void zzE(zzpc zzpcVar, String str) {
        str.getClass();
        zzpcVar.zzq = str;
    }

    public static /* synthetic */ void zzF(zzpc zzpcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpcVar.zzr = zzpmVar;
        zzpcVar.zzf |= 32;
    }

    public static zzpb zza() {
        return (zzpb) zzb.zzas();
    }

    public static zzpc zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzs(zzpc zzpcVar, String str) {
        str.getClass();
        zzpcVar.zzg = str;
    }

    public static /* synthetic */ void zzt(zzpc zzpcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpcVar.zzh = zzpmVar;
        zzpcVar.zzf |= 1;
    }

    public static /* synthetic */ void zzu(zzpc zzpcVar, String str) {
        str.getClass();
        zzpcVar.zzo = str;
    }

    public static /* synthetic */ void zzv(zzpc zzpcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpcVar.zzp = zzpmVar;
        zzpcVar.zzf |= 16;
    }

    public static /* synthetic */ void zzw(zzpc zzpcVar, String str) {
        str.getClass();
        zzpcVar.zzs = str;
    }

    public static /* synthetic */ void zzx(zzpc zzpcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpcVar.zzt = zzpmVar;
        zzpcVar.zzf |= 64;
    }

    public static /* synthetic */ void zzy(zzpc zzpcVar, String str) {
        str.getClass();
        zzpcVar.zzi = str;
    }

    public static /* synthetic */ void zzz(zzpc zzpcVar, zzpm zzpmVar) {
        zzpmVar.getClass();
        zzpcVar.zzj = zzpmVar;
        zzpcVar.zzf |= 2;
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

    public final zzpm zzd() {
        zzpm zzpmVar = this.zzh;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zze() {
        zzpm zzpmVar = this.zzp;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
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
            return new zzpc();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpb(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzpc.class) {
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
        zzpm zzpmVar = this.zzt;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzh() {
        zzpm zzpmVar = this.zzj;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzi() {
        zzpm zzpmVar = this.zzl;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzj() {
        zzpm zzpmVar = this.zzn;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
    }

    public final zzpm zzk() {
        zzpm zzpmVar = this.zzr;
        return zzpmVar == null ? zzpm.zzc() : zzpmVar;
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
