package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zztd extends zzarm implements zzass {
    private static final zztd zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzatq zzh;
    private int zzi;

    static {
        zztd zztdVar = new zztd();
        zzb = zztdVar;
        zzarm.zzaH(zztd.class, zztdVar);
    }

    private zztd() {
    }

    public static zztb zza() {
        return (zztb) zzb.zzas();
    }

    public static /* synthetic */ void zzg(zztd zztdVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zztdVar.zzh = zzatqVar;
        zztdVar.zzf |= 1;
    }

    public static /* synthetic */ void zzh(zztd zztdVar, String str) {
        str.getClass();
        zztdVar.zzg = str;
    }

    public final zztc zzb() {
        zztc zztcVar;
        switch (this.zzi) {
            case 0:
                zztcVar = zztc.STATE_UNSPECIFIED;
                break;
            case 1:
                zztcVar = zztc.PREPARING_FOR_MIGRATION;
                break;
            case 2:
                zztcVar = zztc.RECEIVED_SERVER_RESPONSE;
                break;
            case 3:
                zztcVar = zztc.MIGRATING;
                break;
            case 4:
                zztcVar = zztc.MIGRATED;
                break;
            case 5:
                zztcVar = zztc.MIGRATION_TIMED_OUT;
                break;
            case 6:
                zztcVar = zztc.MIGRATION_TOKEN_EXPIRED;
                break;
            case 7:
                zztcVar = zztc.POLICY_NOT_FOUND;
                break;
            case 8:
                zztcVar = zztc.SERVER_ERROR;
                break;
            case 9:
                zztcVar = zztc.NETWORK_ERROR;
                break;
            case 10:
                zztcVar = zztc.UNKNOWN_ERROR;
                break;
            case 11:
                zztcVar = zztc.CONFIGURED_NETWORK_REMOVAL_ERROR;
                break;
            case 12:
                zztcVar = zztc.MIGRATION_FEATURE_NOT_ENABLED;
                break;
            default:
                zztcVar = null;
                break;
        }
        return zztcVar == null ? zztc.UNRECOGNIZED : zztcVar;
    }

    public final zzatq zzd() {
        zzatq zzatqVar = this.zzh;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final String zze() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\f", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new zztd();
        }
        zztg zztgVar = null;
        if (i10 == 4) {
            return new zztb(zztgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zztd.class) {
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

    public final boolean zzj() {
        return (this.zzf & 1) != 0;
    }
}
