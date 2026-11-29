package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcap implements zzaro {
    OPERATION_TYPE_UNSPECIFIED(0),
    CREATE(1),
    GET(2),
    LIST(3),
    REPORT_DOWNLOADING(4),
    REPORT_DOWNLOADED(5),
    REPORT_APPLIED(6),
    REPORT_ABORTED(7),
    REPORT_DOWNLOADING_WITH_OVERRIDE(8),
    REPORT_DOWNLOADED_WITH_OVERRIDE(9),
    REPORT_APPLIED_WITH_OVERRIDE(10),
    REPORT_DOWNLOAD_PREVENTED(11),
    REPORT_APPLY_PREVENTED(12),
    NOTIFY_SYSTEM_UPDATES_CHANGED(13),
    LIST_PENDING_SYSTEM_UPDATES(14);

    private final int zzq;

    zzcap(int i9) {
        this.zzq = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzq);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzq;
    }
}
