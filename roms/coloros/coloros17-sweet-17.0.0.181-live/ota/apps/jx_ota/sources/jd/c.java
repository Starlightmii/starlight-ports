package jd;

import com.oplus.otaui.activity.AppointmentActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppointmentActivity f10457b;

    public /* synthetic */ c(AppointmentActivity appointmentActivity, int i9) {
        this.f10456a = i9;
        this.f10457b = appointmentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppointmentActivity appointmentActivity = this.f10457b;
        switch (this.f10456a) {
            case 0:
                if (appointmentActivity.I.f13070a != null) {
                    appointmentActivity.S.sendEmptyMessageDelayed(102, 2000L);
                    appointmentActivity.I.f13070a.evaluateJavascript("javascript:loadAgreementUrlFinish()", new h(appointmentActivity));
                }
                break;
            default:
                int i9 = AppointmentActivity.m0;
                o9.e eVarK0 = appointmentActivity.k0();
                if (eVarK0 != null) {
                    eVarK0.i0();
                }
                appointmentActivity.v0();
                break;
        }
    }
}
