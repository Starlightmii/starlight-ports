package jd;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.ota.service.IOTAUICtrl;
import com.oplus.otaui.activity.AppointmentActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppointmentActivity f10474a;

    public j(AppointmentActivity appointmentActivity) {
        this.f10474a = appointmentActivity;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IOTAUICtrl iOTAUICtrlAsInterface = IOTAUICtrl.Stub.asInterface(iBinder);
        AppointmentActivity appointmentActivity = this.f10474a;
        appointmentActivity.f8208i0 = iOTAUICtrlAsInterface;
        try {
            iOTAUICtrlAsInterface.registerRecruitObserver(appointmentActivity.hashCode(), appointmentActivity.f8210k0);
        } catch (RemoteException e3) {
            n8.l.c("AppointmentActivity", e3.getMessage());
        }
        String str = (String) appointmentActivity.G.get(1000);
        if (str == null || str.isEmpty()) {
            return;
        }
        if (str.equals("cache_query_account_info")) {
            appointmentActivity.i();
        } else if (str.equals("cache_query_recruit_info")) {
            appointmentActivity.w();
        }
        appointmentActivity.G.clear();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        n8.l.c("AppointmentActivity", "onServiceDisconnected");
        AppointmentActivity appointmentActivity = this.f10474a;
        appointmentActivity.f8208i0 = null;
        appointmentActivity.r0();
    }
}
