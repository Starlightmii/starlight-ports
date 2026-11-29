package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzjy extends zzarm implements zzass {
    private static final zzjy zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzie zzg;

    static {
        zzjy zzjyVar = new zzjy();
        zzb = zzjyVar;
        zzarm.zzaH(zzjy.class, zzjyVar);
    }

    private zzjy() {
    }

    public static zzjx zzb() {
        return (zzjx) zzb.zzas();
    }

    public static zzjy zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzjy zzjyVar, zzie zzieVar) {
        zzieVar.getClass();
        zzjyVar.zzg = zzieVar;
        zzjyVar.zzf |= 1;
    }

    public final zzie zza() {
        zzie zzieVar = this.zzg;
        return zzieVar == null ? zzie.zzb() : zzieVar;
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
            return new zzjy();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzjx(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzjy.class) {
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
