package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzkr extends zzarm implements zzass {
    private static final zzkr zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzja zzg;

    static {
        zzkr zzkrVar = new zzkr();
        zzb = zzkrVar;
        zzarm.zzaH(zzkr.class, zzkrVar);
    }

    private zzkr() {
    }

    public static zzkq zzb() {
        return (zzkq) zzb.zzas();
    }

    public static zzkr zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzkr zzkrVar, zzja zzjaVar) {
        zzjaVar.getClass();
        zzkrVar.zzg = zzjaVar;
        zzkrVar.zzf |= 1;
    }

    public final zzja zza() {
        zzja zzjaVar = this.zzg;
        return zzjaVar == null ? zzja.zzc() : zzjaVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzkr();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzkq(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzkr.class) {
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
}
