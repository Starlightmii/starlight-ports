package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzub extends zzarm implements zzass {
    private static final zzub zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzavb zzh;

    static {
        zzub zzubVar = new zzub();
        zzb = zzubVar;
        zzarm.zzaH(zzub.class, zzubVar);
    }

    private zzub() {
    }

    public static zzua zza() {
        return (zzua) zzb.zzas();
    }

    public static zzub zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzub zzubVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzubVar.zzh = zzavbVar;
        zzubVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzub zzubVar, String str) {
        str.getClass();
        zzubVar.zzg = str;
    }

    public final String zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zzub();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zzua(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzub.class) {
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
