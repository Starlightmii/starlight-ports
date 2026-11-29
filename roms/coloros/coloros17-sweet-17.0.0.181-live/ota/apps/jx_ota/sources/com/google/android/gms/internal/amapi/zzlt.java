package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzlt extends zzarm implements zzass {
    private static final zzlt zzb;
    private static volatile zzasy zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zzlt zzltVar = new zzlt();
        zzb = zzltVar;
        zzarm.zzaH(zzlt.class, zzltVar);
    }

    private zzlt() {
    }

    public static zzls zza() {
        return (zzls) zzb.zzas();
    }

    public static zzlt zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzlt zzltVar, String str) {
        str.getClass();
        zzltVar.zzg = str;
    }

    public static /* synthetic */ void zzh(zzlt zzltVar, String str) {
        str.getClass();
        zzltVar.zzf = str;
    }

    public final String zzd() {
        return this.zzg;
    }

    public final String zze() {
        return this.zzf;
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
            return new zzlt();
        }
        zzlx zzlxVar = null;
        if (i10 == 4) {
            return new zzls(zzlxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzlt.class) {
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
