package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzauv extends zzarm implements zzass {
    private static final zzauv zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzaqj zzg;
    private zzaqj zzh;

    static {
        zzauv zzauvVar = new zzauv();
        zzb = zzauvVar;
        zzarm.zzaH(zzauv.class, zzauvVar);
    }

    private zzauv() {
        zzaqj zzaqjVar = zzaqj.zza;
        this.zzg = zzaqjVar;
        this.zzh = zzaqjVar;
    }

    public static zzauv zze(byte[] bArr) throws zzasa {
        return (zzauv) zzarm.zzax(zzb, bArr);
    }

    public final zzaqj zzc() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001", new Object[]{"zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new zzauv();
        }
        zzauu zzauuVar = null;
        if (i10 == 4) {
            return new zzaut(zzauuVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzauv.class) {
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
