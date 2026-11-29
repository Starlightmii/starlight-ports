package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
enum zzbgt {
    BIND_SERVICE("bindService"),
    BIND_SERVICE_AS_USER("bindServiceAsUser"),
    DEVICE_POLICY_BIND_SEVICE_ADMIN("DevicePolicyManager.bindDeviceAdminServiceAsUser");

    private final String zze;

    zzbgt(String str) {
        this.zze = str;
    }

    public final String zza() {
        return this.zze;
    }
}
