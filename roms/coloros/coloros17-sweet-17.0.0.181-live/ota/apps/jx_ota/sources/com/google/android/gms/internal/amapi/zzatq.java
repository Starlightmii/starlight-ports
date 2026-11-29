package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzatq extends zzarm implements zzass {
    private static final zzatq zzb;
    private static volatile zzasy zze;
    private long zzf;
    private int zzg;

    static {
        zzatq zzatqVar = new zzatq();
        zzb = zzatqVar;
        zzarm.zzaH(zzatq.class, zzatqVar);
    }

    private zzatq() {
    }

    public static zzato zze() {
        return (zzato) zzb.zzas();
    }

    public static zzatq zzh() {
        return zzb;
    }

    public final int zzc() {
        return this.zzg;
    }

    public final long zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new zzatc(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzf", "zzg"});
        }
        if (i10 == 3) {
            return new zzatq();
        }
        zzatp zzatpVar = null;
        if (i10 == 4) {
            return new zzato(zzatpVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzatq.class) {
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
