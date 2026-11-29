package ad;

import a8.d;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.ota.push.OtaPushService;
import hd.g;
import java.lang.ref.WeakReference;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OtaPushService f234b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(OtaPushService otaPushService, Looper looper, OtaPushService otaPushService2) {
        super(looper);
        this.f234b = otaPushService;
        this.f233a = new WeakReference(otaPushService2);
    }

    /* JADX INFO: Removed unreachable split cross block B:33:0x00c5 */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        WeakReference weakReference = this.f233a;
        OtaPushService otaPushService = (OtaPushService) weakReference.get();
        if (otaPushService == null) {
            return;
        }
        Bundle data = message.getData();
        String string = data.getString("pushData", "");
        String string2 = data.getString("messageId", "");
        if (TextUtils.isEmpty(string)) {
            l.c("OtaPushService", "encryptString is empty, return!");
            d.z((Context) weakReference.get(), d.h((Context) weakReference.get(), "CLIENT_FAIL", string2, -30));
            return;
        }
        if (message.what == 1) {
            try {
                JSONObject jSONObjectR = dd.a.r(string);
                if (jSONObjectR != null) {
                    l.c("OtaPushService", "show the push json: pushID = " + string2 + ", " + jSONObjectR.toString());
                    d dVar = this.f234b.c;
                    dVar.getClass();
                    try {
                        g gVarT = dVar.t(string2, jSONObjectR);
                        if (gVarT == null) {
                            l.c("OtaPushHelper", "jsonObject don`t suit with the phone, return");
                        } else {
                            dVar.m(gVarT, string2);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } else {
                    l.c("OtaPushService", "json object is null!");
                    d.z((Context) weakReference.get(), d.h((Context) weakReference.get(), "CLIENT_FAIL", string2, -30));
                }
            } catch (Exception e10) {
                d.z((Context) weakReference.get(), d.h((Context) weakReference.get(), "CLIENT_FAIL", string2, -20));
                e10.printStackTrace();
            }
        } else {
            l.c("OtaPushService", "this is not a spt msg!");
        }
        otaPushService.stopSelf();
    }
}
