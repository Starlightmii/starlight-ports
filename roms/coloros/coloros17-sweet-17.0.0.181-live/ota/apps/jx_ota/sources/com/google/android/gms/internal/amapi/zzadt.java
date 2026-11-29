package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzadt extends zzarm implements zzass {
    private static final zzadt zzb;
    private static volatile zzasy zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private zzatq zzj;
    private long zzk;
    private zzacj zzm;
    private zzads zzn;
    private String zzg = "";
    private String zzl = "";

    static {
        zzadt zzadtVar = new zzadt();
        zzb = zzadtVar;
        zzarm.zzaH(zzadt.class, zzadtVar);
    }

    private zzadt() {
    }

    public static zzadk zzd() {
        return (zzadk) zzb.zzas();
    }

    public static zzadt zzh() {
        return zzb;
    }

    public static /* synthetic */ void zzm(zzadt zzadtVar, zzacj zzacjVar) {
        zzacjVar.getClass();
        zzadtVar.zzm = zzacjVar;
        zzadtVar.zzf |= 2;
    }

    public static /* synthetic */ void zzn(zzadt zzadtVar, String str) {
        str.getClass();
        zzadtVar.zzg = str;
    }

    public static /* synthetic */ void zzo(zzadt zzadtVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zzadtVar.zzj = zzatqVar;
        zzadtVar.zzf |= 1;
    }

    public static /* synthetic */ void zzp(zzadt zzadtVar, String str) {
        str.getClass();
        zzadtVar.zzl = str;
    }

    public static /* synthetic */ void zzr(zzadt zzadtVar, zzads zzadsVar) {
        zzadsVar.getClass();
        zzadtVar.zzn = zzadsVar;
        zzadtVar.zzf |= 4;
    }

    public final int zza() {
        return this.zzi;
    }

    public final long zzb() {
        return this.zzk;
    }

    public final zzacj zzc() {
        zzacj zzacjVar = this.zzm;
        return zzacjVar == null ? zzacj.zzc() : zzacjVar;
    }

    public final zzads zze() {
        zzads zzadsVar = this.zzn;
        return zzadsVar == null ? zzads.zzg() : zzadsVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u0004\u0004ဉ\u0000\u0005\u0002\u0006Ȉ\u0007ဉ\u0001\bဉ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i10 == 3) {
            return new zzadt();
        }
        zzadx zzadxVar = null;
        if (i10 == 4) {
            return new zzadk(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzadt.class) {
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

    public final zzatq zzi() {
        zzatq zzatqVar = this.zzj;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final String zzj() {
        return this.zzg;
    }

    public final String zzk() {
        return this.zzl;
    }

    public final boolean zzs() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzt() {
        return (this.zzf & 4) != 0;
    }

    public final int zzu() {
        int i9 = this.zzh;
        int i10 = 2;
        if (i9 != 0) {
            if (i9 != 1) {
                i10 = i9 != 2 ? 0 : 4;
            } else {
                i10 = 3;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }
}
