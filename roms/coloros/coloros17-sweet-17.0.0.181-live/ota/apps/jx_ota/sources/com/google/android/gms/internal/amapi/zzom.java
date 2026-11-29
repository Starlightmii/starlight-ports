package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzom implements zzaro {
    APPLICATION_SOURCE_UNSPECIFIED(0),
    SYSTEM_APP_FACTORY_VERSION(1),
    SYSTEM_APP_UPDATED_VERSION(2),
    INSTALLED_FROM_PLAY_STORE(3),
    CUSTOM(4),
    UNRECOGNIZED(-1);

    private final int zzh;

    zzom(int i9) {
        this.zzh = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzh);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzh;
    }
}
