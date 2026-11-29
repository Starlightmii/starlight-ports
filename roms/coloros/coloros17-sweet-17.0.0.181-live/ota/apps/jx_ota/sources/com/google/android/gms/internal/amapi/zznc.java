package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zznc extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzqw zzqwVar = (zzqw) obj;
        int iOrdinal = zzqwVar.ordinal();
        if (iOrdinal == 0) {
            return zzox.COMPLEXITY_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzox.NONE;
        }
        if (iOrdinal == 2) {
            return zzox.LOW;
        }
        if (iOrdinal == 3) {
            return zzox.MEDIUM;
        }
        if (iOrdinal == 4) {
            return zzox.HIGH;
        }
        if (iOrdinal == 5) {
            return zzox.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzqwVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzox zzoxVar = (zzox) obj;
        int iOrdinal = zzoxVar.ordinal();
        if (iOrdinal == 0) {
            return zzqw.COMPLEXITY_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzqw.NONE;
        }
        if (iOrdinal == 2) {
            return zzqw.LOW;
        }
        if (iOrdinal == 3) {
            return zzqw.MEDIUM;
        }
        if (iOrdinal == 4) {
            return zzqw.HIGH;
        }
        if (iOrdinal == 5) {
            return zzqw.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzoxVar)));
    }
}
