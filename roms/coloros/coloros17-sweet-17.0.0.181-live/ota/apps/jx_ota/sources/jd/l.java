package jd;

import android.os.Message;
import com.oplus.ota.service.IRecruitObserver;
import com.oplus.otaui.activity.AppointmentActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends IRecruitObserver.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppointmentActivity f10477a;

    public l(AppointmentActivity appointmentActivity) {
        this.f10477a = appointmentActivity;
    }

    @Override // com.oplus.ota.service.IRecruitObserver
    public final void updateAccountInfo(String str, int i9) {
        AppointmentActivity appointmentActivity = this.f10477a;
        Message messageObtainMessage = appointmentActivity.S.obtainMessage(101);
        messageObtainMessage.getData().putString("accountInfo", str);
        messageObtainMessage.getData().putInt("responseCode", i9);
        appointmentActivity.S.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.ota.service.IRecruitObserver
    public final void updateRecruitInfo(String str) {
        AppointmentActivity appointmentActivity = this.f10477a;
        Message messageObtainMessage = appointmentActivity.S.obtainMessage(100);
        messageObtainMessage.getData().putString("recruitInfo", str);
        appointmentActivity.S.sendMessage(messageObtainMessage);
    }
}
