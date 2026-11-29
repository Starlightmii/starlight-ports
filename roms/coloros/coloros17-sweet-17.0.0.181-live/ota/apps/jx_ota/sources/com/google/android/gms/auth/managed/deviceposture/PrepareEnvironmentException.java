package com.google.android.gms.auth.managed.deviceposture;

import androidx.view.e;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/android/gms/auth/managed/deviceposture/PrepareEnvironmentException;", "Lcom/google/android/gms/common/api/ApiException;", ClientDataEntity.COL_STATUS, "Lcom/google/android/gms/common/api/Status;", DrsTrackProvider.BUNDLE_KEY_RESPONSE, "Lcom/google/android/gms/auth/managed/deviceposture/PrepareEnvironmentResponse;", "<init>", "(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/auth/managed/deviceposture/PrepareEnvironmentResponse;)V", "getResponse", "()Lcom/google/android/gms/auth/managed/deviceposture/PrepareEnvironmentResponse;", "toString", "", "java.com.google.android.gmscore.integ.client.auth_managed.deviceposture_device_posture"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrepareEnvironmentException extends ApiException {
    private final PrepareEnvironmentResponse zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrepareEnvironmentException(Status status, PrepareEnvironmentResponse response) {
        super(status);
        j.g(status, "status");
        j.g(response, "response");
        this.zza = response;
    }

    /* JADX INFO: renamed from: getResponse, reason: from getter */
    public final PrepareEnvironmentResponse getZza() {
        return this.zza;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sbU = e.u(super.toString(), " response: ");
        sbU.append(this.zza);
        return sbU.toString();
    }
}
