package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzacp extends zzarm implements zzass {
    private static final zzacp zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzacp zzacpVar = new zzacp();
        zzb = zzacpVar;
        zzarm.zzaH(zzacp.class, zzacpVar);
    }

    private zzacp() {
    }

    public static zzaco zza() {
        return (zzaco) zzb.zzas();
    }

    public static /* synthetic */ void zzd(zzacp zzacpVar, zzadt zzadtVar) {
        zzadtVar.getClass();
        zzart zzartVar = zzacpVar.zzf;
        if (!zzartVar.zzc()) {
            zzacpVar.zzf = zzarm.zzaB(zzartVar);
        }
        zzacpVar.zzf.add(zzadtVar);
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
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzf", zzadt.class});
        }
        if (i10 == 3) {
            return new zzacp();
        }
        zzadx zzadxVar = null;
        if (i10 == 4) {
            return new zzaco(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzacp.class) {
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
