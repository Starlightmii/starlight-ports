package com.oplus.ota.query;

import android.content.Context;
import android.os.Message;
import com.oplus.ota.OTAApplication;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import n8.l;
import okhttp3.k0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.oplus.ota.service.i f8081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8082b;
    public final String c;

    public e(Context context, com.oplus.ota.service.i iVar, String str) {
        this.f8081a = iVar;
        this.f8082b = context;
        this.c = str;
    }

    public final void a(int i9, JSONObject jSONObject) {
        com.oplus.ota.service.i iVar = this.f8081a;
        Message messageObtainMessage = iVar.obtainMessage(13004);
        if (jSONObject != null) {
            messageObtainMessage.getData().putString("accountInfo", jSONObject.toString());
        }
        messageObtainMessage.getData().putInt("responseCode", i9);
        iVar.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0097 A[Catch: IOException -> 0x006e, TryCatch #0 {IOException -> 0x006e, blocks: (B:7:0x002a, B:9:0x0042, B:10:0x0057, B:12:0x0064, B:21:0x0097, B:22:0x009b, B:17:0x0071, B:18:0x0081), top: B:26:0x002a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x009b A[Catch: IOException -> 0x006e, TRY_LEAVE, TryCatch #0 {IOException -> 0x006e, blocks: (B:7:0x002a, B:9:0x0042, B:10:0x0057, B:12:0x0064, B:21:0x0097, B:22:0x009b, B:17:0x0071, B:18:0x0081), top: B:26:0x002a, inners: #1 }] */
    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        Context context = this.f8082b;
        int iOptInt = 0;
        if (!hg.c.E(context)) {
            a(0, null);
            return;
        }
        try {
            k0 k0VarF = ((okhttp3.internal.connection.i) OTAApplication.d().newBuilder().callTimeout(10L, TimeUnit.SECONDS).build().newCall(i.j(context, this.c))).f();
            if (k0VarF.b() == 200) {
                String strE = k0VarF.f12211g.e();
                l.c("e", "getAccountInfo response: " + strE);
                try {
                    JSONObject jSONObject2 = new JSONObject(strE);
                    iOptInt = jSONObject2.optInt("responseCode");
                    if (iOptInt == 200) {
                        jSONObject = new JSONObject(v6.a.a(jSONObject2));
                    }
                } catch (JSONException e3) {
                    l.c("e", "getAccountInfo JSONException : " + e3);
                }
                if (jSONObject != null) {
                    a(iOptInt, jSONObject);
                } else {
                    a(iOptInt, null);
                }
            }
            l.c("e", "getAccountInfo response.code() " + k0VarF.b());
            jSONObject = null;
            if (jSONObject != null) {
                a(iOptInt, jSONObject);
            } else {
                a(iOptInt, null);
            }
        } catch (IOException e10) {
            l.c("e", "getAccountInfo IOException : " + e10);
            a(iOptInt, null);
        }
    }
}
