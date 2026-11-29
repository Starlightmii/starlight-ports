package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzjs extends zzarm implements zzass {
    private static final zzjs zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzjs zzjsVar = new zzjs();
        zzb = zzjsVar;
        zzarm.zzaH(zzjs.class, zzjsVar);
    }

    private zzjs() {
    }

    public static zzjq zza() {
        return (zzjq) zzb.zzas();
    }

    public static zzjs zzd() {
        return zzb;
    }

    public final zzjr zzb() {
        zzjr zzjrVar;
        int i9 = this.zzf;
        if (i9 == 0) {
            zzjrVar = zzjr.UNSPECIFIED;
        } else if (i9 == 1) {
            zzjrVar = zzjr.SUCCESS;
        } else if (i9 == 2) {
            zzjrVar = zzjr.APP_NOT_FOUND;
        } else if (i9 != 3) {
            zzjrVar = i9 != 4 ? null : zzjr.API_LEVEL;
        } else {
            zzjrVar = zzjr.APP_PROTECTED;
        }
        return zzjrVar == null ? zzjr.UNRECOGNIZED : zzjrVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzjs();
        }
        zzkt zzktVar = null;
        if (i10 == 4) {
            return new zzjq(zzktVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzjs.class) {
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
