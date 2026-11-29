package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzes extends zzarm implements zzass {
    private static final zzes zzb;
    private static volatile zzasy zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zzes zzesVar = new zzes();
        zzb = zzesVar;
        zzarm.zzaH(zzes.class, zzesVar);
    }

    private zzes() {
    }

    public static zzer zza() {
        return (zzer) zzb.zzas();
    }

    public static /* synthetic */ void zzc(zzes zzesVar, String str) {
        str.getClass();
        zzesVar.zzf = str;
    }

    public static /* synthetic */ void zzd(zzes zzesVar, String str) {
        str.getClass();
        zzesVar.zzg = str;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzes();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzer(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzes.class) {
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
