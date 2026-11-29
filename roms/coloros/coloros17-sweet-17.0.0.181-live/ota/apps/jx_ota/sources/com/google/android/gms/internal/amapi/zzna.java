package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzna extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzqu zzquVar = (zzqu) obj;
        switch (zzquVar) {
            case ENCRYPTION_STATUS_UNSPECIFIED:
                return zzov.ENCRYPTION_STATUS_UNSPECIFIED;
            case UNSUPPORTED:
                return zzov.UNSUPPORTED;
            case INACTIVE:
                return zzov.INACTIVE;
            case ACTIVATING:
                return zzov.ACTIVATING;
            case ACTIVE:
                return zzov.ACTIVE;
            case ACTIVE_DEFAULT_KEY:
                return zzov.ACTIVE_DEFAULT_KEY;
            case ACTIVE_PER_USER:
                return zzov.ACTIVE_PER_USER;
            case UNRECOGNIZED:
                return zzov.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzquVar)));
        }
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzov zzovVar = (zzov) obj;
        switch (zzovVar) {
            case ENCRYPTION_STATUS_UNSPECIFIED:
                return zzqu.ENCRYPTION_STATUS_UNSPECIFIED;
            case UNSUPPORTED:
                return zzqu.UNSUPPORTED;
            case INACTIVE:
                return zzqu.INACTIVE;
            case ACTIVATING:
                return zzqu.ACTIVATING;
            case ACTIVE:
                return zzqu.ACTIVE;
            case ACTIVE_DEFAULT_KEY:
                return zzqu.ACTIVE_DEFAULT_KEY;
            case ACTIVE_PER_USER:
                return zzqu.ACTIVE_PER_USER;
            case UNRECOGNIZED:
                return zzqu.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzovVar)));
        }
    }
}
