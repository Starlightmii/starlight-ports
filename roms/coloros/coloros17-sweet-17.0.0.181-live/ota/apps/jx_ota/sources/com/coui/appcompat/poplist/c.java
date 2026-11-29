package com.coui.appcompat.poplist;

import android.view.View;
import android.webkit.WebView;
import android.widget.Toast;
import com.oplus.ota.R;
import com.oplus.otaui.activity.AppointmentActivity;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3955a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3956b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3957e;

    public /* synthetic */ c(AppointmentActivity appointmentActivity, int i9, int i10, JSONObject jSONObject) {
        this.d = appointmentActivity;
        this.f3956b = i9;
        this.c = i10;
        this.f3957e = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f3957e;
        int i9 = this.c;
        int i10 = this.f3956b;
        Object obj2 = this.d;
        switch (this.f3955a) {
            case 0:
                d dVar = (d) ((ra.a) obj2).f12797a;
                if (dVar.f3967b) {
                    ((m) dVar.c).v((View) obj, i10, i9);
                }
                break;
            default:
                int i11 = AppointmentActivity.m0;
                AppointmentActivity appointmentActivity = (AppointmentActivity) obj2;
                appointmentActivity.getClass();
                if (i10 == -1 && i9 != -208) {
                    if (i9 == -203) {
                        n8.l.d("AppointmentActivity", "no need callback H5");
                        break;
                    } else if (i9 == 2440 || i9 == 2444) {
                        Toast.makeText(appointmentActivity.H, R.string.account_unable_auth_toast, 0).show();
                    } else {
                        Toast.makeText(appointmentActivity.H, R.string.account_auth_fail_toast, 0).show();
                    }
                }
                WebView webView = appointmentActivity.I.f13070a;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:setAccountInfo(" + ((JSONObject) obj) + ")", new jd.d(1));
                }
                break;
        }
    }

    public /* synthetic */ c(ra.a aVar, View view, int i9, int i10) {
        this.d = aVar;
        this.f3957e = view;
        this.f3956b = i9;
        this.c = i10;
    }
}
