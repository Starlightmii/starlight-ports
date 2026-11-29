package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcec implements zzaro {
    COMMAND_TYPE_UNSPECIFIED(0),
    LOCK(1),
    REBOOT(2),
    RESET_PASSWORD(3),
    INSTALL_KEY_PAIR(4),
    RELINQUISH_OWNERSHIP(5),
    CLEAR_APP_DATA(6),
    START_LOST_MODE_COMMAND(7),
    STOP_LOST_MODE_COMMAND(8),
    OEM_CUSTOM_COMMAND(9),
    INSTALL_CUSTOM_APP_COMMAND(10),
    UNINSTALL_CUSTOM_APP_COMMAND(11),
    REQUEST_DEVICE_INFO_COMMAND(12);

    private final int zzo;

    zzcec(int i9) {
        this.zzo = i9;
    }

    public static zzarp zzb() {
        return zzceb.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzo);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzo;
    }
}
