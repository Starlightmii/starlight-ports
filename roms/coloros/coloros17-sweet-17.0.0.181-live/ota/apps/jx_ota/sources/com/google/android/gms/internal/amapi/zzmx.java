package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmx extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzqp zzqpVar = (zzqp) obj;
        int iOrdinal = zzqpVar.ordinal();
        if (iOrdinal == 0) {
            return zzoq.MANAGEMENT_MODE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzoq.DEVICE_OWNER;
        }
        if (iOrdinal == 2) {
            return zzoq.PROFILE_OWNER;
        }
        if (iOrdinal == 3) {
            return zzoq.UNMANAGED;
        }
        if (iOrdinal == 4) {
            return zzoq.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzqpVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzoq zzoqVar = (zzoq) obj;
        int iOrdinal = zzoqVar.ordinal();
        if (iOrdinal == 0) {
            return zzqp.MANAGEMENT_MODE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzqp.DEVICE_OWNER;
        }
        if (iOrdinal == 2) {
            return zzqp.PROFILE_OWNER;
        }
        if (iOrdinal == 3) {
            return zzqp.UNMANAGED;
        }
        if (iOrdinal == 4) {
            return zzqp.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzoqVar)));
    }
}
