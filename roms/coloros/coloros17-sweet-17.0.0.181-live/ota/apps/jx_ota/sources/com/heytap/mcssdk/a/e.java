package com.heytap.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushManager;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.mode.SptDataMessage;
import com.heytap.mcssdk.utils.CryptoUtil;
import com.heytap.mcssdk.utils.LogUtil;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {
    @Override // com.heytap.mcssdk.a.d
    public final Message a(Context context, int i9, Intent intent) {
        if (4103 != i9) {
            return null;
        }
        Message messageA = a(intent);
        PushManager.statisticMessage(context, (SptDataMessage) messageA, PushManager.EVENT_ID_PUSH_TRANSMIT);
        return messageA;
    }

    @Override // com.heytap.mcssdk.a.c
    public final Message a(Intent intent) {
        try {
            SptDataMessage sptDataMessage = new SptDataMessage();
            sptDataMessage.setMessageID(Integer.parseInt(CryptoUtil.desDecrypt(intent.getStringExtra(Message.MESSAGE_ID))));
            sptDataMessage.setTaskID(CryptoUtil.desDecrypt(intent.getStringExtra(Message.TASK_ID)));
            sptDataMessage.setAppPackage(CryptoUtil.desDecrypt(intent.getStringExtra("appPackage")));
            sptDataMessage.setContent(CryptoUtil.desDecrypt(intent.getStringExtra("content")));
            sptDataMessage.setDescription(CryptoUtil.desDecrypt(intent.getStringExtra(Message.DESCRIPTION)));
            sptDataMessage.setAppID(CryptoUtil.desDecrypt(intent.getStringExtra(Message.APP_ID)));
            sptDataMessage.setGlobalID(CryptoUtil.desDecrypt(intent.getStringExtra(Message.GLOBAL_ID)));
            return sptDataMessage;
        } catch (Exception e3) {
            LogUtil.d("OnHandleIntent--" + e3.getMessage());
            return null;
        }
    }
}
