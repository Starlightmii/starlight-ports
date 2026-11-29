package jd;

import android.content.DialogInterface;
import com.oplus.otaui.activity.AppointmentActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppointmentActivity f10476b;

    public /* synthetic */ k(AppointmentActivity appointmentActivity, int i9) {
        this.f10475a = i9;
        this.f10476b = appointmentActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f10475a) {
            case 0:
                this.f10476b.I.a("javascript:cancleAction()");
                break;
            default:
                this.f10476b.I.a("javascript:handlRemainNone()");
                break;
        }
    }
}
