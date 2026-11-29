package com.oplus.otaui.web.js;

import com.oplus.otaui.activity.AppointmentActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f8340b;

    public /* synthetic */ e(h hVar, int i9) {
        this.f8339a = i9;
        this.f8340b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8339a) {
            case 0:
                AppointmentActivity appointmentActivity = this.f8340b.f8346b;
                appointmentActivity.y0(0);
                appointmentActivity.getWindow().setNavigationBarContrastEnforced(false);
                break;
            default:
                AppointmentActivity appointmentActivity2 = this.f8340b.f8346b;
                appointmentActivity2.y0(appointmentActivity2.f8204e0);
                break;
        }
    }
}
