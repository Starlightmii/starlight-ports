package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zznf extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrp zzrpVar = (zzrp) obj;
        switch (zzrpVar) {
            case NETWORK_TRANSPORT_UNSPECIFIED:
                return zzpq.NETWORK_TRANSPORT_UNSPECIFIED;
            case WIFI:
                return zzpq.WIFI;
            case CELLULAR:
                return zzpq.CELLULAR;
            case USB:
                return zzpq.USB;
            case BLUETOOTH:
                return zzpq.BLUETOOTH;
            case ETHERNET:
                return zzpq.ETHERNET;
            case LOWPAN:
                return zzpq.LOWPAN;
            case THREAD:
                return zzpq.THREAD;
            case WIFI_AWARE:
                return zzpq.WIFI_AWARE;
            case VPN:
                return zzpq.VPN;
            case UNRECOGNIZED:
                return zzpq.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzrpVar)));
        }
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpq zzpqVar = (zzpq) obj;
        switch (zzpqVar) {
            case NETWORK_TRANSPORT_UNSPECIFIED:
                return zzrp.NETWORK_TRANSPORT_UNSPECIFIED;
            case WIFI:
                return zzrp.WIFI;
            case CELLULAR:
                return zzrp.CELLULAR;
            case USB:
                return zzrp.USB;
            case BLUETOOTH:
                return zzrp.BLUETOOTH;
            case ETHERNET:
                return zzrp.ETHERNET;
            case LOWPAN:
                return zzrp.LOWPAN;
            case THREAD:
                return zzrp.THREAD;
            case WIFI_AWARE:
                return zzrp.WIFI_AWARE;
            case VPN:
                return zzrp.VPN;
            case UNRECOGNIZED:
                return zzrp.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzpqVar)));
        }
    }
}
