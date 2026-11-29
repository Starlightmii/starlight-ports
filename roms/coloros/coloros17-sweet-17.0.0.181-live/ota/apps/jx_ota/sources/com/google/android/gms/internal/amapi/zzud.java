package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzud extends zzarm implements zzass {
    private static final zzud zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zztv zzg;

    static {
        zzud zzudVar = new zzud();
        zzb = zzudVar;
        zzarm.zzaH(zzud.class, zzudVar);
    }

    private zzud() {
    }

    public static zzud zzc() {
        return zzb;
    }

    public final zztv zza() {
        zztv zztvVar = this.zzg;
        return zztvVar == null ? zztv.zzg() : zztvVar;
    }

    public final boolean zzd() {
        return (this.zzf & 1) != 0;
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
            return new zzud();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zzuc(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzud.class) {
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
