package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzkn extends zzarm implements zzass {
    private static final zzkn zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zziw zzg;

    static {
        zzkn zzknVar = new zzkn();
        zzb = zzknVar;
        zzarm.zzaH(zzkn.class, zzknVar);
    }

    private zzkn() {
    }

    public static zzkm zzb() {
        return (zzkm) zzb.zzas();
    }

    public static zzkn zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzkn zzknVar, zziw zziwVar) {
        zziwVar.getClass();
        zzknVar.zzg = zziwVar;
        zzknVar.zzf |= 1;
    }

    public final zziw zza() {
        zziw zziwVar = this.zzg;
        return zziwVar == null ? zziw.zzb() : zziwVar;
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
            return new zzkn();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzkm(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzkn.class) {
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
