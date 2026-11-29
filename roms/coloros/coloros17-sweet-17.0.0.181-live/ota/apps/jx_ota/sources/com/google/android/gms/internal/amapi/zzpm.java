package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzpm extends zzarm implements zzass {
    private static final zzpm zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzpm zzpmVar = new zzpm();
        zzb = zzpmVar;
        zzarm.zzaH(zzpm.class, zzpmVar);
    }

    private zzpm() {
    }

    public static zzpf zza() {
        return (zzpf) zzb.zzas();
    }

    public static zzpm zzc() {
        return zzb;
    }

    public static /* synthetic */ void zze(zzpm zzpmVar, zzpl zzplVar) {
        zzplVar.getClass();
        zzart zzartVar = zzpmVar.zzf;
        if (!zzartVar.zzc()) {
            zzpmVar.zzf = zzarm.zzaB(zzartVar);
        }
        zzpmVar.zzf.add(zzplVar);
    }

    public final List zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzf", zzpl.class});
        }
        if (i10 == 3) {
            return new zzpm();
        }
        zzqh zzqhVar = null;
        if (i10 == 4) {
            return new zzpf(zzqhVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzpm.class) {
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
