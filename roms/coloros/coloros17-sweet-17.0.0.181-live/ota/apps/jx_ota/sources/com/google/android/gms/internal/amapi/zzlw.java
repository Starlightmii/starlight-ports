package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzlw extends zzarm implements zzass {
    private static final zzlw zzb;
    private static volatile zzasy zze;
    private int zzf;

    static {
        zzlw zzlwVar = new zzlw();
        zzb = zzlwVar;
        zzarm.zzaH(zzlw.class, zzlwVar);
    }

    private zzlw() {
    }

    public static zzlu zza() {
        return (zzlu) zzb.zzas();
    }

    public final zzlv zzb() {
        zzlv zzlvVar;
        switch (this.zzf) {
            case 0:
                zzlvVar = zzlv.ROLE_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzlvVar = zzlv.COMPANION_APP;
                break;
            case 2:
                zzlvVar = zzlv.MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE;
                break;
            case 3:
                zzlvVar = zzlv.IDENTITY_PROVIDER;
                break;
            case 4:
                zzlvVar = zzlv.SECURITY_TOOL;
                break;
            case 5:
                zzlvVar = zzlv.DEVICE_POLICY_CONTROLLER;
                break;
            case 6:
                zzlvVar = zzlv.KIOSK;
                break;
            case 7:
                zzlvVar = zzlv.SYSTEM_HEALTH_MONITORING;
                break;
            default:
                zzlvVar = null;
                break;
        }
        return zzlvVar == null ? zzlv.UNRECOGNIZED : zzlvVar;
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
            return new zzlw();
        }
        zzlx zzlxVar = null;
        if (i10 == 4) {
            return new zzlu(zzlxVar);
        }
        if (i10 == 5) {
            return zzb;
        }
        if (i10 != 6) {
            throw null;
        }
        zzasy zzariVar = zze;
        if (zzariVar == null) {
            synchronized (zzlw.class) {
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
