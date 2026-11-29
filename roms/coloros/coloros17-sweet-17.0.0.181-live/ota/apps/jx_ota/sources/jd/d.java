package jd;

import android.webkit.ValueCallback;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10460a;

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        switch (this.f10460a) {
            case 0:
                int i9 = AppointmentActivity.m0;
                dc.a.p("onReceiveValue ,call refreshCheck! value = ", str, "AppointmentActivity");
                break;
            case 1:
                int i10 = AppointmentActivity.m0;
                dc.a.p("onReceiveValue ,call setAccountInfo! value = ", str, "AppointmentActivity");
                break;
            case 2:
                int i11 = AppointmentActivity.m0;
                dc.a.p("onReceiveValue ,call updateRecruitInfo! value = ", str, "AppointmentActivity");
                break;
            case 3:
                AtomicBoolean atomicBoolean = EntryActivity.r0;
                dc.a.p("onReceiveValue ,call notifyH5ExitFullScreen! value = ", str, "EntryActivity");
                break;
            case 4:
                AtomicBoolean atomicBoolean2 = EntryActivity.r0;
                dc.a.p("onReceiveValue ,call notifyH5EntryOTATheme! value = ", str, "EntryActivity");
                break;
            default:
                int i12 = FragmentBusy.N;
                dc.a.p("notifyH5OnResume ,call setScreen! value = ", str, "FragmentBusy");
                break;
        }
    }
}
