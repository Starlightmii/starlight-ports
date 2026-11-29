package com.heytap.mcssdk.e;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d {
    public static List<f7.a> a(Context context, Intent intent) {
        int i7;
        f7.a aVarA;
        if (intent == null) {
            return null;
        }
        try {
            i7 = Integer.parseInt(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(com.heytap.mcssdk.constant.b.f5034b)));
        } catch (Exception e10) {
            com.heytap.mcssdk.utils.d.e("MessageParser--getMessageByIntent--Exception:" + e10.getMessage());
            i7 = 4096;
        }
        com.heytap.mcssdk.utils.d.b("MessageParser--getMessageByIntent--type:" + i7);
        ArrayList arrayList = new ArrayList();
        for (d dVar : PushService.getInstance().getParsers()) {
            if (dVar != null && (aVarA = dVar.a(context, i7, intent)) != null) {
                arrayList.add(aVarA);
            }
        }
        return arrayList;
    }

    public abstract f7.a a(Intent intent, int i7);
}
