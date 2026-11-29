package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzlh extends zzarm implements zzass {
    private static final zzlh zzb;
    private static volatile zzasy zze;
    private int zzf = 0;
    private Object zzg;

    static {
        zzlh zzlhVar = new zzlh();
        zzb = zzlhVar;
        zzarm.zzaH(zzlh.class, zzlhVar);
    }

    private zzlh() {
    }

    public static zzlg zzg() {
        return (zzlg) zzb.zzas();
    }

    public static zzlh zzi() {
        return zzb;
    }

    public static /* synthetic */ void zzk(zzlh zzlhVar, boolean z10) {
        zzlhVar.zzf = 1;
        zzlhVar.zzg = Boolean.valueOf(z10);
    }

    public static /* synthetic */ void zzl(zzlh zzlhVar, zzlf zzlfVar) {
        zzlfVar.getClass();
        zzlhVar.zzg = zzlfVar;
        zzlhVar.zzf = 7;
    }

    public static /* synthetic */ void zzm(zzlh zzlhVar, double d) {
        zzlhVar.zzf = 6;
        zzlhVar.zzg = Double.valueOf(d);
    }

    public static /* synthetic */ void zzn(zzlh zzlhVar, float f3) {
        zzlhVar.zzf = 5;
        zzlhVar.zzg = Float.valueOf(f3);
    }

    public static /* synthetic */ void zzo(zzlh zzlhVar, int i9) {
        zzlhVar.zzf = 3;
        zzlhVar.zzg = Integer.valueOf(i9);
    }

    public static /* synthetic */ void zzp(zzlh zzlhVar, long j2) {
        zzlhVar.zzf = 4;
        zzlhVar.zzg = Long.valueOf(j2);
    }

    public static /* synthetic */ void zzq(zzlh zzlhVar, String str) {
        str.getClass();
        zzlhVar.zzf = 2;
        zzlhVar.zzg = str;
    }

    public final double zza() {
        if (this.zzf == 6) {
            return ((Double) this.zzg).doubleValue();
        }
        return 0.0d;
    }

    public final float zzb() {
        if (this.zzf == 5) {
            return ((Float) this.zzg).floatValue();
        }
        return 0.0f;
    }

    public final int zzc() {
        if (this.zzf == 3) {
            return ((Integer) this.zzg).intValue();
        }
        return 0;
    }

    public final long zzd() {
        if (this.zzf == 4) {
            return ((Long) this.zzg).longValue();
        }
        return 0L;
    }

    public final zzlf zze() {
        return this.zzf == 7 ? (zzlf) this.zzg : zzlf.zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001:\u0000\u0002Ȼ\u0000\u00037\u0000\u00045\u0000\u00054\u0000\u00063\u0000\u0007<\u0000", new Object[]{"zzg", "zzf", zzlf.class});
        }
        if (i10 == 3) {
            return new zzlh();
        }
        zzll zzllVar = null;
        if (i10 == 4) {
            return new zzlg(zzllVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzlh.class) {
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

    public final String zzj() {
        return this.zzf == 2 ? (String) this.zzg : "";
    }

    public final boolean zzr() {
        if (this.zzf == 1) {
            return ((Boolean) this.zzg).booleanValue();
        }
        return false;
    }

    public final boolean zzs() {
        return this.zzf == 1;
    }

    public final boolean zzt() {
        return this.zzf == 7;
    }

    public final boolean zzu() {
        return this.zzf == 6;
    }

    public final boolean zzv() {
        return this.zzf == 5;
    }

    public final boolean zzw() {
        return this.zzf == 3;
    }

    public final boolean zzx() {
        return this.zzf == 4;
    }

    public final boolean zzy() {
        return this.zzf == 2;
    }

    public final int zzz() {
        switch (this.zzf) {
            case 0:
                return 8;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            default:
                return 0;
        }
    }
}
