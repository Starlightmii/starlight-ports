package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzlk extends zzarm implements zzass {
    private static final zzlk zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzlk zzlkVar = new zzlk();
        zzb = zzlkVar;
        zzarm.zzaH(zzlk.class, zzlkVar);
    }

    private zzlk() {
    }

    public static zzli zza() {
        return (zzli) zzb.zzas();
    }

    public final zzlj zzb() {
        zzlj zzljVar;
        switch (this.zzf) {
            case 0:
                zzljVar = zzlj.ROLE_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzljVar = zzlj.COMPANION_APP;
                break;
            case 2:
                zzljVar = zzlj.MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE;
                break;
            case 3:
                zzljVar = zzlj.IDENTITY_PROVIDER;
                break;
            case 4:
                zzljVar = zzlj.SECURITY_TOOL;
                break;
            case 5:
                zzljVar = zzlj.DEVICE_POLICY_CONTROLLER;
                break;
            case 6:
                zzljVar = zzlj.KIOSK;
                break;
            case 7:
                zzljVar = zzlj.SYSTEM_HEALTH_MONITORING;
                break;
            default:
                zzljVar = null;
                break;
        }
        return zzljVar == null ? zzlj.UNRECOGNIZED : zzljVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzarm
    public final Object zzf(int i9, Object obj, Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return zzarm.zzaE(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzf"});
        }
        if (i10 == 3) {
            return new zzlk();
        }
        zzll zzllVar = null;
        if (i10 == 4) {
            return new zzli(zzllVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzlk.class) {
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
