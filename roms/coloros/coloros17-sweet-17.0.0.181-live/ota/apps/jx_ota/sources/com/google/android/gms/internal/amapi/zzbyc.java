package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbyc extends zzarm implements zzass {
    private static final zzbyc zzb;
    private static volatile zzasy zze;
    private int zzf;
    private zzart zzg = zzarm.zzaA();
    private boolean zzh;
    private boolean zzi;

    static {
        zzbyc zzbycVar = new zzbyc();
        zzb = zzbycVar;
        zzarm.zzaH(zzbyc.class, zzbycVar);
    }

    private zzbyc() {
    }

    public static zzbxx zzc() {
        return (zzbxx) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbyc zzbycVar, zzbyb zzbybVar) {
        zzbybVar.getClass();
        zzart zzartVar = zzbycVar.zzg;
        if (!zzartVar.zzc()) {
            zzbycVar.zzg = zzarm.zzaB(zzartVar);
        }
        zzbycVar.zzg.add(zzbybVar);
    }

    public static /* synthetic */ void zzg(zzbyc zzbycVar, boolean z10) {
        zzbycVar.zzf |= 1;
        zzbycVar.zzh = z10;
    }

    public static /* synthetic */ void zzh(zzbyc zzbycVar, boolean z10) {
        zzbycVar.zzf |= 2;
        zzbycVar.zzi = z10;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0000\u0003ဇ\u0001", new Object[]{"zzf", "zzg", zzbyb.class, "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new zzbyc();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbxx(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbyc.class) {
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
