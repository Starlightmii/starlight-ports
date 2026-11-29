package com.heytap.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushManager;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.utils.CryptoUtil;
import com.heytap.mcssdk.utils.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d {
    public static List<Message> a(Context context, Intent intent) {
        int i9;
        Message messageA;
        if (intent == null) {
            return null;
        }
        try {
            i9 = Integer.parseInt(CryptoUtil.desDecrypt(intent.getStringExtra(Message.TYPE)));
        } catch (Exception e3) {
            LogUtil.e("MessageParser--getMessageByIntent--Exception:" + e3.getMessage());
            i9 = 4096;
        }
        LogUtil.d("MessageParser--getMessageByIntent--type:" + i9);
        ArrayList arrayList = new ArrayList();
        for (d dVar : PushManager.getInstance().getParsers()) {
            if (dVar != null && (messageA = dVar.a(context, i9, intent)) != null) {
                arrayList.add(messageA);
            }
        }
        return arrayList;
    }

    public abstract Message a(Intent intent);
}
