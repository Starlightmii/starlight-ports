package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbze implements zzaro {
    PENDING_STATE_UNSPECIFIED(0),
    LAUNCH_AUTHENTICATION_ACTIVITY_TRIGGER(1),
    LAUNCH_AUTHENTICATION_ACTIVITY(2),
    ADD_ACCOUNT_COMPLETE(3);

    private final int zzf;

    zzbze(int i9) {
        this.zzf = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzf;
    }
}
