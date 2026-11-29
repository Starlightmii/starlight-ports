package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbwt implements zzaro {
    PENDING_STATE_UNSPECIFIED(0),
    START_ACCOUNT_SETUP_TRIGGER(1),
    SEND_START_ACCOUTNT_SETUP_REQUEST(2),
    ADD_LAFORGE_ACCOUNT(3),
    ADD_DASHER_ACCOUNT(4);

    private final int zzg;

    zzbwt(int i9) {
        this.zzg = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzg;
    }
}
