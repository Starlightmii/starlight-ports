package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzow implements zzaro {
    GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED(0),
    ENFORCED_BY_POLICY(1),
    ENABLED(2),
    DISABLED(3),
    UNRECOGNIZED(-1);

    private final int zzg;

    zzow(int i9) {
        this.zzg = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzg;
    }
}
