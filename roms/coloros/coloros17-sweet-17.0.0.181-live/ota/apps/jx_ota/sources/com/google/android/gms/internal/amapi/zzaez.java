package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaez extends zzarm implements zzass {
    private static final zzaez zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzaip zzh;

    static {
        zzaez zzaezVar = new zzaez();
        zzb = zzaezVar;
        zzarm.zzaH(zzaez.class, zzaezVar);
    }

    private zzaez() {
    }

    public static zzaex zza() {
        return (zzaex) zzb.zzas();
    }

    public static zzaez zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzaez zzaezVar, String str) {
        str.getClass();
        zzaezVar.zzf |= 1;
        zzaezVar.zzg = str;
    }

    public static /* synthetic */ void zze(zzaez zzaezVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zzaezVar.zzh = zzaipVar;
        zzaezVar.zzf |= 2;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဉ\u0001", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zzaez();
        }
        zzaey zzaeyVar = null;
        if (i10 == 4) {
            return new zzaex(zzaeyVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzaez.class) {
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
