package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzhk extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzkb zzkbVar = (zzkb) obj;
        int iOrdinal = zzkbVar.ordinal();
        if (iOrdinal == 0) {
            return zzil.UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzil.GENERIC_ERROR;
        }
        if (iOrdinal == 2) {
            return zzil.PENDING;
        }
        if (iOrdinal == 3) {
            return zzil.COMPLETE;
        }
        if (iOrdinal == 4) {
            return zzil.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzkbVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzil zzilVar = (zzil) obj;
        int iOrdinal = zzilVar.ordinal();
        if (iOrdinal == 0) {
            return zzkb.UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzkb.GENERIC_ERROR;
        }
        if (iOrdinal == 2) {
            return zzkb.PENDING;
        }
        if (iOrdinal == 3) {
            return zzkb.COMPLETE;
        }
        if (iOrdinal == 4) {
            return zzkb.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzilVar)));
    }
}
