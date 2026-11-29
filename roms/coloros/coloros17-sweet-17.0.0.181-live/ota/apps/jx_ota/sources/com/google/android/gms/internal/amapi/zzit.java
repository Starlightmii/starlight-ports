package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzit extends zzarm implements zzass {
    private static final zzit zzb;
    private static volatile zzasy zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zzit zzitVar = new zzit();
        zzb = zzitVar;
        zzarm.zzaH(zzit.class, zzitVar);
    }

    private zzit() {
    }

    public static zzis zza() {
        return (zzis) zzb.zzas();
    }

    public static zzit zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzit zzitVar, String str) {
        str.getClass();
        zzitVar.zzf = str;
    }

    public static /* synthetic */ void zzh(zzit zzitVar, String str) {
        str.getClass();
        zzitVar.zzg = str;
    }

    public final String zzd() {
        return this.zzf;
    }

    public final String zze() {
        return this.zzg;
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
            return new zzit();
        }
        zzje zzjeVar = null;
        if (i10 == 4) {
            return new zzis(zzjeVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzit.class) {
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
