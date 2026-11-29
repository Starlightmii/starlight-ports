package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzpo implements zzarr {
    @Override // com.google.android.gms.internal.amapi.zzarr
    public final /* bridge */ /* synthetic */ Object zza(int i9) {
        zzpq zzpqVar;
        switch (i9) {
            case 0:
                zzpqVar = zzpq.NETWORK_TRANSPORT_UNSPECIFIED;
                break;
            case 1:
                zzpqVar = zzpq.WIFI;
                break;
            case 2:
                zzpqVar = zzpq.CELLULAR;
                break;
            case 3:
                zzpqVar = zzpq.USB;
                break;
            case 4:
                zzpqVar = zzpq.BLUETOOTH;
                break;
            case 5:
                zzpqVar = zzpq.ETHERNET;
                break;
            case 6:
                zzpqVar = zzpq.LOWPAN;
                break;
            case 7:
                zzpqVar = zzpq.THREAD;
                break;
            case 8:
                zzpqVar = zzpq.WIFI_AWARE;
                break;
            case 9:
                zzpqVar = zzpq.VPN;
                break;
            default:
                zzpqVar = null;
                break;
        }
        return zzpqVar == null ? zzpq.UNRECOGNIZED : zzpqVar;
    }
}
