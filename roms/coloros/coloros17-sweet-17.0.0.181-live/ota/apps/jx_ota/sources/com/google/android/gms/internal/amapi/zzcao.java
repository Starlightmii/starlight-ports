package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcao implements zzarp {
    static final zzarp zza = new zzcao();

    private zzcao() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcap zzcapVar;
        switch (i9) {
            case 0:
                zzcapVar = zzcap.OPERATION_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzcapVar = zzcap.CREATE;
                break;
            case 2:
                zzcapVar = zzcap.GET;
                break;
            case 3:
                zzcapVar = zzcap.LIST;
                break;
            case 4:
                zzcapVar = zzcap.REPORT_DOWNLOADING;
                break;
            case 5:
                zzcapVar = zzcap.REPORT_DOWNLOADED;
                break;
            case 6:
                zzcapVar = zzcap.REPORT_APPLIED;
                break;
            case 7:
                zzcapVar = zzcap.REPORT_ABORTED;
                break;
            case 8:
                zzcapVar = zzcap.REPORT_DOWNLOADING_WITH_OVERRIDE;
                break;
            case 9:
                zzcapVar = zzcap.REPORT_DOWNLOADED_WITH_OVERRIDE;
                break;
            case 10:
                zzcapVar = zzcap.REPORT_APPLIED_WITH_OVERRIDE;
                break;
            case 11:
                zzcapVar = zzcap.REPORT_DOWNLOAD_PREVENTED;
                break;
            case 12:
                zzcapVar = zzcap.REPORT_APPLY_PREVENTED;
                break;
            case 13:
                zzcapVar = zzcap.NOTIFY_SYSTEM_UPDATES_CHANGED;
                break;
            case 14:
                zzcapVar = zzcap.LIST_PENDING_SYSTEM_UPDATES;
                break;
            default:
                zzcapVar = null;
                break;
        }
        return zzcapVar != null;
    }
}
