package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaiu extends zzarm implements zzass {
    private static final zzaiu zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzadw zzg;

    static {
        zzaiu zzaiuVar = new zzaiu();
        zzb = zzaiuVar;
        zzarm.zzaH(zzaiu.class, zzaiuVar);
    }

    private zzaiu() {
    }

    public static zzais zzb() {
        return (zzais) zzb.zzas();
    }

    public static zzaiu zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzaiu zzaiuVar, zzadw zzadwVar) {
        zzadwVar.getClass();
        zzaiuVar.zzg = zzadwVar;
        zzaiuVar.zzf |= 1;
    }

    public final zzadw zza() {
        zzadw zzadwVar = this.zzg;
        return zzadwVar == null ? zzadw.zzc() : zzadwVar;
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
            return new zzaiu();
        }
        zzait zzaitVar = null;
        if (i10 == 4) {
            return new zzais(zzaitVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaiu.class) {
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
