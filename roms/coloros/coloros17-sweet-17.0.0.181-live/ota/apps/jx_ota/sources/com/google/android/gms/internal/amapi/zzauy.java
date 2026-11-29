package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzauy implements zzaro {
    UNSPECIFIED_ENTRY_POINT(0),
    API_SERVER(1),
    MANIFOLD_SERVER(2),
    CLOUDDPS(3),
    CLOUDDPC(4),
    CLOUDDPC_EXTENSIBILITY(5),
    PLAY_EMM_API_SERVER(6);

    private final int zzi;

    zzauy(int i9) {
        this.zzi = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzi;
    }
}
