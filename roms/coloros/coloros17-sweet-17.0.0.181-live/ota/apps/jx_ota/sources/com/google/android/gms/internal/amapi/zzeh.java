package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzeh extends zzarm implements zzass {
    private static final zzeh zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzef zzg;

    static {
        zzeh zzehVar = new zzeh();
        zzb = zzehVar;
        zzarm.zzaH(zzeh.class, zzehVar);
    }

    private zzeh() {
    }

    public static zzeg zzb() {
        return (zzeg) zzb.zzas();
    }

    public static zzeh zzd() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzeh zzehVar, zzef zzefVar) {
        zzefVar.getClass();
        zzehVar.zzg = zzefVar;
        zzehVar.zzf |= 1;
    }

    public final zzef zza() {
        zzef zzefVar = this.zzg;
        return zzefVar == null ? zzef.zzk() : zzefVar;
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
            return new zzeh();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzeg(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzeh.class) {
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
