package jd;

import android.util.ArrayMap;
import androidx.view.result.ActivityResult;
import com.oplus.otaui.activity.AppointmentActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements androidx.view.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppointmentActivity f10473a;

    public i(AppointmentActivity appointmentActivity) {
        this.f10473a = appointmentActivity;
    }

    @Override // androidx.view.result.a
    public final void onActivityResult(Object obj) {
        int i9 = ((ActivityResult) obj).f349a;
        AppointmentActivity appointmentActivity = this.f10473a;
        if (i9 == -1) {
            n8.l.c("AppointmentActivity", "Share successful.");
            a8.d dVar = appointmentActivity.d0;
            if (dVar != null) {
                com.oplus.otaui.web.js.h hVar = (com.oplus.otaui.web.js.h) dVar.c;
                hVar.f8348f.post(new com.oplus.otaui.web.js.f(dVar));
                ArrayMap arrayMap = (ArrayMap) dVar.f167b;
                arrayMap.put("isSuccess", "true");
                ed.a.H(hVar.f8345a, arrayMap);
            }
        } else {
            n8.l.c("AppointmentActivity", "Share cancelled or failed.");
            a8.d dVar2 = appointmentActivity.d0;
            if (dVar2 != null) {
                dVar2.w("Share cancelled or failed.");
            }
        }
        appointmentActivity.s0();
        appointmentActivity.d0 = null;
    }
}
