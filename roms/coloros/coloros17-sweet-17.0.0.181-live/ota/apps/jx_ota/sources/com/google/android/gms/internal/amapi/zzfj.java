package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzfj extends zzarm implements zzass {
    private static final zzfj zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzavb zzg;
    private zzart zzh = zzarm.zzaA();

    static {
        zzfj zzfjVar = new zzfj();
        zzb = zzfjVar;
        zzarm.zzaH(zzfj.class, zzfjVar);
    }

    private zzfj() {
    }

    public static zzfi zza() {
        return (zzfi) zzb.zzas();
    }

    public static zzfj zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzfj zzfjVar, zzlw zzlwVar) {
        zzlwVar.getClass();
        zzart zzartVar = zzfjVar.zzh;
        if (!zzartVar.zzc()) {
            zzfjVar.zzh = zzarm.zzaB(zzartVar);
        }
        zzfjVar.zzh.add(zzlwVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzf", "zzg", "zzh", zzlw.class});
        }
        if (i10 == 3) {
            return new zzfj();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzfi(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzfj.class) {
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
