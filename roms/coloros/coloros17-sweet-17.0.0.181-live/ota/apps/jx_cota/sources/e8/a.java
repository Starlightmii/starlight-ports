package e8;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.R;
import com.oplus.cota.main.service.CotaService;
import java.util.ArrayList;
import r8.f0;
import r8.g0;
import r8.n0;
import r8.r;
import r8.s;
import z7.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        ArrayList<String> stringArrayList = ((Bundle) message.obj).getStringArrayList("modules_mount_result_info");
        String str = (stringArrayList == null || stringArrayList.isEmpty()) ? "my_carrier" : stringArrayList.get(0).split(",")[0];
        Message messageObtain = Message.obtain(message);
        int i7 = (messageObtain.what * 10) + messageObtain.arg1;
        if (i7 == 22) {
            f0.j(CotaApplication.f5245c).c();
            if ("my_company".equals(str)) {
                f0 f0VarJ = f0.j(CotaApplication.f5245c);
                f0VarJ.getClass();
                r rVarB = s.b();
                if (r8.a.i(rVarB)) {
                    g0.d("NotificationHelper", "cotaInfo is null return");
                } else {
                    Object[] objArr = {rVarB.f8620o, rVarB.f8619n};
                    Context context = f0VarJ.f8547a;
                    String string = context.getString(R.string.company_apps_update_success_title, objArr);
                    String string2 = context.getString(R.string.company_apps_update_success_content);
                    Notification.Builder style = new Notification.Builder(context, "notify_company_update").setAutoCancel(true).setContentTitle(string).setContentText(string2).setSmallIcon(R.drawable.notice_logo).setGroup("company_group").setStyle(new Notification.BigTextStyle().bigText(string2));
                    if (rVarB.f8618m == 1) {
                        style.addAction(new Notification.Action.Builder((Icon) null, context.getString(R.string.notice_button_restart_now), PendingIntent.getService(context, 2, new Intent("com.oplus.cota.COTA_SHOW_COMPANY_FORCE_REBOOT_DIALOG").setPackage("com.oplus.cota").setClass(context, CotaService.class).putExtra("button_click", "update_reboot"), 335544320)).build()).setOngoing(true).setAutoCancel(false);
                    }
                    f0VarJ.a("notify_company_update");
                    f0VarJ.w(style);
                    f0VarJ.d.notify(20230919, style.build());
                }
            } else {
                f0 f0VarJ2 = f0.j(CotaApplication.f5245c);
                Context context2 = f0VarJ2.f8547a;
                n0.f(context2).getClass();
                if (r8.a.K0()) {
                    g0.a("NotificationHelper", "we in the work profile, don`t notify!");
                } else {
                    Notification.Builder builder = new Notification.Builder(context2, "cota_notify_download_finish_channel_id");
                    String strReplace = String.format(context2.getString(R.string.install_finish), r8.a.P());
                    if (r8.a.J0() && !r8.a.p0(context2)) {
                        strReplace = strReplace.replace("Vodafone", "Carrier");
                    }
                    builder.setSmallIcon(R.drawable.notice_logo).setContentText(strReplace).setStyle(new Notification.BigTextStyle().bigText(strReplace));
                    builder.setChannelId("cota_notify_download_finish_channel_id");
                    Notification notificationBuild = builder.build();
                    notificationBuild.flags |= 16;
                    f0VarJ2.c();
                    f0VarJ2.d.notify(1988925, notificationBuild);
                }
            }
        } else if (i7 == 14) {
            h9.a.c(CotaApplication.f5245c.getContentResolver(), "pref.ota_trigger", "true");
            h9.a.c(CotaApplication.f5245c.getContentResolver(), "pref.ota_cota_pkg_name", ((Bundle) message.obj).getString("cota_packagename", ""));
        } else if (i7 == 31) {
            r8.a.q1(CotaApplication.f5245c, "true", ((Bundle) message.obj).getString("cotaRemoveRecord", ""));
        } else if (i7 == 32) {
            r8.a.q1(CotaApplication.f5245c, "false", ((Bundle) message.obj).getString("cotaRemoveRecord", ""));
        } else {
            e.k().c((messageObtain.what * 10) + messageObtain.arg1, str);
        }
        super.handleMessage(message);
    }
}
