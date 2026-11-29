package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzpx implements zzaro {
    SECURITY_PATCH_COMPONENT_UNSPECIFIED(0),
    SYSTEM(1),
    SYSTEM_MODULES(2),
    VENDOR(3),
    KERNEL(4),
    WEBVIEW(5),
    UNRECOGNIZED(-1);

    private final int zzi;

    zzpx(int i9) {
        this.zzi = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzi;
    }
}
