package androidx.appcompat.app;

import android.view.LayoutInflater;
import android.window.OnBackInvokedCallback;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.DescriptionActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.OtaInstallCheckBaseActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutInflater.Factory2 f521b;

    public /* synthetic */ v(LayoutInflater.Factory2 factory2, int i9) {
        this.f520a = i9;
        this.f521b = factory2;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        LayoutInflater.Factory2 factory2 = this.f521b;
        switch (this.f520a) {
            case 0:
                ((f0) factory2).A();
                break;
            case 1:
                int i9 = AppointmentActivity.m0;
                AppointmentActivity appointmentActivity = (AppointmentActivity) factory2;
                appointmentActivity.z0();
                appointmentActivity.finish();
                break;
            case 2:
                int i10 = DescriptionActivity.U;
                DescriptionActivity descriptionActivity = (DescriptionActivity) factory2;
                descriptionActivity.getClass();
                n8.l.c("DescriptionActivity", "onBackPressed");
                if (descriptionActivity.K != null) {
                    n8.l.c("DescriptionActivity", "mIsVideoFullScreen : " + descriptionActivity.S);
                    if (descriptionActivity.S) {
                        descriptionActivity.S = false;
                        descriptionActivity.K.evaluateJavascript("javascript:exitCssFullscreen()", new jd.f(3));
                    }
                }
                descriptionActivity.finish();
                break;
            case 3:
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                ((EntryActivity) factory2).I0();
                break;
            default:
                ((OtaInstallCheckBaseActivity) factory2).finish();
                break;
        }
    }
}
