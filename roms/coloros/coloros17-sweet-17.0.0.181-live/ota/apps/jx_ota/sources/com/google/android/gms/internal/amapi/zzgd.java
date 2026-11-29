package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzgd extends zzarm implements zzass {
    private static final zzgd zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzgd zzgdVar = new zzgd();
        zzb = zzgdVar;
        zzarm.zzaH(zzgd.class, zzgdVar);
    }

    private zzgd() {
    }

    public static zzgc zza() {
        return (zzgc) zzb.zzas();
    }

    public static /* synthetic */ void zzd(zzgd zzgdVar, zzlk zzlkVar) {
        zzlkVar.getClass();
        zzart zzartVar = zzgdVar.zzf;
        if (!zzartVar.zzc()) {
            zzgdVar.zzf = zzarm.zzaB(zzartVar);
        }
        zzgdVar.zzf.add(zzlkVar);
    }

    public final List zzc() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"zzf", zzlk.class});
        }
        if (i10 == 3) {
            return new zzgd();
        }
        zzgg zzggVar = null;
        if (i10 == 4) {
            return new zzgc(zzggVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzgd.class) {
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
