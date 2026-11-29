package hd;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.ota.R;
import java.net.Proxy;
import java.net.URI;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile g f9662j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9664b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f9667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f9668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f9669i;

    public /* synthetic */ g() {
        this.f9663a = 1;
    }

    public static g j(Context context) {
        if (f9662j == null) {
            synchronized (g.class) {
                try {
                    if (f9662j == null) {
                        f9662j = new g(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f9662j;
    }

    public void A() {
        n8.l.c("NotificationHelper", "NotificationHelper notifyInstallSuccess");
        Intent intent = new Intent("com.oplus.ota.MAIN");
        Context context = (Context) this.f9668h;
        Intent intentK = n8.g.K(context, intent);
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent2 = new Intent(intentK);
        intent2.setFlags(805306368);
        intent2.setPackage("com.oplus.ota");
        PendingIntent pendingIntentG = g(intent2, 268435456, true);
        Notification.Builder builderI = i(context);
        String string = context.getString(R.string.notify_installed_success_OS16);
        if (hg.c.B(context)) {
            builderI.setContentTitle(string).setContentText(context.getString(R.string.notify_system_optimization_content_OS12_new));
        } else {
            builderI.setContentTitle(string);
        }
        builderI.setPriority(1).setContentIntent(pendingIntentG);
        Intent intent3 = new Intent(intentK);
        intent3.setFlags(805306368);
        intent3.setPackage("com.oplus.ota");
        intent3.putExtra("button_click", "install_success_from_notification");
        intent3.putExtra("action_cancel_notification", true);
        builderI.addAction(new Notification.Action.Builder((Icon) null, context.getString(R.string.notify_installed_success_goto_main_page), PendingIntent.getActivity(context, 2, intent3, 335544320)).build());
        n8.g.D1();
        Notification notificationBuild = builderI.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void B() {
        E(20020402, "key_questionnaire_link", ((Context) this.f9668h).getString(R.string.questionnaire_new_user_content), "oplus.intent.action.NEW_USER_QUESTIONNAIRE_LATER", "oplus.intent.action.NEW_USER_QUESTIONNAIRE_JOIN", "key_questionnaire_alarm_delay_count");
    }

    public void C() {
        E(20250916, "key_phone_questionnaire_link", ((Context) this.f9668h).getString(R.string.questionnaire_phone_content), "oplus.intent.action.PHONE_QUESTIONNAIRE_LATER", "oplus.intent.action.PHONE_QUESTIONNAIRE_JOIN", "key_phone_questionnaire_alarm_delay_count");
    }

    public void D() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyProgress");
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyProgress");
        String string = ((Context) this.f9668h).getString(R.string.notify_downloading_title);
        if (((Notification.Builder) this.c) == null) {
            n8.l.c("NotificationHelper", "NotificationHelper initDownloadingNotification");
            Intent intentK = n8.g.K((Context) this.f9668h, new Intent("com.oplus.ota.MAIN"));
            if (intentK == null) {
                n8.l.c("NotificationHelper", "entry ui is not exist!!");
                return;
            }
            PendingIntent pendingIntentK = k();
            if (pendingIntentK == null) {
                return;
            }
            Notification.Builder builderH = h((Context) this.f9668h);
            this.c = builderH;
            builderH.setChannelId("ota_notify_new_channel_default_id");
            ((Notification.Builder) this.c).setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setContentIntent(pendingIntentK);
            Intent intent = new Intent(intentK);
            intent.setFlags(268435456);
            intent.putExtra("button_click", "download_stop");
            intent.setPackage("com.oplus.ota");
            ((Notification.Builder) this.c).addAction(new Notification.Action.Builder((Icon) null, ((Context) this.f9668h).getResources().getText(R.string.button_stop), PendingIntent.getActivity((Context) this.f9668h, 2, intent, 201326592)).build());
        }
        long jM = ic.b.f9933g.m();
        long jN = ic.b.f9933g.n();
        if (jN != 0) {
            float f3 = ((jM * 1.0f) / jN) * 100.0f;
            try {
                ((Notification.Builder) this.c).setProgress(100, (int) f3, false);
                String str = new DecimalFormat("##0.0").format(f3);
                if (n8.g.s(f3)) {
                    str = "99.9";
                }
                ((Notification.Builder) this.c).setContentTitle(string);
                ((Notification.Builder) this.c).setSubText(str + n8.g.s0((Context) this.f9668h));
            } catch (Exception e3) {
                n8.l.g("NotificationHelper", "updateProgress percent= " + e3.toString());
            }
        }
        n8.g.D1();
        Notification notificationBuild = ((Notification.Builder) this.c).build();
        notificationBuild.flags |= 32;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void E(int i9, String str, String str2, String str3, String str4, String str5) {
        dc.a.m(i9, "NotificationHelper notifyQuestionnaire for ", "NotificationHelper");
        if (TextUtils.isEmpty((String) ic.i.f9941f.l("", str))) {
            n8.l.c("NotificationHelper", "questionnaire link empty, return");
            return;
        }
        String string = ((Context) this.f9668h).getString(R.string.questionnaire_survey);
        if (TextUtils.equals(str, "key_questionnaire_link")) {
            string = ((Context) this.f9668h).getString(R.string.questionnaire_new_user_title);
        }
        Notification.Builder builderH = h((Context) this.f9668h);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", string);
        builderH.setPriority(1).setContentTitle(str2).setSmallIcon(R.drawable.new_user_questionnaier_logo).setTicker(string).addExtras(bundle);
        if (ic.i.f9941f.e(0, str5) == 0) {
            Intent intent = new Intent(str3);
            intent.setPackage("com.oplus.ota");
            builderH.addAction(new Notification.Action.Builder((Icon) null, ((Context) this.f9668h).getString(R.string.dialog_btn_later), PendingIntent.getBroadcast((Context) this.f9668h, 0, intent, 335544320)).build());
        }
        Intent intent2 = new Intent(str4);
        intent2.setPackage("com.oplus.ota");
        PendingIntent broadcast = PendingIntent.getBroadcast((Context) this.f9668h, 0, intent2, 335544320);
        builderH.addAction(new Notification.Action.Builder((Icon) null, ((Context) this.f9668h).getString(R.string.questionnaire_new_user_participate_now), broadcast).build());
        builderH.setContentIntent(broadcast);
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(i9, notificationBuild);
    }

    public void F() {
        if (dd.a.A((Context) this.f9668h) <= 0) {
            n8.l.i("NotificationHelper", "notifyStartOtaQuestionnaire no need notify");
            return;
        }
        Settings.Secure.putInt(((Context) this.f9668h).getContentResolver(), "settings_need_start_ota_questionnaire", 0);
        ic.i.f9941f.p("questionnaire_has_showed_" + n8.h.x(), true);
        Intent intentK = n8.g.K((Context) this.f9668h, new Intent("oplus.intent.action.START_OTA_QUESTIONNAIRE"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "notifyStartOtaQuestionnaire entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(268435456);
        intent.setPackage("com.oplus.ota");
        Notification.Builder builderH = h((Context) this.f9668h);
        builderH.setContentTitle(((Context) this.f9668h).getResources().getText(R.string.questionnaire_notification_content_new)).setPriority(1).setContentText(((Context) this.f9668h).getResources().getText(R.string.questionnaire_notify_survey_content)).setContentIntent(PendingIntent.getActivity((Context) this.f9668h, 1, intent, 335544320));
        builderH.addAction(new Notification.Action.Builder((Icon) null, ((Context) this.f9668h).getString(R.string.questionnaire_new_user_participate_now), PendingIntent.getActivity((Context) this.f9668h, 2, intent, 335544320)).build());
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(1987924, notificationBuild);
        n8.l.c("NotificationHelper", "notifyStartOtaQuestionnaire success!!");
    }

    public void G() {
        E(20250917, "key_tablet_questionnaire_link", ((Context) this.f9668h).getString(R.string.questionnaire_tablet_content), "oplus.intent.action.TABLET_QUESTIONNAIRE_LATER", "oplus.intent.action.TABLET_QUESTIONNAIRE_JOIN", "key_tablet_questionnaire_alarm_delay_count");
    }

    public void H() {
        E(20250915, "key_upgrade_satisfaction_questionnaire_link", ((Context) this.f9668h).getString(R.string.questionnaire_upgrade_satisfaction_content), "oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_LATER", "oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_JOIN", "key_upgrade_satisfaction_questionnaire_alarm_delay_count");
    }

    public boolean I(int i9, String str) {
        if (this.f9664b == i9) {
            n8.l.c("NotificationHelper", "skip duplicate ongoing notification for stage: ".concat(str));
            return true;
        }
        this.f9664b = i9;
        return false;
    }

    public void a() {
        n8.l.c("NotificationHelper", "cancel the new user Questionnaire Notification");
        ((NotificationManager) this.f9669i).cancel(20020402);
    }

    public void b() {
        n8.l.c("NotificationHelper", "cancel the Notification");
        this.c = null;
        this.d = null;
        this.f9665e = null;
        this.f9666f = null;
        this.f9667g = null;
        this.f9664b = 0;
        ((NotificationManager) this.f9669i).cancel(88766);
    }

    public void c() {
        n8.l.c("NotificationHelper", "cancel the Phone Questionnaire Notification");
        ((NotificationManager) this.f9669i).cancel(20250916);
    }

    public void d() {
        n8.l.c("NotificationHelper", "cancel the Tablet Questionnaire Notification");
        ((NotificationManager) this.f9669i).cancel(20250917);
    }

    public void e() {
        n8.l.c("NotificationHelper", "cancel the UpgradeInvite Notification");
        ((NotificationManager) this.f9669i).cancel(20020401);
    }

    public void f() {
        n8.l.c("NotificationHelper", "cancel the upgrade satisfaction Questionnaire Notification");
        ((NotificationManager) this.f9669i).cancel(20250915);
    }

    public PendingIntent g(Intent intent, int i9, boolean z10) {
        Intent intent2 = new Intent(intent);
        if (z10) {
            intent2.putExtra("cancel_notify", true);
        }
        return PendingIntent.getActivity((Context) this.f9668h, 1, intent2, i9 | 67108864);
    }

    public Notification.Builder h(Context context) {
        Integer numValueOf;
        Notification.Builder builder = new Notification.Builder(context);
        builder.setWhen(System.currentTimeMillis()).setTicker(((Context) this.f9668h).getString(R.string.update_package)).setStyle(new Notification.BigTextStyle());
        int iI0 = n8.g.i0();
        if (iI0 == 17) {
            numValueOf = Integer.valueOf(R.drawable.notice_logo_17);
        } else {
            numValueOf = iI0 == 16 ? Integer.valueOf(R.drawable.notice_logo_oppo_16_1) : Integer.valueOf(R.drawable.notice_logo);
        }
        builder.setSmallIcon(numValueOf.intValue());
        if (n8.g.s1()) {
            builder.setChannelId("ota_notify_new_channel_default_id");
        } else {
            builder.setChannelId("ota_notify_new_channel_id");
        }
        return builder;
    }

    public Notification.Builder i(Context context) {
        Integer numValueOf;
        Notification.Builder builder = new Notification.Builder(context);
        builder.setWhen(System.currentTimeMillis()).setTicker(((Context) this.f9668h).getString(R.string.update_package)).setStyle(new Notification.BigTextStyle());
        int iO0 = n8.g.o0(n8.g.m0());
        if (iO0 == 17) {
            numValueOf = Integer.valueOf(R.drawable.notice_logo_17);
        } else {
            numValueOf = iO0 == 16 ? Integer.valueOf(R.drawable.notice_logo_oppo_16_1) : Integer.valueOf(R.drawable.notice_logo);
        }
        builder.setSmallIcon(numValueOf.intValue());
        if (n8.g.s1()) {
            builder.setChannelId("ota_notify_new_channel_default_id");
        } else {
            builder.setChannelId("ota_notify_new_channel_id");
        }
        return builder;
    }

    public PendingIntent k() {
        PendingIntent pendingIntent = (PendingIntent) this.f9667g;
        if (pendingIntent != null) {
            return pendingIntent;
        }
        Intent intentK = n8.g.K((Context) this.f9668h, new Intent("com.oplus.ota.MAIN"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return null;
        }
        Intent intent = new Intent(intentK);
        intent.setPackage("com.oplus.ota");
        PendingIntent pendingIntentG = g(intent, 134217728, false);
        this.f9667g = pendingIntentG;
        return pendingIntentG;
    }

    public boolean l() {
        return this.f9664b < ((List) this.f9667g).size() || !((ArrayList) this.f9669i).isEmpty();
    }

    public void m() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyABFinalizingProgress");
            return;
        }
        if (I(3, "ab finalizing")) {
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyABFinalizingProgress");
        Notification.Builder builder = (Notification.Builder) this.f9666f;
        Context context = (Context) this.f9668h;
        if (builder == null) {
            n8.l.c("NotificationHelper", "NotificationHelper initABFinalizingNotificationBuilder");
            PendingIntent pendingIntentK = k();
            if (pendingIntentK == null) {
                return;
            }
            Notification.Builder builderH = h(context);
            this.f9666f = builderH;
            builderH.setChannelId("ota_notify_new_channel_default_id");
            ((Notification.Builder) this.f9666f).setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setContentIntent(pendingIntentK);
        }
        ((Notification.Builder) this.f9666f).setContentTitle(context.getString(R.string.vab_unzipping_notice_os16));
        n8.g.D1();
        Notification notificationBuild = ((Notification.Builder) this.f9666f).build();
        notificationBuild.flags |= 32;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void n() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyABUpdateFail");
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyABUpdateFail");
        Intent intentK = n8.g.K((Context) this.f9668h, new Intent("com.oplus.ota.MAIN"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setPackage("com.oplus.ota");
        PendingIntent pendingIntentG = g(intent, 268435456, true);
        Notification.Builder builderH = h((Context) this.f9668h);
        builderH.setPriority(1).setContentIntent(pendingIntentG).setContentTitle(((Context) this.f9668h).getString(R.string.notify_install_fail));
        if (ic.f.f9938f.c("is_local_update", false)) {
            Intent intent2 = new Intent(intentK);
            intent2.setFlags(268435456);
            intent2.putExtra("button_click", "ab_update_view_details");
            intent2.setPackage("com.oplus.ota");
            builderH.addAction(new Notification.Action.Builder((Icon) null, ((Context) this.f9668h).getResources().getText(R.string.local_update_view_now), PendingIntent.getActivity((Context) this.f9668h, 2, intent2, 335544320)).build());
        } else {
            Intent intent3 = new Intent(intentK);
            intent3.setFlags(268435456);
            intent3.putExtra("button_click", "ab_update_retry");
            intent3.setPackage("com.oplus.ota");
            builderH.addAction(new Notification.Action.Builder((Icon) null, ((Context) this.f9668h).getResources().getText(R.string.btn_retry), PendingIntent.getActivity((Context) this.f9668h, 2, intent3, 335544320)).build());
        }
        n8.g.D1();
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void o() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyABUpdateLowMemory");
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyABUpdateLowMemory");
        Intent intent = new Intent("com.oplus.ota.MAIN");
        Context context = (Context) this.f9668h;
        Intent intentK = n8.g.K(context, intent);
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent2 = new Intent(intentK);
        intent2.setPackage("com.oplus.ota");
        intent2.putExtra("button_click", "ab_update_low_memory_view_details");
        PendingIntent pendingIntentG = g(intent2, 268435456, true);
        Notification.Builder builderH = h(context);
        builderH.setPriority(1).setContentIntent(pendingIntentG).setContentTitle(context.getString(R.string.device_data_space_intall_noenough));
        Intent intent3 = new Intent(intentK);
        intent3.setFlags(268435456);
        intent3.putExtra("button_click", "ab_update_low_memory_view_details");
        intent3.setPackage("com.oplus.ota");
        builderH.addAction(new Notification.Action.Builder((Icon) null, context.getResources().getText(R.string.btn_retry), PendingIntent.getActivity(context, 2, intent3, 335544320)).build());
        n8.g.D1();
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void p() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyABUpdateProgress");
            return;
        }
        if (I(1, "ab update")) {
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyABUpdateProgress");
        Notification.Builder builder = (Notification.Builder) this.d;
        Context context = (Context) this.f9668h;
        if (builder == null) {
            n8.l.c("NotificationHelper", "NotificationHelper initUpdateProgressBuilder");
            PendingIntent pendingIntentK = k();
            if (pendingIntentK == null) {
                return;
            }
            Notification.Builder builderH = h(context);
            this.d = builderH;
            builderH.setChannelId("ota_notify_new_channel_default_id");
            ((Notification.Builder) this.d).setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setContentIntent(pendingIntentK);
        }
        ((Notification.Builder) this.d).setContentTitle(context.getString(R.string.vab_unzipping_notice_os16));
        n8.g.D1();
        Notification notificationBuild = ((Notification.Builder) this.d).build();
        notificationBuild.flags |= 32;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void q() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyABVerifyingProgress");
            return;
        }
        if (I(2, "ab verifying")) {
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyABVerifyingProgress");
        Notification.Builder builder = (Notification.Builder) this.f9665e;
        Context context = (Context) this.f9668h;
        if (builder == null) {
            n8.l.c("NotificationHelper", "NotificationHelper initABVerifyingNotificationBuilder");
            PendingIntent pendingIntentK = k();
            if (pendingIntentK == null) {
                return;
            }
            Notification.Builder builderH = h(context);
            this.f9665e = builderH;
            builderH.setChannelId("ota_notify_new_channel_default_id");
            ((Notification.Builder) this.f9665e).setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setContentIntent(pendingIntentK);
        }
        ((Notification.Builder) this.f9665e).setContentTitle(context.getString(R.string.vab_unzipping_notice_os16));
        n8.g.D1();
        Notification notificationBuild = ((Notification.Builder) this.f9665e).build();
        notificationBuild.flags |= 32;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void r() {
        if (n8.g.Z0()) {
            n8.l.c("NotificationHelper", "is isDisableMajorvu, so don't notify");
            return;
        }
        Context context = (Context) this.f9668h;
        ic.h hVar = new ic.h(context, 0);
        String strP0 = n8.g.p0(context);
        int[] iArr = {12, 4};
        String strSubstring = strP0.substring(strP0.length() - iArr[0], strP0.length() - iArr[1]);
        String str = (String) hVar.l("0", "upgrade_testing_notify_version_date_begin");
        String str2 = (String) hVar.l(strSubstring, "upgrade_testing_notify_version_date_end");
        if (Integer.parseInt(strSubstring) < Integer.parseInt(str) || Integer.parseInt(strSubstring) > Integer.parseInt(str2)) {
            StringBuilder sbL = dc.a.l("dataBegin: ", str, " and dataEnd: ", str2, " but versionDate: ");
            sbL.append(strSubstring);
            n8.l.c("NotificationHelper", sbL.toString());
            return;
        }
        n8.l.c("NotificationHelper", "notifyAppointmentEntry");
        String strI = hVar.i("upgrade_testing_notify_title");
        String strI2 = hVar.i("upgrade_testing_notify_content");
        if (TextUtils.isEmpty(strI)) {
            n8.l.c("NotificationHelper", "title is null!!!");
            return;
        }
        Notification.Builder builderH = h(context);
        builderH.setContentTitle(strI).setContentText(strI2).setOngoing(true).setPriority(1);
        Intent intentK = n8.g.K(context, new Intent("oplus.intent.action.ota_appointment"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(2097152);
        intent.setPackage("com.oplus.ota");
        intent.putExtra("enter_recruit_from_notification", true);
        builderH.setContentIntent(PendingIntent.getActivity(context, 1, intent, 335544320));
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(1987923, notificationBuild);
        hVar.m("upgrade_testing_notify_title");
        hVar.m("upgrade_testing_notify_content");
        ed.a.w(context);
    }

    public void s() {
        String str = (String) ic.g.f9939f.l("", "recruit_promote_recruitaid");
        String str2 = n8.g.f11863a;
        if (str.equalsIgnoreCase((String) ic.g.f9939f.l("", "recruit_promote_recruitaid_last_show")) || !n8.g.x1()) {
            n8.l.c("NotificationHelper", "is same RecruitPromote, or is out of effect time, so don't notify");
            return;
        }
        if (n8.g.Z0()) {
            n8.l.c("NotificationHelper", "is isDisableMajorvu, so don't notify");
            return;
        }
        n8.l.c("NotificationHelper", "notifyAppointmentEntryForPromote");
        String str3 = (String) ic.g.f9939f.l("", "recruit_promote_noticetitle");
        String str4 = (String) ic.g.f9939f.l("", "recruit_promote_noticecontent");
        if (TextUtils.isEmpty(str3)) {
            n8.l.c("NotificationHelper", "title is null!!!");
            return;
        }
        Notification.Builder builderH = h((Context) this.f9668h);
        builderH.setContentTitle(str3).setContentText(str4).setOngoing(true).setPriority(1);
        Intent intentK = n8.g.K((Context) this.f9668h, new Intent("oplus.intent.action.ota_appointment"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(2097152);
        intent.setPackage("com.oplus.ota");
        intent.putExtra("enter_recruit_from_notification", true);
        builderH.setContentIntent(PendingIntent.getActivity((Context) this.f9668h, 1, intent, 335544320));
        Notification notificationBuild = builderH.build();
        ic.g.f9939f.u(str, "recruit_promote_recruitaid_last_show");
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(1987923, notificationBuild);
        ed.a.w((Context) this.f9668h);
    }

    public void t(Context context, String str, String str2) {
        if (n8.g.Z0()) {
            n8.l.c("NotificationHelper", "is isDisableMajorvu, so don't notify");
            return;
        }
        n8.l.c("NotificationHelper", "notifyAppointmentState");
        Intent intentK = n8.g.K(context, new Intent("oplus.intent.action.ota_appointment"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(2097152);
        intent.putExtra("enter_recruit_from_notification", true);
        intent.putExtra("button_click", "download_retry");
        intent.setPackage("com.oplus.ota");
        PendingIntent activity = PendingIntent.getActivity(context, 1, intent, 335544320);
        Notification.Action.Builder builder = new Notification.Action.Builder((Icon) null, context.getResources().getText(R.string.dialog_btn_details), activity);
        Notification.Builder builderH = h(context);
        builderH.setContentTitle(str2).setContentText(str).setOngoing(true).setPriority(1).setContentIntent(activity).setAutoCancel(true);
        builderH.addAction(builder.build());
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(1987923, notificationBuild);
    }

    public String toString() {
        switch (this.f9663a) {
            case 1:
                JSONArray jSONArray = (JSONArray) this.f9667g;
                String string = jSONArray != null ? jSONArray.toString() : "";
                JSONArray jSONArray2 = (JSONArray) this.f9668h;
                String string2 = jSONArray2 != null ? jSONArray2.toString() : "";
                StringBuilder sb2 = new StringBuilder("OtaPushInfo{mActionType='");
                sb2.append((String) this.c);
                sb2.append("', mImeiLimit='");
                sb2.append((String) this.d);
                sb2.append("', mOperatorsLimit='");
                dc.a.s(sb2, (String) this.f9665e, "', mProductNames=", string, ", mOperators=");
                sb2.append(string2);
                sb2.append(", mRandomTime=");
                sb2.append(this.f9664b);
                sb2.append(", mExpectSotaVersion=");
                return androidx.view.e.o(sb2, (String) this.f9669i, '}');
            default:
                return super.toString();
        }
    }

    public void u(Context context, boolean z10, String str, String str2) {
        String strI = ic.i.f9941f.i("alpha_recruit_aid");
        String strI2 = ic.i.f9941f.i("alpha_recruit_status");
        int i9 = Settings.Global.getInt(context.getContentResolver(), "can_notice_recruit", 0);
        StringBuilder sbL = dc.a.l("lastAlphaRecruitAid: ", strI, " alphaRecruitState: ", str, " lastAlphaRecruitState: ");
        sbL.append(strI2);
        sbL.append(" recruitNoticeState: ");
        sbL.append(i9);
        n8.l.c("NotificationHelper", sbL.toString());
        str.getClass();
        switch (str) {
            case "preReviewPass":
                if (!"preReviewPass".equals(strI2) && !z10) {
                    t(context, context.getString(R.string.os17_recruit_prereview_passed_content), context.getString(R.string.os17_recruit_prereview_passed_title));
                    break;
                }
                break;
            case "waitingGoinGroup":
                if (!"waitingGoinGroup".equals(strI2) && !z10) {
                    t(context, context.getString(R.string.os17_recruit_join_group_content), context.getString(R.string.os17_recruit_join_group_title));
                    break;
                }
                break;
            case "cancel":
                if (!"cancel".equals(strI2)) {
                    n8.l.c("NotificationHelper", "cancel the appointment Notification");
                    ((NotificationManager) this.f9669i).cancel(1987923);
                    break;
                }
                break;
            case "reject":
                if (!"reject".equals(strI2)) {
                    v(context.getString(R.string.os17_recruit_failed_content), context.getString(R.string.os17_recruit_failed_title));
                    break;
                }
                break;
            case "pass":
                if (!"pass".equals(strI2)) {
                    v(context.getString(R.string.os17_recruit_passed_content), context.getString(R.string.os17_recruit_passed_title));
                    break;
                }
                break;
            case "waitingSign":
                if (!"waitingSign".equals(strI2)) {
                    t(context, context.getString(R.string.os17_recruit_sign_agreement_content), context.getString(R.string.os17_recruit_sign_agreement_title));
                    break;
                }
                break;
            case "not_appointment":
                if (!str2.equals(strI) && i9 == 1) {
                    v(context.getString(R.string.new_recruit_content), context.getString(R.string.new_recruit_title));
                    break;
                }
                break;
        }
    }

    public void v(String str, String str2) {
        if (n8.g.Z0()) {
            n8.l.c("NotificationHelper", "is isDisableMajorvu, so don't notify");
            return;
        }
        n8.l.c("NotificationHelper", "notifyAppointmentState");
        Context context = (Context) this.f9668h;
        Notification.Builder builderH = h(context);
        builderH.setContentTitle(str2).setContentText(str).setOngoing(true).setPriority(1);
        Intent intentK = n8.g.K(context, new Intent("oplus.intent.action.ota_appointment"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(2097152);
        intent.setPackage("com.oplus.ota");
        intent.putExtra("enter_recruit_from_notification", true);
        builderH.setContentIntent(PendingIntent.getActivity(context, 1, intent, 335544320));
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(1987923, notificationBuild);
    }

    public void w() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyDownload");
            return;
        }
        ArrayList arrayList = dd.a.f8590a;
        if (ic.f.f9938f.e(0, "key_disable_download_install_remind") == 1) {
            n8.l.c("NotificationHelper", "notifyNewVersionUpdate false, has disable download and install remind");
            return;
        }
        if (dd.a.K((Context) this.f9668h)) {
            n8.l.c("NotificationHelper", "notifyNewVersionUpdate false, big version upgrade and not has enough space");
            return;
        }
        int iE = ic.f.f9938f.e(-1, "update_state");
        n8.l.c("NotificationHelper", "notifyDownload ,state = " + iE);
        Intent intentK = n8.g.K((Context) this.f9668h, new Intent("com.oplus.ota.MAIN"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        CharSequence text = ((Context) this.f9668h).getResources().getText(R.string.dialog_download_title);
        String strX = n8.g.X((Context) this.f9668h);
        CharSequence text2 = ((Context) this.f9668h).getResources().getText(R.string.download_and_install_for_notification);
        if (iE == 4 || iE == 5) {
            text = ((Context) this.f9668h).getResources().getText(R.string.notice_string_second_download_pause);
            text2 = ((Context) this.f9668h).getResources().getText(R.string.btn_continue);
            strX = "";
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(2097152);
        intent.setPackage("com.oplus.ota");
        PendingIntent pendingIntentG = g(intent, 268435456, true);
        Notification.Builder builderH = h((Context) this.f9668h);
        builderH.setContentTitle(text).setContentText(strX).setPriority(1).setContentIntent(pendingIntentG);
        Intent intent2 = new Intent(intentK);
        intent2.setFlags(603979776);
        intent2.putExtra("action_cancel_notification", true);
        intent2.putExtra("button_click", "manualDownloadStart");
        if (iE == 4 || iE == 5) {
            intent2.putExtra("downloadType", "notifyDownloadContinue");
        } else {
            intent2.putExtra("downloadType", "notifyManualDownloadInstall");
        }
        intent2.setPackage("com.oplus.ota");
        builderH.addAction(new Notification.Action.Builder((Icon) null, text2, PendingIntent.getActivity((Context) this.f9668h, 2, intent2, 335544320)).build());
        n8.g.D1();
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void x() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyDownloadFail");
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyDownloadFail");
        Intent intent = new Intent("com.oplus.ota.MAIN");
        Context context = (Context) this.f9668h;
        Intent intentK = n8.g.K(context, intent);
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent2 = new Intent(intentK);
        intent2.setPackage("com.oplus.ota");
        PendingIntent pendingIntentG = g(intent2, 268435456, true);
        Notification.Builder builderH = h(context);
        builderH.setPriority(1).setContentIntent(pendingIntentG).setContentTitle(context.getString(R.string.download_fail_notice));
        Intent intent3 = new Intent(intentK);
        intent3.setFlags(268435456);
        intent3.putExtra("button_click", "download_retry");
        intent3.setPackage("com.oplus.ota");
        builderH.addAction(new Notification.Action.Builder((Icon) null, context.getResources().getText(R.string.btn_retry), PendingIntent.getActivity(context, 2, intent3, 335544320)).build());
        n8.g.D1();
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void y() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyDownloadStop");
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyDownloadStop");
        Intent intentK = n8.g.K((Context) this.f9668h, new Intent("com.oplus.ota.MAIN"));
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        PendingIntent pendingIntentG = g(new Intent(intentK), 268435456, false);
        Notification.Builder builderH = h((Context) this.f9668h);
        builderH.setPriority(1).setOngoing(true).setContentIntent(pendingIntentG).setContentTitle(((Context) this.f9668h).getString(R.string.downloading_paused));
        long jM = ic.b.f9933g.m();
        long jN = ic.b.f9933g.n();
        if (jN != 0) {
            try {
                builderH.setProgress(100, (int) (((jM * 1.0f) / jN) * 100.0f), false);
            } catch (Exception e3) {
                n8.l.g("NotificationHelper", "notifyDownloadStop percent= " + e3.toString());
            }
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(268435456);
        intent.putExtra("button_click", "manualDownloadStart");
        intent.putExtra("enter_from_any", 2);
        intent.putExtra("downloadType", "notifyDownloadContinue");
        intent.setPackage("com.oplus.ota");
        builderH.addAction(new Notification.Action.Builder((Icon) null, ((Context) this.f9668h).getResources().getText(R.string.button_continue), PendingIntent.getActivity((Context) this.f9668h, 2, intent, 335544320)).build());
        n8.g.D1();
        Notification notificationBuild = builderH.build();
        notificationBuild.flags |= 32;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public void z() {
        if (n8.g.B1()) {
            n8.l.c("NotificationHelper", "sellMode has disable notifyInstallFail");
            return;
        }
        n8.l.c("NotificationHelper", "NotificationHelper notifyInstallFail");
        Intent intent = new Intent("com.oplus.ota.MAIN");
        Context context = (Context) this.f9668h;
        Intent intentK = n8.g.K(context, intent);
        if (intentK == null) {
            n8.l.c("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent2 = new Intent(intentK);
        intent2.setFlags(805306368);
        intent2.setPackage("com.oplus.ota");
        PendingIntent pendingIntentG = g(intent2, 268435456, true);
        Notification.Builder builderI = i(context);
        builderI.setContentTitle(context.getString(R.string.install_fail_os16)).setPriority(1).setContentIntent(pendingIntentG);
        n8.g.D1();
        Notification notificationBuild = builderI.build();
        notificationBuild.flags |= 16;
        ((NotificationManager) this.f9669i).notify(88766, notificationBuild);
    }

    public g(JSONObject jSONObject) {
        this.f9663a = 1;
        this.c = "";
        this.d = "";
        this.f9665e = "";
        this.f9666f = "";
        this.f9667g = null;
        this.f9668h = null;
        this.f9664b = 2;
        this.f9669i = "";
        this.c = jSONObject.optString("action");
        this.d = jSONObject.optString("imeiLimit");
        this.f9666f = jSONObject.optString("expectOtaVersion");
        this.f9664b = jSONObject.optInt("randomTime");
        this.f9665e = jSONObject.optString("operatorLimitType");
        this.f9667g = jSONObject.optJSONArray("productNames");
        this.f9668h = jSONObject.optJSONArray("operators");
        this.f9669i = jSONObject.optString("expectSotaVersion");
    }

    public g(okhttp3.a aVar, okhttp3.internal.connection.m routeDatabase, okhttp3.f call, okhttp3.r eventListener) {
        List listM;
        this.f9663a = 2;
        kotlin.jvm.internal.j.g(routeDatabase, "routeDatabase");
        kotlin.jvm.internal.j.g(call, "call");
        kotlin.jvm.internal.j.g(eventListener, "eventListener");
        this.c = aVar;
        this.d = routeDatabase;
        this.f9665e = call;
        this.f9666f = eventListener;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f9667g = emptyList;
        this.f9668h = emptyList;
        this.f9669i = new ArrayList();
        okhttp3.x url = aVar.f12075i;
        kotlin.jvm.internal.j.g(url, "url");
        Proxy proxy = aVar.f12073g;
        if (proxy != null) {
            listM = o9.e.E(proxy);
        } else {
            URI uriJ = url.j();
            if (uriJ.getHost() == null) {
                listM = cg.b.m(Proxy.NO_PROXY);
            } else {
                List<Proxy> proxiesOrNull = aVar.f12074h.select(uriJ);
                List<Proxy> list = proxiesOrNull;
                if (list != null && !list.isEmpty()) {
                    kotlin.jvm.internal.j.f(proxiesOrNull, "proxiesOrNull");
                    listM = cg.b.z(proxiesOrNull);
                } else {
                    listM = cg.b.m(Proxy.NO_PROXY);
                }
            }
        }
        this.f9667g = listM;
        this.f9664b = 0;
    }

    public g(Context context) {
        this.f9663a = 0;
        this.f9664b = 0;
        this.f9668h = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.f9669i = notificationManager;
        new Notification().icon = android.R.drawable.stat_sys_download;
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("ota_notify_new_channel_id");
        NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel("ota_notify_new_channel_default_id");
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("ota_notify_new_channel_id", context.getResources().getText(R.string.channel_name), 4));
        }
        if (notificationChannel2 == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("ota_notify_new_channel_default_id", context.getResources().getText(R.string.install_notice_middle), 3));
        }
    }
}
