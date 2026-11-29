package com.oplus.otaui.web.js;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.heytap.mcssdk.mode.CommandMessage;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.thirdkit.sdk.util.Constants;
import java.lang.ref.WeakReference;
import n8.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f8335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8336b;

    public static void a(b bVar, boolean z10, JSONObject jSONObject) {
        WeakReference weakReference = bVar.f8335a;
        if (weakReference == null || weakReference.get() == null) {
            l.d("JSCallback", "The WebView related to the JsCallback has been recycled!!!");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CommandMessage.CODE, !z10 ? 1 : 0);
            if (!z10 && !TextUtils.isEmpty(null)) {
                jSONObject3.putOpt("msg", null);
            }
            if (z10) {
                jSONObject3.putOpt("msg", TextUtils.isEmpty(null) ? Constants.REPAIR_RESULT_SUCCESS : null);
            }
            jSONObject2.putOpt(ClientDataEntity.COL_STATUS, jSONObject3);
            if (jSONObject != null) {
                jSONObject2.putOpt(ClientDataEntity.COL_DATA, jSONObject);
            }
        } catch (Exception e3) {
            l.d("JSCallback", "apply() Exception: " + e3);
        }
        String strM = androidx.view.e.m("javascript:RainbowBridge.onComplete(", bVar.f8336b, ", ", String.valueOf(jSONObject2), ");");
        l.h("JSCallback", strM, null);
        WeakReference weakReference2 = bVar.f8335a;
        if (weakReference2 != null) {
            sd.d dVar = (sd.d) weakReference2.get();
            if (sd.a.d == null) {
                synchronized (sd.a.class) {
                    try {
                        if (sd.a.d == null) {
                            sd.a.d = new sd.a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            sd.a aVar = sd.a.d;
            a5.e eVar = new a5.e(dVar, 13, strM, false);
            if (((Handler) aVar.f13067a) == null) {
                aVar.f13067a = new Handler(Looper.getMainLooper());
            }
            ((Handler) aVar.f13067a).postDelayed(eVar, 0L);
        }
    }
}
