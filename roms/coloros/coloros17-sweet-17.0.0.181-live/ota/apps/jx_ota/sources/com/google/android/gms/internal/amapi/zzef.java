package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzef extends zzarm implements zzass {
    private static final zzef zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private zzap zzj;
    private zzap zzk;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzef zzefVar = new zzef();
        zzb = zzefVar;
        zzarm.zzaH(zzef.class, zzefVar);
    }

    private zzef() {
    }

    public static zzdy zze() {
        return (zzdy) zzb.zzas();
    }

    public static zzef zzk() {
        return zzb;
    }

    public static /* synthetic */ void zzm(zzef zzefVar, zzdu zzduVar) {
        zzduVar.getClass();
        zzefVar.zzh = zzduVar;
        zzefVar.zzg = 3;
    }

    public static /* synthetic */ void zzn(zzef zzefVar, zzdx zzdxVar) {
        zzdxVar.getClass();
        zzefVar.zzh = zzdxVar;
        zzefVar.zzg = 6;
    }

    public static /* synthetic */ void zzo(zzef zzefVar, zzap zzapVar) {
        zzapVar.getClass();
        zzefVar.zzk = zzapVar;
        zzefVar.zzf |= 2;
    }

    public static /* synthetic */ void zzp(zzef zzefVar, zzea zzeaVar) {
        zzeaVar.getClass();
        zzefVar.zzh = zzeaVar;
        zzefVar.zzg = 5;
    }

    public static /* synthetic */ void zzq(zzef zzefVar, zzec zzecVar) {
        zzecVar.getClass();
        zzefVar.zzh = zzecVar;
        zzefVar.zzg = 2;
    }

    public static /* synthetic */ void zzr(zzef zzefVar, zzee zzeeVar) {
        zzeeVar.getClass();
        zzefVar.zzh = zzeeVar;
        zzefVar.zzg = 4;
    }

    public static /* synthetic */ void zzs(zzef zzefVar, String str) {
        str.getClass();
        zzefVar.zzi = str;
    }

    public static /* synthetic */ void zzt(zzef zzefVar, zzap zzapVar) {
        zzapVar.getClass();
        zzefVar.zzj = zzapVar;
        zzefVar.zzf |= 1;
    }

    public final boolean zzA() {
        return (this.zzf & 1) != 0;
    }

    public final int zzB() {
        int i9 = this.zzg;
        if (i9 == 0) {
            return 1;
        }
        if (i9 == 2) {
            return 3;
        }
        if (i9 == 3) {
            return 4;
        }
        if (i9 == 4) {
            return 5;
        }
        if (i9 != 5) {
            return i9 != 6 ? 0 : 7;
        }
        return 6;
    }

    public final zzap zza() {
        zzap zzapVar = this.zzk;
        return zzapVar == null ? zzap.zzc() : zzapVar;
    }

    public final zzap zzb() {
        zzap zzapVar = this.zzj;
        return zzapVar == null ? zzap.zzc() : zzapVar;
    }

    public final zzdu zzc() {
        return this.zzg == 3 ? (zzdu) this.zzh : zzdu.zzd();
    }

    public final zzdx zzd() {
        return this.zzg == 6 ? (zzdx) this.zzh : zzdx.zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007ဉ\u0000\bဉ\u0001", new Object[]{"zzh", "zzg", "zzf", "zzi", zzec.class, zzdu.class, zzee.class, zzea.class, zzdx.class, "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new zzef();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzdy(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzef.class) {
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

    public final zzea zzg() {
        return this.zzg == 5 ? (zzea) this.zzh : zzea.zzc();
    }

    public final zzec zzh() {
        return this.zzg == 2 ? (zzec) this.zzh : zzec.zzc();
    }

    public final zzee zzi() {
        return this.zzg == 4 ? (zzee) this.zzh : zzee.zzc();
    }

    public final String zzl() {
        return this.zzi;
    }

    public final boolean zzu() {
        return this.zzg == 3;
    }

    public final boolean zzv() {
        return this.zzg == 6;
    }

    public final boolean zzw() {
        return (this.zzf & 2) != 0;
    }

    public final boolean zzx() {
        return this.zzg == 5;
    }

    public final boolean zzy() {
        return this.zzg == 2;
    }

    public final boolean zzz() {
        return this.zzg == 4;
    }
}
