package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zztv extends zzarm implements zzass {
    private static final zztv zzb;
    private static volatile zzasy zze;
    private int zzf;
    private String zzg = "";
    private zzatq zzh;
    private int zzi;
    private zztu zzj;
    private zzlt zzk;

    static {
        zztv zztvVar = new zztv();
        zzb = zztvVar;
        zzarm.zzaH(zztv.class, zztvVar);
    }

    private zztv() {
    }

    public static zztr zzb() {
        return (zztr) zzb.zzas();
    }

    public static zztv zzg() {
        return zzb;
    }

    public static /* synthetic */ void zzj(zztv zztvVar, zzatq zzatqVar) {
        zzatqVar.getClass();
        zztvVar.zzh = zzatqVar;
        zztvVar.zzf |= 1;
    }

    public static /* synthetic */ void zzk(zztv zztvVar, String str) {
        str.getClass();
        zztvVar.zzg = str;
    }

    public final zzlt zza() {
        zzlt zzltVar = this.zzk;
        return zzltVar == null ? zzlt.zzc() : zzltVar;
    }

    public final zzts zzc() {
        zzts zztsVar;
        switch (this.zzi) {
            case 0:
                zztsVar = zzts.STATE_UNSPECIFIED;
                break;
            case 1:
                zztsVar = zzts.PREPARING_FOR_MIGRATION;
                break;
            case 2:
                zztsVar = zzts.RECEIVED_SERVER_RESPONSE;
                break;
            case 3:
                zztsVar = zzts.MIGRATING;
                break;
            case 4:
                zztsVar = zzts.MIGRATED;
                break;
            case 5:
                zztsVar = zzts.MIGRATION_TIMED_OUT;
                break;
            case 6:
                zztsVar = zzts.MIGRATION_TOKEN_EXPIRED;
                break;
            case 7:
                zztsVar = zzts.POLICY_NOT_FOUND;
                break;
            case 8:
                zztsVar = zzts.SERVER_ERROR;
                break;
            case 9:
                zztsVar = zzts.NETWORK_ERROR;
                break;
            case 10:
                zztsVar = zzts.UNKNOWN_ERROR;
                break;
            case 11:
                zztsVar = zzts.CONFIGURED_NETWORK_REMOVAL_ERROR;
                break;
            case 12:
                zztsVar = zzts.MIGRATION_FEATURE_NOT_ENABLED;
                break;
            default:
                zztsVar = null;
                break;
        }
        return zztsVar == null ? zzts.UNRECOGNIZED : zztsVar;
    }

    public final zztu zzd() {
        zztu zztuVar = this.zzj;
        return zztuVar == null ? zztu.zzb() : zztuVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\f\u0004ဉ\u0001\u0005ဉ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new zztv();
        }
        zzvg zzvgVar = null;
        if (i10 == 4) {
            return new zztr(zzvgVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zztv.class) {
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

    public final zzatq zzh() {
        zzatq zzatqVar = this.zzh;
        return zzatqVar == null ? zzatq.zzh() : zzatqVar;
    }

    public final String zzi() {
        return this.zzg;
    }

    public final boolean zzm() {
        return (this.zzf & 4) != 0;
    }

    public final boolean zzn() {
        return (this.zzf & 1) != 0;
    }
}
