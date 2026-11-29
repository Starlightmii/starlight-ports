package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzch extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzdv zzdvVar = (zzdv) obj;
        int iOrdinal = zzdvVar.ordinal();
        if (iOrdinal == 0) {
            return zzcq.AUTHENTICATION_TYPE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzcq.USER_AUTHENTICATED;
        }
        if (iOrdinal == 2) {
            return zzcq.ANONYMOUS;
        }
        if (iOrdinal == 3) {
            return zzcq.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzdvVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzcq zzcqVar = (zzcq) obj;
        int iOrdinal = zzcqVar.ordinal();
        if (iOrdinal == 0) {
            return zzdv.AUTHENTICATION_TYPE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzdv.USER_AUTHENTICATED;
        }
        if (iOrdinal == 2) {
            return zzdv.ANONYMOUS;
        }
        if (iOrdinal == 3) {
            return zzdv.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzcqVar)));
    }
}
