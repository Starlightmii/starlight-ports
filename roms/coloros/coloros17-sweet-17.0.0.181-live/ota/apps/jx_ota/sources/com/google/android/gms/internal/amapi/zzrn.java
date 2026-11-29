package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzrn implements zzarr {
    @Override // com.google.android.gms.internal.amapi.zzarr
    public final /* bridge */ /* synthetic */ Object zza(int i9) {
        zzrp zzrpVar;
        switch (i9) {
            case 0:
                zzrpVar = zzrp.NETWORK_TRANSPORT_UNSPECIFIED;
                break;
            case 1:
                zzrpVar = zzrp.WIFI;
                break;
            case 2:
                zzrpVar = zzrp.CELLULAR;
                break;
            case 3:
                zzrpVar = zzrp.USB;
                break;
            case 4:
                zzrpVar = zzrp.BLUETOOTH;
                break;
            case 5:
                zzrpVar = zzrp.ETHERNET;
                break;
            case 6:
                zzrpVar = zzrp.LOWPAN;
                break;
            case 7:
                zzrpVar = zzrp.THREAD;
                break;
            case 8:
                zzrpVar = zzrp.WIFI_AWARE;
                break;
            case 9:
                zzrpVar = zzrp.VPN;
                break;
            default:
                zzrpVar = null;
                break;
        }
        return zzrpVar == null ? zzrp.UNRECOGNIZED : zzrpVar;
    }
}
