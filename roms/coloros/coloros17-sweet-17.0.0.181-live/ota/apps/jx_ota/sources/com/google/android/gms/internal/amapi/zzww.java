package com.google.android.gms.internal.amapi;

import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentResponse;
import kotlin.jvm.internal.j;
import l5.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzww {
    public static final zzzp zza(c cVar) {
        j.g(cVar, "<this>");
        throw null;
    }

    public static final zzcay zzb(PrepareEnvironmentResponse prepareEnvironmentResponse) {
        zzcbe zzcbeVar;
        j.g(prepareEnvironmentResponse, "<this>");
        zzcdq zzcdqVarZza = zzcdp.zza(zzcay.zzc());
        switch (prepareEnvironmentResponse.f5009a) {
            case 4:
                zzcbeVar = zzcbe.INSTALL_UNRECOVERABLE_FAILURE;
                break;
            case 5:
                zzcbeVar = zzcbe.INSTALL_RECOVERABLE_FAILURE;
                break;
            case 6:
                zzcbeVar = zzcbe.UPDATE_UNRECOVERABLE_FAILURE;
                break;
            case 7:
                zzcbeVar = zzcbe.UPDATE_RECOVERABLE_FAILURE;
                break;
            case 8:
                zzcbeVar = zzcbe.GMSCORE_INVALID_ARGUMENT_DEVICE_POLICY_OPERATION_ERROR;
                break;
            case 9:
                zzcbeVar = zzcbe.INSTALL_CONSENT_DECLINED_ERROR;
                break;
            case 10:
                zzcbeVar = zzcbe.INSTALL_CONSENT_DISMISSED_ERROR;
                break;
            default:
                zzcbeVar = zzcbe.GMSCORE_RESPONSE_UNRECOGNIZED;
                break;
        }
        zzcdqVarZza.zzb(zzcbeVar);
        return zzcdqVarZza.zza();
    }
}
