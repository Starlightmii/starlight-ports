package com.heytap.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.utils.CryptoUtil;
import com.heytap.mcssdk.utils.LogUtil;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    @Override // com.heytap.mcssdk.a.d
    public final Message a(Context context, int i9, Intent intent) {
        if (4105 == i9) {
            return a(intent);
        }
        return null;
    }

    @Override // com.heytap.mcssdk.a.c
    public final Message a(Intent intent) {
        try {
            CommandMessage commandMessage = new CommandMessage();
            commandMessage.setCommand(Integer.parseInt(CryptoUtil.desDecrypt(intent.getStringExtra(CommandMessage.COMMAND))));
            commandMessage.setResponseCode(Integer.parseInt(CryptoUtil.desDecrypt(intent.getStringExtra(CommandMessage.CODE))));
            commandMessage.setContent(CryptoUtil.desDecrypt(intent.getStringExtra("content")));
            commandMessage.setAppKey(CryptoUtil.desDecrypt(intent.getStringExtra(CommandMessage.APP_KEY)));
            commandMessage.setAppSecret(CryptoUtil.desDecrypt(intent.getStringExtra(CommandMessage.APP_SECRET)));
            commandMessage.setAppPackage(CryptoUtil.desDecrypt(intent.getStringExtra("appPackage")));
            LogUtil.d("OnHandleIntent-message:" + commandMessage.toString());
            return commandMessage;
        } catch (Exception e3) {
            LogUtil.d("OnHandleIntent--" + e3.getMessage());
            return null;
        }
    }
}
