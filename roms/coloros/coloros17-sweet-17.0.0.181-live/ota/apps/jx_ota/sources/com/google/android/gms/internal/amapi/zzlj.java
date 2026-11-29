package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzlj implements zzaro {
    ROLE_TYPE_UNSPECIFIED(0),
    COMPANION_APP(1),
    MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE(2),
    IDENTITY_PROVIDER(3),
    SECURITY_TOOL(4),
    DEVICE_POLICY_CONTROLLER(5),
    KIOSK(6),
    SYSTEM_HEALTH_MONITORING(7),
    UNRECOGNIZED(-1);

    private final int zzk;

    zzlj(int i9) {
        this.zzk = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzk);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzk;
    }
}
