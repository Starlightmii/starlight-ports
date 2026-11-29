package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzacn extends zzarm implements zzass {
    private static final zzacn zzb;
    private static volatile zzasy zze;
    private zzart zzf = zzarm.zzaA();

    static {
        zzacn zzacnVar = new zzacn();
        zzb = zzacnVar;
        zzarm.zzaH(zzacn.class, zzacnVar);
    }

    private zzacn() {
    }

    public static zzacm zza() {
        return (zzacm) zzb.zzas();
    }

    public static /* synthetic */ void zzd(zzacn zzacnVar, Iterable iterable) {
        zzacnVar.zzg();
        zzaps.zzao(iterable, zzacnVar.zzf);
    }

    public static /* synthetic */ void zze(zzacn zzacnVar, zzadt zzadtVar) {
        zzadtVar.getClass();
        zzacnVar.zzg();
        zzacnVar.zzf.add(zzadtVar);
    }

    private final void zzg() {
        zzart zzartVar = this.zzf;
        if (zzartVar.zzc()) {
            return;
        }
        this.zzf = zzarm.zzaB(zzartVar);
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
            return new zzacn();
        }
        zzadx zzadxVar = null;
        if (i10 == 4) {
            return new zzacm(zzadxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzacn.class) {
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
