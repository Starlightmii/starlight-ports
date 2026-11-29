package com.heytap.mcssdk.f;

import android.content.Context;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.constant.MessageConstant;
import com.heytap.mcssdk.utils.Utils;
import com.heytap.mcssdk.utils.d;
import com.heytap.mcssdk.utils.f;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {
    @Override // com.heytap.mcssdk.f.c
    public void a(Context context, f7.a aVar, d7.b bVar) {
        if (aVar != null && aVar.getType() == 4105) {
            final com.heytap.mcssdk.c.b bVar2 = (com.heytap.mcssdk.c.b) aVar;
            d.b("mcssdk-CallBackResultProcessor:" + bVar2.toString());
            f.a(new Runnable() { // from class: com.heytap.mcssdk.f.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(bVar2, PushService.getInstance());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.heytap.mcssdk.c.b bVar, PushService pushService) {
        if (bVar == null) {
            d.e("message is null , please check param of parseCommandMessage(2)");
        }
        if (pushService == null) {
            d.e("pushService is null , please check param of parseCommandMessage(2)");
            return;
        }
        if (pushService.getPushCallback() == null) {
            d.e("pushService.getPushCallback() is null , please check param of parseCommandMessage(2)");
            return;
        }
        int iE = bVar.e();
        if (iE == 12287) {
            d7.a pushCallback = pushService.getPushCallback();
            if (pushCallback != null) {
                ((h8.a) pushCallback).a(bVar.g(), bVar.f(), bVar.i(), bVar.h());
                return;
            }
            return;
        }
        if (iE == 12298) {
            d7.a pushCallback2 = pushService.getPushCallback();
            int iG = bVar.g();
            String strF = bVar.f();
            ((h8.a) pushCallback2).getClass();
            g0.a("PushCallBack", "onSetPushTime: responseCode=" + iG + ", time=" + strF);
            return;
        }
        if (iE == 12306) {
            d7.a pushCallback3 = pushService.getPushCallback();
            int iG2 = bVar.g();
            int i7 = Utils.parseInt(bVar.f());
            ((h8.a) pushCallback3).getClass();
            g0.a("PushCallBack", "onGetPushStatus: responseCode=" + iG2 + ", status=" + i7);
            return;
        }
        if (iE == 12309) {
            d7.a pushCallback4 = pushService.getPushCallback();
            int iG3 = bVar.g();
            int i10 = Utils.parseInt(bVar.f());
            ((h8.a) pushCallback4).getClass();
            g0.a("PushCallBack", "onGetNotificationStatus: responseCode=" + iG3 + ", status=" + i10);
            return;
        }
        if (iE == 12289) {
            if (bVar.g() == 0) {
                pushService.setRegisterID(bVar.f());
            }
            ((h8.a) pushService.getPushCallback()).b(bVar.g(), bVar.f(), bVar.i(), bVar.h());
            return;
        }
        if (iE == 12290) {
            ((h8.a) pushService.getPushCallback()).c(bVar.i(), bVar.g(), bVar.h());
            return;
        }
        switch (iE) {
            case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_OPEN /* 12316 */:
            case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_CLOSE /* 12317 */:
                pushService.getPushSetAppNotificationCallBack();
                break;
            case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_GET /* 12318 */:
                try {
                    Integer.parseInt(bVar.f());
                    break;
                } catch (Exception unused) {
                }
                pushService.getPushGetAppNotificationCallBack();
                break;
        }
    }
}
