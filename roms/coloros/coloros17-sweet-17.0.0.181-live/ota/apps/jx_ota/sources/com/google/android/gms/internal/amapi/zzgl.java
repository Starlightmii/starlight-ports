package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzgl extends zzarm implements zzass {
    private static final zzgl zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzavb zzg;
    private zzart zzh = zzarm.zzaA();

    static {
        zzgl zzglVar = new zzgl();
        zzb = zzglVar;
        zzarm.zzaH(zzgl.class, zzglVar);
    }

    private zzgl() {
    }

    public static zzgk zza() {
        return (zzgk) zzb.zzas();
    }

    public static zzgl zzc() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzgl zzglVar, zzlw zzlwVar) {
        zzlwVar.getClass();
        zzart zzartVar = zzglVar.zzh;
        if (!zzartVar.zzc()) {
            zzglVar.zzh = zzarm.zzaB(zzartVar);
        }
        zzglVar.zzh.add(zzlwVar);
    }

    public final zzavb zzd() {
        zzavb zzavbVar = this.zzg;
        return zzavbVar == null ? zzavb.zze() : zzavbVar;
    }

    public final List zze() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzf", "zzg", "zzh", zzlw.class});
        }
        if (i10 == 3) {
            return new zzgl();
        }
        zzgo zzgoVar = null;
        if (i10 == 4) {
            return new zzgk(zzgoVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzgl.class) {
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
