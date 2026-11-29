package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzdx extends zzarm implements zzass {
    private static final zzdx zzb;
    private static volatile zzasy zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    static {
        zzdx zzdxVar = new zzdx();
        zzb = zzdxVar;
        zzarm.zzaH(zzdx.class, zzdxVar);
    }

    private zzdx() {
    }

    public static zzdw zzb() {
        return (zzdw) zzb.zzas();
    }

    public static zzdx zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzj(zzdx zzdxVar, String str) {
        str.getClass();
        zzdxVar.zzh = str;
    }

    public static /* synthetic */ void zzk(zzdx zzdxVar, String str) {
        str.getClass();
        zzdxVar.zzg = str;
    }

    public static /* synthetic */ void zzl(zzdx zzdxVar, String str) {
        str.getClass();
        zzdxVar.zzf = str;
    }

    public final zzdv zza() {
        zzdv zzdvVar;
        int i9 = this.zzi;
        if (i9 == 0) {
            zzdvVar = zzdv.AUTHENTICATION_TYPE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzdvVar = i9 != 2 ? null : zzdv.ANONYMOUS;
        } else {
            zzdvVar = zzdv.USER_AUTHENTICATED;
        }
        return zzdvVar == null ? zzdv.UNRECOGNIZED : zzdvVar;
    }

    public final String zze() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"zzf", "zzg", "zzi", "zzh"});
        }
        if (i10 == 3) {
            return new zzdx();
        }
        zzfs zzfsVar = null;
        if (i10 == 4) {
            return new zzdw(zzfsVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzdx.class) {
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

    public final String zzg() {
        return this.zzg;
    }

    public final String zzh() {
        return this.zzf;
    }
}
