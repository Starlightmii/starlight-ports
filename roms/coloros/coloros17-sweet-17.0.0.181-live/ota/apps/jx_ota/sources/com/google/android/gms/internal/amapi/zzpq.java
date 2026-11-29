package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzpq implements zzaro {
    NETWORK_TRANSPORT_UNSPECIFIED(0),
    WIFI(1),
    CELLULAR(2),
    USB(3),
    BLUETOOTH(4),
    ETHERNET(5),
    LOWPAN(6),
    THREAD(7),
    WIFI_AWARE(8),
    VPN(9),
    UNRECOGNIZED(-1);

    private final int zzm;

    zzpq(int i9) {
        this.zzm = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzm);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzm;
    }
}
