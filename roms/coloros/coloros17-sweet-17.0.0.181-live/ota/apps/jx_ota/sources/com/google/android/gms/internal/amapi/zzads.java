package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzads extends zzarm implements zzass {
    private static final zzads zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;
    private int zzh;

    static {
        zzads zzadsVar = new zzads();
        zzb = zzadsVar;
        zzarm.zzaH(zzads.class, zzadsVar);
    }

    private zzads() {
    }

    public static zzadn zzb() {
        return (zzadn) zzb.zzas();
    }

    public static zzads zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzh(zzads zzadsVar, zzadm zzadmVar) {
        zzadmVar.getClass();
        zzadsVar.zzg = zzadmVar;
        zzadsVar.zzf = 4;
    }

    public static /* synthetic */ void zzi(zzads zzadsVar, zzadp zzadpVar) {
        zzadpVar.getClass();
        zzadsVar.zzg = zzadpVar;
        zzadsVar.zzf = 2;
    }

    public static /* synthetic */ void zzj(zzads zzadsVar, zzadr zzadrVar) {
        zzadrVar.getClass();
        zzadsVar.zzg = zzadrVar;
        zzadsVar.zzf = 3;
    }

    public final zzadm zza() {
        return this.zzf == 4 ? (zzadm) this.zzg : zzadm.zzd();
    }

    public final zzadp zzc() {
        return this.zzf == 2 ? (zzadp) this.zzg : zzadp.zzd();
    }

    public final zzadr zzd() {
        return this.zzf == 3 ? (zzadr) this.zzg : zzadr.zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzg", "zzf", "zzh", zzadp.class, zzadr.class, zzadm.class});
        }
        if (i10 == 3) {
            return new zzads();
        }
        zzadx zzadxVar = null;
        if (i10 == 4) {
            return new zzadn(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzads.class) {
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

    public final int zzk() {
        int i9 = this.zzf;
        if (i9 == 0) {
            return 4;
        }
        if (i9 == 2) {
            return 1;
        }
        if (i9 != 3) {
            return i9 != 4 ? 0 : 3;
        }
        return 2;
    }
}
