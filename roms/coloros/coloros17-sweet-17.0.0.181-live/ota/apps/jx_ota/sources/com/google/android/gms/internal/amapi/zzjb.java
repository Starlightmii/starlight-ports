package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzjb extends zzarm implements zzass {
    private static final zzjb zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzjb zzjbVar = new zzjb();
        zzb = zzjbVar;
        zzarm.zzaH(zzjb.class, zzjbVar);
    }

    private zzjb() {
    }

    public static zzip zza() {
        return (zzip) zzb.zzas();
    }

    public static /* synthetic */ void zzi(zzjb zzjbVar, zzir zzirVar) {
        zzirVar.getClass();
        zzjbVar.zzg = zzirVar;
        zzjbVar.zzf = 1;
    }

    public static /* synthetic */ void zzj(zzjb zzjbVar, zzit zzitVar) {
        zzitVar.getClass();
        zzjbVar.zzg = zzitVar;
        zzjbVar.zzf = 3;
    }

    public static /* synthetic */ void zzk(zzjb zzjbVar, zziw zziwVar) {
        zziwVar.getClass();
        zzjbVar.zzg = zziwVar;
        zzjbVar.zzf = 5;
    }

    public static /* synthetic */ void zzl(zzjb zzjbVar, zziy zziyVar) {
        zziyVar.getClass();
        zzjbVar.zzg = zziyVar;
        zzjbVar.zzf = 6;
    }

    public static /* synthetic */ void zzm(zzjb zzjbVar, zzja zzjaVar) {
        zzjaVar.getClass();
        zzjbVar.zzg = zzjaVar;
        zzjbVar.zzf = 4;
    }

    public final zzir zzb() {
        return this.zzf == 1 ? (zzir) this.zzg : zzir.zzc();
    }

    public final zzit zzc() {
        return this.zzf == 3 ? (zzit) this.zzg : zzit.zzc();
    }

    public final zziw zzd() {
        return this.zzf == 5 ? (zziw) this.zzg : zziw.zzb();
    }

    public final zziy zze() {
        return this.zzf == 6 ? (zziy) this.zzg : zziy.zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0001\u0000\u0001\u0006\u0005\u0000\u0000\u0000\u0001<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zzg", "zzf", zzir.class, zzit.class, zzja.class, zziw.class, zziy.class});
        }
        if (i10 == 3) {
            return new zzjb();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzip(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzjb.class) {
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

    public final zzja zzg() {
        return this.zzf == 4 ? (zzja) this.zzg : zzja.zzc();
    }

    public final boolean zzn() {
        return this.zzf == 1;
    }

    public final boolean zzo() {
        return this.zzf == 3;
    }

    public final boolean zzp() {
        return this.zzf == 5;
    }

    public final boolean zzq() {
        return this.zzf == 6;
    }

    public final boolean zzr() {
        return this.zzf == 4;
    }

    public final int zzs() {
        int i9 = this.zzf;
        if (i9 == 0) {
            return 6;
        }
        if (i9 == 1) {
            return 1;
        }
        if (i9 == 3) {
            return 2;
        }
        if (i9 == 4) {
            return 3;
        }
        if (i9 != 5) {
            return i9 != 6 ? 0 : 5;
        }
        return 4;
    }
}
