package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzee extends zzarm implements zzass {
    private static final zzee zzb;
    private static volatile zzasy zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        zzee zzeeVar = new zzee();
        zzb = zzeeVar;
        zzarm.zzaH(zzee.class, zzeeVar);
    }

    private zzee() {
    }

    public static zzed zza() {
        return (zzed) zzb.zzas();
    }

    public static zzee zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzh(zzee zzeeVar, String str) {
        str.getClass();
        zzeeVar.zzh = str;
    }

    public static /* synthetic */ void zzi(zzee zzeeVar, String str) {
        str.getClass();
        zzeeVar.zzf = str;
    }

    public final String zzd() {
        return this.zzh;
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
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zzee();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzed(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzee.class) {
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

    public final String zzg() {
        return this.zzf;
    }
}
