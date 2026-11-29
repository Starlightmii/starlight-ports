package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzco extends zzarm implements zzass {
    private static final zzco zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzlf zzg;

    static {
        zzco zzcoVar = new zzco();
        zzb = zzcoVar;
        zzarm.zzaH(zzco.class, zzcoVar);
    }

    private zzco() {
    }

    public static zzcn zza() {
        return (zzcn) zzb.zzas();
    }

    public static zzco zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzco zzcoVar, zzlf zzlfVar) {
        zzlfVar.getClass();
        zzcoVar.zzg = zzlfVar;
        zzcoVar.zzf |= 1;
    }

    public final zzlf zzd() {
        zzlf zzlfVar = this.zzg;
        return zzlfVar == null ? zzlf.zzc() : zzlfVar;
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
            return new zzco();
        }
        zzcw zzcwVar = null;
        if (i10 == 4) {
            return new zzcn(zzcwVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzco.class) {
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

    public final boolean zzg() {
        return (this.zzf & 1) != 0;
    }
}
