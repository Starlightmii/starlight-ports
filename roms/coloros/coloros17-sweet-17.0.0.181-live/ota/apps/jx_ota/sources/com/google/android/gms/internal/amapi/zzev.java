package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzev extends zzarm implements zzass {
    private static final zzev zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private zzavb zzj;
    private int zzg = 0;
    private String zzi = "";

    static {
        zzev zzevVar = new zzev();
        zzb = zzevVar;
        zzarm.zzaH(zzev.class, zzevVar);
    }

    private zzev() {
    }

    public static zzeo zza() {
        return (zzeo) zzb.zzas();
    }

    public static zzev zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzev zzevVar, String str) {
        str.getClass();
        zzevVar.zzi = str;
    }

    public static /* synthetic */ void zze(zzev zzevVar, zzavb zzavbVar) {
        zzavbVar.getClass();
        zzevVar.zzj = zzavbVar;
        zzevVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzev zzevVar, zzeq zzeqVar) {
        zzeqVar.getClass();
        zzevVar.zzh = zzeqVar;
        zzevVar.zzg = 4;
    }

    public static /* synthetic */ void zzh(zzev zzevVar, zzes zzesVar) {
        zzesVar.getClass();
        zzevVar.zzh = zzesVar;
        zzevVar.zzg = 2;
    }

    public static /* synthetic */ void zzi(zzev zzevVar, zzeu zzeuVar) {
        zzeuVar.getClass();
        zzevVar.zzh = zzeuVar;
        zzevVar.zzg = 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005ဉ\u0000", new Object[]{"zzh", "zzg", "zzf", "zzi", zzes.class, zzeu.class, zzeq.class, "zzj"});
        }
        if (i10 == 3) {
            return new zzev();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzeo(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzev.class) {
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
