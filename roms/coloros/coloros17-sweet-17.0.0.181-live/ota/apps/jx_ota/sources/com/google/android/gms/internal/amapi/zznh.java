package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zznh extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrr zzrrVar = (zzrr) obj;
        int iOrdinal = zzrrVar.ordinal();
        if (iOrdinal == 0) {
            return zzps.WIFI_SECURITY_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzps.OPEN;
        }
        if (iOrdinal == 2) {
            return zzps.PERSONAL;
        }
        if (iOrdinal == 3) {
            return zzps.ENTERPRISE_EAP;
        }
        if (iOrdinal == 4) {
            return zzps.ENTERPRISE_192;
        }
        if (iOrdinal == 5) {
            return zzps.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzrrVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzps zzpsVar = (zzps) obj;
        int iOrdinal = zzpsVar.ordinal();
        if (iOrdinal == 0) {
            return zzrr.WIFI_SECURITY_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzrr.OPEN;
        }
        if (iOrdinal == 2) {
            return zzrr.PERSONAL;
        }
        if (iOrdinal == 3) {
            return zzrr.ENTERPRISE_EAP;
        }
        if (iOrdinal == 4) {
            return zzrr.ENTERPRISE_192;
        }
        if (iOrdinal == 5) {
            return zzrr.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzpsVar)));
    }
}
