package com.heytap.mcssdk.e;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends c {
    @Override // com.heytap.mcssdk.e.d
    public f7.a a(Context context, int i7, Intent intent) {
        if (4103 != i7 && 4098 != i7 && 4108 != i7) {
            return null;
        }
        f7.a aVarA = a(intent, i7);
        com.heytap.mcssdk.g.a.a(context, com.heytap.mcssdk.constant.c.a.f5058b, (f7.b) aVarA);
        return aVarA;
    }

    @Override // com.heytap.mcssdk.e.c
    public f7.a a(Intent intent, int i7) {
        try {
            f7.b bVar = new f7.b();
            bVar.f5692m = "";
            bVar.f5690k = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5035c));
            bVar.f5692m = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.d));
            bVar.E = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5039h));
            bVar.f5691l = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5036e));
            bVar.f5693n = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5037f));
            bVar.f5694o = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5038g));
            bVar.f5695p = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5040i));
            String strD = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.j));
            int i10 = 0;
            bVar.f5696q = TextUtils.isEmpty(strD) ? 0 : Integer.parseInt(strD);
            com.heytap.mcssdk.utils.b.d(intent.getStringExtra("miniProgramPkg"));
            bVar.f5701v = i7;
            bVar.f5698s = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5041k));
            bVar.f5699t = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5042l));
            String strD2 = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5043m));
            bVar.f5700u = strD2;
            String strA = a(strD2);
            if (!TextUtils.isEmpty(strA)) {
                i10 = Integer.parseInt(strA);
            }
            bVar.f5697r = i10;
            bVar.f5702w = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5044n));
            bVar.f5703x = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5049s));
            bVar.f5704y = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5050t));
            bVar.f5705z = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5045o));
            bVar.A = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5046p));
            bVar.B = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5047q));
            bVar.C = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5048r));
            bVar.D = com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5051u));
            return bVar;
        } catch (Exception e10) {
            com.heytap.mcssdk.utils.d.b("OnHandleIntent--" + e10.getMessage());
            return null;
        }
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new JSONObject(str).optString(com.heytap.mcssdk.constant.b.f5052v);
        } catch (JSONException e10) {
            com.heytap.mcssdk.utils.d.b(e10.getMessage());
            return "";
        }
    }
}
