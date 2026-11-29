package jd;

import android.webkit.ValueCallback;
import com.oplus.otaui.activity.AppointmentActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppointmentActivity f10470a;

    public h(AppointmentActivity appointmentActivity) {
        this.f10470a = appointmentActivity;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        AppointmentActivity appointmentActivity = this.f10470a;
        appointmentActivity.S.removeMessages(102);
        n8.l.c("AppointmentActivity", "onReceiveValue ,call loadAgreementUrlFinish! value = " + str);
        androidx.appcompat.app.f fVar = appointmentActivity.S;
        if (str == null || str.equals("null")) {
            n8.l.c("AppointmentActivity", "No value returned from JavaScript.");
            fVar.sendEmptyMessage(102);
            return;
        }
        try {
            if (new JSONObject(str.replace("\"", "")).getBoolean("isFinish")) {
                return;
            }
            fVar.sendEmptyMessage(102);
        } catch (JSONException e3) {
            n8.l.e("AppointmentActivity", "JSON parsing error: " + e3.getMessage(), e3);
        }
    }
}
