package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzne extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrj zzrjVar = (zzrj) obj;
        switch (zzrjVar) {
            case ISSUE_TYPE_UNSPECIFIED:
                return zzpk.ISSUE_TYPE_UNSPECIFIED;
            case PERMISSION_ISSUE:
                return zzpk.PERMISSION_ISSUE;
            case UNSUPPORTED_ON_CURRENT_VERSION:
                return zzpk.UNSUPPORTED_ON_CURRENT_VERSION;
            case CACHED_DATA_USED:
                return zzpk.CACHED_DATA_USED;
            case INTERNAL_ERROR:
                return zzpk.INTERNAL_ERROR;
            case SIGNAL_UNDETERMINED:
                return zzpk.SIGNAL_UNDETERMINED;
            case UNRECOGNIZED:
                return zzpk.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzrjVar)));
        }
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpk zzpkVar = (zzpk) obj;
        switch (zzpkVar) {
            case ISSUE_TYPE_UNSPECIFIED:
                return zzrj.ISSUE_TYPE_UNSPECIFIED;
            case PERMISSION_ISSUE:
                return zzrj.PERMISSION_ISSUE;
            case UNSUPPORTED_ON_CURRENT_VERSION:
                return zzrj.UNSUPPORTED_ON_CURRENT_VERSION;
            case CACHED_DATA_USED:
                return zzrj.CACHED_DATA_USED;
            case INTERNAL_ERROR:
                return zzrj.INTERNAL_ERROR;
            case SIGNAL_UNDETERMINED:
                return zzrj.SIGNAL_UNDETERMINED;
            case UNRECOGNIZED:
                return zzrj.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzpkVar)));
        }
    }
}
