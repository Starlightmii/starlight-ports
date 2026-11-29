package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcs extends zzarm implements zzass {
    private static final zzcs zzb;
    private static volatile zzasy zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    static {
        zzcs zzcsVar = new zzcs();
        zzb = zzcsVar;
        zzarm.zzaH(zzcs.class, zzcsVar);
    }

    private zzcs() {
    }

    public static zzcr zzb() {
        return (zzcr) zzb.zzas();
    }

    public static zzcs zzd() {
        return zzb;
    }

    public static /* synthetic */ void zzj(zzcs zzcsVar, String str) {
        str.getClass();
        zzcsVar.zzh = str;
    }

    public static /* synthetic */ void zzk(zzcs zzcsVar, String str) {
        str.getClass();
        zzcsVar.zzf = str;
    }

    public static /* synthetic */ void zzl(zzcs zzcsVar, String str) {
        str.getClass();
        zzcsVar.zzg = str;
    }

    public final zzcq zza() {
        zzcq zzcqVar;
        int i9 = this.zzi;
        if (i9 == 0) {
            zzcqVar = zzcq.AUTHENTICATION_TYPE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzcqVar = i9 != 2 ? null : zzcq.ANONYMOUS;
        } else {
            zzcqVar = zzcq.USER_AUTHENTICATED;
        }
        return zzcqVar == null ? zzcq.UNRECOGNIZED : zzcqVar;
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
            return new zzcs();
        }
        zzcw zzcwVar = null;
        if (i10 == 4) {
            return new zzcr(zzcwVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzcs.class) {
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
        return this.zzf;
    }

    public final String zzh() {
        return this.zzg;
    }
}
