package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzahh extends zzarm implements zzass {
    private static final zzahh zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";

    static {
        zzahh zzahhVar = new zzahh();
        zzb = zzahhVar;
        zzarm.zzaH(zzahh.class, zzahhVar);
    }

    private zzahh() {
    }

    public static zzahf zza() {
        return (zzahf) zzb.zzas();
    }

    public static zzahh zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzahh zzahhVar, String str) {
        str.getClass();
        zzahhVar.zzf |= 1;
        zzahhVar.zzg = str;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzahh();
        }
        zzahg zzahgVar = null;
        if (i10 == 4) {
            return new zzahf(zzahgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzahh.class) {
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
