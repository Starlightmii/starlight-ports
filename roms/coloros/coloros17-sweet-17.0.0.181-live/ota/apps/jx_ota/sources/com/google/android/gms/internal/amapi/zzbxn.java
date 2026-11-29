package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbxn extends zzarm implements zzass {
    private static final zzbxn zzb;
    private static volatile zzasy zze;
    private int zzf;
    private Object zzh;
    private int zzi;
    private int zzg = 0;
    private String zzj = "";

    static {
        zzbxn zzbxnVar = new zzbxn();
        zzb = zzbxnVar;
        zzarm.zzaH(zzbxn.class, zzbxnVar);
    }

    private zzbxn() {
    }

    public static zzbxe zzc() {
        return (zzbxe) zzb.zzas();
    }

    public static /* synthetic */ void zze(zzbxn zzbxnVar, zzcdy zzcdyVar) {
        zzbxnVar.zzi = zzcdyVar.zza();
        zzbxnVar.zzf |= 1;
    }

    public static /* synthetic */ void zzg(zzbxn zzbxnVar, zzbxi zzbxiVar) {
        zzbxiVar.getClass();
        zzbxnVar.zzh = zzbxiVar;
        zzbxnVar.zzg = 4;
    }

    public static /* synthetic */ void zzh(zzbxn zzbxnVar, zzbxk zzbxkVar) {
        zzbxkVar.getClass();
        zzbxnVar.zzh = zzbxkVar;
        zzbxnVar.zzg = 2;
    }

    public static /* synthetic */ void zzi(zzbxn zzbxnVar, zzbxm zzbxmVar) {
        zzbxmVar.getClass();
        zzbxnVar.zzh = zzbxmVar;
        zzbxnVar.zzg = 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0001\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0006ဈ\u0001", new Object[]{"zzh", "zzg", "zzf", "zzi", zzcdy.zzb(), zzbxk.class, zzbxm.class, zzbxi.class, "zzj"});
        }
        if (i10 == 3) {
            return new zzbxn();
        }
        zzccd zzccdVar = null;
        if (i10 == 4) {
            return new zzbxe(zzccdVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzbxn.class) {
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
