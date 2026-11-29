package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzwv extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzlv zzlvVar = (zzlv) obj;
        switch (zzlvVar) {
            case ROLE_TYPE_UNSPECIFIED:
                return zzlj.ROLE_TYPE_UNSPECIFIED;
            case COMPANION_APP:
                return zzlj.COMPANION_APP;
            case MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE:
                return zzlj.MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE;
            case IDENTITY_PROVIDER:
                return zzlj.IDENTITY_PROVIDER;
            case SECURITY_TOOL:
                return zzlj.SECURITY_TOOL;
            case DEVICE_POLICY_CONTROLLER:
                return zzlj.DEVICE_POLICY_CONTROLLER;
            case KIOSK:
                return zzlj.KIOSK;
            case SYSTEM_HEALTH_MONITORING:
                return zzlj.SYSTEM_HEALTH_MONITORING;
            case UNRECOGNIZED:
                return zzlj.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzlvVar)));
        }
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzlj zzljVar = (zzlj) obj;
        switch (zzljVar) {
            case ROLE_TYPE_UNSPECIFIED:
                return zzlv.ROLE_TYPE_UNSPECIFIED;
            case COMPANION_APP:
                return zzlv.COMPANION_APP;
            case MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE:
                return zzlv.MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE;
            case IDENTITY_PROVIDER:
                return zzlv.IDENTITY_PROVIDER;
            case SECURITY_TOOL:
                return zzlv.SECURITY_TOOL;
            case DEVICE_POLICY_CONTROLLER:
                return zzlv.DEVICE_POLICY_CONTROLLER;
            case KIOSK:
                return zzlv.KIOSK;
            case SYSTEM_HEALTH_MONITORING:
                return zzlv.SYSTEM_HEALTH_MONITORING;
            case UNRECOGNIZED:
                return zzlv.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzljVar)));
        }
    }
}
