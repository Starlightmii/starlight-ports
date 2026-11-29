package w4;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.google.android.gms.common.internal.b {
    @Override // com.google.android.gms.common.api.c
    public final int e() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* bridge */ /* synthetic */ IInterface n(IBinder iBinder) {
        j.g(iBinder, "iBinder");
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.managed.deviceposture.internal.IDeviceSecurityPostureService");
        return iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new d(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Feature[] o() {
        return new Feature[]{h.f13526a};
    }

    @Override // com.google.android.gms.common.internal.b
    public final String r() {
        return "com.google.android.gms.auth.managed.deviceposture.internal.IDeviceSecurityPostureService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String s() {
        return "com.google.android.gms.auth.managed.START_DEVICE_POSTURE_SERVICE";
    }

    @Override // com.google.android.gms.common.internal.b
    public final boolean t() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.b
    public final boolean u() {
        return true;
    }
}
