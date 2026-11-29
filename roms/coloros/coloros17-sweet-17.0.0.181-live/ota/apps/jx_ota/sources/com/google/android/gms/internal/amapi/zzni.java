package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzni extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrw zzrwVar = (zzrw) obj;
        switch (zzrwVar) {
            case SECURITY_PATCH_COMPONENT_UNSPECIFIED:
                return zzpx.SECURITY_PATCH_COMPONENT_UNSPECIFIED;
            case SYSTEM:
                return zzpx.SYSTEM;
            case SYSTEM_MODULES:
                return zzpx.SYSTEM_MODULES;
            case VENDOR:
                return zzpx.VENDOR;
            case KERNEL:
                return zzpx.KERNEL;
            case WEBVIEW:
                return zzpx.WEBVIEW;
            case UNRECOGNIZED:
                return zzpx.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzrwVar)));
        }
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpx zzpxVar = (zzpx) obj;
        switch (zzpxVar) {
            case SECURITY_PATCH_COMPONENT_UNSPECIFIED:
                return zzrw.SECURITY_PATCH_COMPONENT_UNSPECIFIED;
            case SYSTEM:
                return zzrw.SYSTEM;
            case SYSTEM_MODULES:
                return zzrw.SYSTEM_MODULES;
            case VENDOR:
                return zzrw.VENDOR;
            case KERNEL:
                return zzrw.KERNEL;
            case WEBVIEW:
                return zzrw.WEBVIEW;
            case UNRECOGNIZED:
                return zzrw.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzpxVar)));
        }
    }
}
