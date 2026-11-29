package jd;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10465a;

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f10465a) {
            case 0:
                dc.a.p("onReceiveValue ,call notifyH5DetectState! value = ", (String) obj, "AppointmentActivity");
                break;
            case 1:
                dc.a.p("onReceiveValue ,call setScreen! value = ", (String) obj, "AppointmentActivity");
                break;
            case 2:
                dc.a.p("call setScreen value = ", (String) obj, "ContributorsListActivity");
                break;
            case 3:
                dc.a.p("onReceiveValue ,call exitCssFullscreen! value = ", (String) obj, "DescriptionActivity");
                break;
            case 4:
                dc.a.p("onReceiveValue ,call setScreen! value = ", (String) obj, "DescriptionActivity");
                break;
            case 5:
                dc.a.p("onReceiveValue ,call setScreen! value = ", (String) obj, "UpgradeInviteActivity");
                break;
            case 6:
                dc.a.p("onReceiveValue ,call setScreen! value = ", (String) obj, "FragmentBusy");
                break;
            case 7:
                dc.a.p("onReceiveValue ,call updateButton! value = ", (String) obj, "FragmentBusy");
                break;
            default:
                dc.a.p("onReceiveValue ,call setScreen! value = ", (String) obj, "FragmentBusy");
                break;
        }
    }
}
