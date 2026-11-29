package com.oplus.ota.push;

import a8.d;
import ad.b;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.HandlerThread;
import androidx.view.e;
import com.heytap.mcssdk.AppPushService;
import com.heytap.mcssdk.mode.AppMessage;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.mode.SptDataMessage;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class OtaPushService extends AppPushService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f8062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerThread f8063b;
    public d c;

    public final void a(String str, Message message) {
        StringBuilder sbV = e.v("encryptString:", str, " object: ");
        sbV.append(message.getClass());
        l.c("OtaPushService", sbV.toString());
        android.os.Message message2 = new android.os.Message();
        if (!(message instanceof SptDataMessage)) {
            l.d("OtaPushService", "msg type not suit");
            d.z(this, d.h(this, "CLIENT_FAIL", "", -10));
            return;
        }
        message2.what = 1;
        String globalID = ((SptDataMessage) message).getGlobalID();
        Bundle bundle = new Bundle();
        bundle.putString("pushData", str);
        bundle.putString("messageId", globalID);
        message2.setData(bundle);
        this.f8062a.sendMessage(message2);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        l.c("OtaPushService", "onCreate");
        this.c = new d(getApplicationContext(), 1);
        HandlerThread handlerThread = new HandlerThread("OtaPushService", 10);
        this.f8063b = handlerThread;
        handlerThread.start();
        this.f8062a = new b(this, this.f8063b.getLooper(), this);
    }

    @Override // com.heytap.mcssdk.AppPushService, android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        l.c("OtaPushService", "onStartCommand");
        return super.onStartCommand(intent, i9, i10);
    }

    @Override // com.heytap.mcssdk.AppPushService, com.heytap.mcssdk.callback.MessageCallback
    public final void processMessage(Context context, AppMessage appMessage) {
        super.processMessage(context, appMessage);
        l.c("OtaPushService", "encryptString: appMessage = " + appMessage.toString());
        a(appMessage.getContent(), appMessage);
    }

    @Override // com.heytap.mcssdk.AppPushService, com.heytap.mcssdk.callback.MessageCallback
    public final void processMessage(Context context, SptDataMessage sptDataMessage) {
        super.processMessage(context, sptDataMessage);
        l.c("OtaPushService", "encryptString: SptDataMessage = " + sptDataMessage.toString());
        a(sptDataMessage.getContent(), sptDataMessage);
    }

    @Override // com.heytap.mcssdk.AppPushService, com.heytap.mcssdk.callback.MessageCallback
    public final void processMessage(Context context, CommandMessage commandMessage) {
        super.processMessage(context, commandMessage);
        a(commandMessage.getContent(), commandMessage);
    }
}
