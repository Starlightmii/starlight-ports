package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zztx extends zzarm implements zzass {
    private static final zztx zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zztv zzg;
    private zzavb zzh;

    static {
        zztx zztxVar = new zztx();
        zzb = zztxVar;
        zzarm.zzaH(zztx.class, zztxVar);
    }

    private zztx() {
    }

    public static zztx zzc() {
        return zzb;
    }

    public final zztv zza() {
        zztv zztvVar = this.zzg;
        return zztvVar == null ? zztv.zzg() : zztvVar;
    }

    public final zzavb zzd() {
        zzavb zzavbVar = this.zzh;
        return zzavbVar == null ? zzavb.zze() : zzavbVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zztx();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zztw(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zztx.class) {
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
