package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzceb implements zzarp {
    static final zzarp zza = new zzceb();

    private zzceb() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcec zzcecVar;
        switch (i9) {
            case 0:
                zzcecVar = zzcec.COMMAND_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzcecVar = zzcec.LOCK;
                break;
            case 2:
                zzcecVar = zzcec.REBOOT;
                break;
            case 3:
                zzcecVar = zzcec.RESET_PASSWORD;
                break;
            case 4:
                zzcecVar = zzcec.INSTALL_KEY_PAIR;
                break;
            case 5:
                zzcecVar = zzcec.RELINQUISH_OWNERSHIP;
                break;
            case 6:
                zzcecVar = zzcec.CLEAR_APP_DATA;
                break;
            case 7:
                zzcecVar = zzcec.START_LOST_MODE_COMMAND;
                break;
            case 8:
                zzcecVar = zzcec.STOP_LOST_MODE_COMMAND;
                break;
            case 9:
                zzcecVar = zzcec.OEM_CUSTOM_COMMAND;
                break;
            case 10:
                zzcecVar = zzcec.INSTALL_CUSTOM_APP_COMMAND;
                break;
            case 11:
                zzcecVar = zzcec.UNINSTALL_CUSTOM_APP_COMMAND;
                break;
            case 12:
                zzcecVar = zzcec.REQUEST_DEVICE_INFO_COMMAND;
                break;
            default:
                zzcecVar = null;
                break;
        }
        return zzcecVar != null;
    }
}
