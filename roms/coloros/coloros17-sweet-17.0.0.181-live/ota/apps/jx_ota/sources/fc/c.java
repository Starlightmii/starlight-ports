package fc;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService("device_policy");
            if (devicePolicyManager == null) {
                return false;
            }
            return devicePolicyManager.isDeviceManaged();
        } catch (Exception e3) {
            l.i("OemSysUpdate/AMAPI", "OtaAmapiDevicePolicyGate.isDeviceManaged: " + e3);
            return false;
        }
    }
}
