package h5;

import androidx.appcompat.widget.c0;
import com.google.android.managementapi.device.model.DeviceSettings$EncryptionStatus;
import com.google.android.managementapi.device.model.DeviceSettings$GooglePlayProtectVerifyAppsState;
import com.google.android.managementapi.device.model.DeviceSettings$ScreenLockComplexity;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceSettings$ScreenLockComplexity f9478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9479b;
    public final DeviceSettings$EncryptionStatus c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DeviceSettings$GooglePlayProtectVerifyAppsState f9480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9481f;

    public x(DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity, b bVar, DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus, b bVar2, DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState, b bVar3) {
        this.f9478a = deviceSettings$ScreenLockComplexity;
        this.f9479b = bVar;
        this.c = deviceSettings$EncryptionStatus;
        this.d = bVar2;
        this.f9480e = deviceSettings$GooglePlayProtectVerifyAppsState;
        this.f9481f = bVar3;
    }

    public static c0 a() {
        c0 c0Var = new c0();
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity = DeviceSettings$ScreenLockComplexity.COMPLEXITY_UNSPECIFIED;
        if (deviceSettings$ScreenLockComplexity == null) {
            throw new NullPointerException("Null screenLockComplexity");
        }
        c0Var.f716a = deviceSettings$ScreenLockComplexity;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus = DeviceSettings$EncryptionStatus.ENCRYPTION_STATUS_UNSPECIFIED;
        if (deviceSettings$EncryptionStatus == null) {
            throw new NullPointerException("Null encryptionStatus");
        }
        c0Var.c = deviceSettings$EncryptionStatus;
        DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState = DeviceSettings$GooglePlayProtectVerifyAppsState.GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED;
        if (deviceSettings$GooglePlayProtectVerifyAppsState == null) {
            throw new NullPointerException("Null googlePlayProtectVerifyAppsState");
        }
        c0Var.f718e = deviceSettings$GooglePlayProtectVerifyAppsState;
        return c0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f9478a.equals(xVar.f9478a)) {
                b bVar = xVar.f9479b;
                b bVar2 = this.f9479b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    if (this.c.equals(xVar.c)) {
                        b bVar3 = xVar.d;
                        b bVar4 = this.d;
                        if (bVar4 != null ? bVar4.equals(bVar3) : bVar3 == null) {
                            if (this.f9480e.equals(xVar.f9480e)) {
                                b bVar5 = xVar.f9481f;
                                b bVar6 = this.f9481f;
                                if (bVar6 != null ? bVar6.equals(bVar5) : bVar5 == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9478a.hashCode() ^ 1000003;
        b bVar = this.f9479b;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        b bVar2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ (bVar2 == null ? 0 : bVar2.hashCode())) * 1000003) ^ this.f9480e.hashCode()) * 1000003;
        b bVar3 = this.f9481f;
        return iHashCode3 ^ (bVar3 != null ? bVar3.hashCode() : 0);
    }

    public final String toString() {
        String string = this.f9478a.toString();
        String strValueOf = String.valueOf(this.f9479b);
        String string2 = this.c.toString();
        String strValueOf2 = String.valueOf(this.d);
        String string3 = this.f9480e.toString();
        String strValueOf3 = String.valueOf(this.f9481f);
        StringBuilder sbL = dc.a.l("DeviceSettings{screenLockComplexity=", string, ", internalScreenLockComplexityMetadata=", strValueOf, ", encryptionStatus=");
        dc.a.s(sbL, string2, ", internalEncryptionStatusMetadata=", strValueOf2, ", googlePlayProtectVerifyAppsState=");
        return dc.a.i(sbL, string3, ", internalGooglePlayProtectVerifyAppsStateMetadata=", strValueOf3, "}");
    }
}
