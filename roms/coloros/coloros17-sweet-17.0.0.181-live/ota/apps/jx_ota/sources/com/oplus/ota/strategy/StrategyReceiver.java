package com.oplus.ota.strategy;

import a8.e;
import android.app.StatusBarManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.widget.Toast;
import androidx.appcompat.app.l0;
import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.ota.R;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.service.OTAService;
import dc.a;
import hd.b;
import hd.q;
import hd.s;
import ic.f;
import ic.i;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.reflect.w;
import n8.g;
import n8.h;
import n8.l;
import td.c;

/* JADX INFO: loaded from: classes2.dex */
public class StrategyReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8192a = 0;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(3);
        arrayList.add(5);
        new ArrayList().add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(1);
        arrayList2.add(3);
        arrayList2.add(5);
    }

    public static void a(String str) {
        if (str.equals("notice")) {
            f.f9938f.r(f.f9938f.e(0, "show_download_notify_count_dcs") + 1, "show_download_notify_count_dcs");
        } else {
            f.f9938f.r(f.f9938f.e(0, "show_download_dialog_count_dcs") + 1, "show_download_dialog_count_dcs");
        }
    }

    public static void b(String str) {
        if (str.equals("notice")) {
            f.f9938f.r(f.f9938f.e(0, "show_install_notify_count_dcs") + 1, "show_install_notify_count_dcs");
        } else {
            f.f9938f.r(f.f9938f.e(0, "show_install_dialog_count_dcs") + 1, "show_install_dialog_count_dcs");
        }
    }

    public static void c(Context context) throws Throwable {
        ContentResolver contentResolver = context.getContentResolver();
        int iA = c.a(context.getContentResolver(), "can_update_at_night");
        a.m(iA, "appsettings at night set switch ", "StrategyReceiver");
        if (iA == -1) {
            c.b(context.getContentResolver(), "can_update_at_night", Settings.Global.getInt(contentResolver, "can_update_at_night", 0));
        } else {
            Settings.Global.putInt(contentResolver, "can_update_at_night", iA);
        }
        String strC = h.C();
        if (TextUtils.isEmpty(strC)) {
            l.c("StrategyReceiver", "region is empty string.");
            return;
        }
        if ("CN".equals(strC)) {
            int iA2 = c.a(context.getContentResolver(), "enhanced_auto_download_switch");
            a.m(iA2, "appsettings at auto download network set switch ", "StrategyReceiver");
            if (iA2 == -1) {
                int i9 = Settings.Global.getInt(contentResolver, "auto_download_network_type", 3);
                if (3 != i9) {
                    c.b(context.getContentResolver(), "enhanced_auto_download_switch", 1);
                } else {
                    c.b(context.getContentResolver(), "enhanced_auto_download_switch", 0);
                }
                g.d2(i9, context);
                return;
            }
            if (iA2 != 1) {
                Settings.Global.putInt(contentResolver, "auto_download_network_type", 3);
                g.d2(3, context);
            } else {
                Settings.Global.putInt(contentResolver, "auto_download_network_type", 1);
                g.d2(1, context);
            }
        }
    }

    public static void d(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            if (g.T0(context, "com.heytap.browser")) {
                intent.setPackage("com.heytap.browser");
            }
            context.startActivity(intent);
            StatusBarManager statusBarManager = (StatusBarManager) context.getSystemService(StatusBarManager.class);
            Objects.requireNonNull(statusBarManager);
            statusBarManager.collapsePanels();
        } catch (Exception unused) {
            l.c("StrategyReceiver", "questionnaire link open failed");
        }
    }

    public static String e(int i9, int i10, int i11, int i12) {
        if (i9 <= i10) {
            l.c("StrategyReceiver", "The total number of pop is " + i10 + " times, this time is the " + i9 + " time");
            return "pop";
        }
        if (i9 <= i11) {
            l.c("StrategyReceiver", "The total number of notice is " + (i11 - i10) + " times, this time is the " + (i9 - i10) + " time");
            return "notice";
        }
        if (i12 == 1) {
            String str = (String) f.f9938f.l("", "download_cycle_reminder_type");
            a.p("Using cycle reminder strategy, the reminder type = ", str, "StrategyReceiver");
            return str;
        }
        if (i12 != 2) {
            return "";
        }
        String str2 = (String) f.f9938f.l("", "install_cycle_reminder_type");
        a.p("Using cycle reminder strategy, the reminder type = ", str2, "StrategyReceiver");
        return str2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Throwable {
        Instruction.InstructionType instructionTypeD;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        f fVarV = f.v();
        l.c("StrategyReceiver", "ota get the action: " + action);
        if ("oplus.intent.action.OTA_SHOW_WARNING_DIALOG".equals(action)) {
            s.f9693a.execute(new l0(27, context, goAsync()));
            return;
        }
        if ("android.intent.action.BOOT_COMPLETED".equals(action)) {
            l.c("StrategyReceiver", "ota boot status is : " + fVarV.f("update_state"));
            dd.a.k(context);
            e.i(context);
            dd.a.m(context);
            dd.a.l(context);
            w.d(context);
            if (g.n()) {
                l.c("StrategyReceiver", "User update the system by not clearing user data, so clear the update data!");
                g.D(context);
                g.g2(Boolean.FALSE, context);
                hd.g.j(context).b();
                return;
            }
            dd.a.n0(context);
            String[] strArrSplit = h.e().split(",");
            ArrayMap arrayMap = new ArrayMap();
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    String str2 = SystemProperties.get("ro.oplus.version." + str);
                    String str3 = SystemProperties.get("ro.oplus.image." + str + ".version");
                    if (!TextUtils.equals(str2, str3)) {
                        arrayMap.put("manifest_" + str + "_version", str2);
                        arrayMap.put("img_" + str + "_version", str3);
                    }
                }
            }
            if (arrayMap.size() > 0) {
                ed.a.q(context, arrayMap);
            }
            boolean zC0 = g.c0();
            boolean zC = f.f9938f.c("isNotifyWillInstallAtNight", false);
            a.q("getNightInstallNotifyFlag = ", "CommonUtil", zC);
            int iE = f.f9938f.e(-1, "update_state");
            g.m2(context);
            if (!zC0 || zC) {
                return;
            }
            ArrayList arrayList = dd.a.f8590a;
            boolean zH1 = g.h1();
            l.c("StrategyReceiver", "initManualDownloadFeatures state = " + iE + " ,isSilenceUpdate = " + zH1);
            if (zH1) {
                return;
            }
            if (iE == 12 || iE == 6) {
                if (ec.g.m() && dd.a.b0()) {
                    dd.a.j0(context);
                    return;
                } else {
                    g.M1(context);
                    return;
                }
            }
            return;
        }
        if ("oplus.intent.action.ACTION_OTA_RECRUIT_SUCCESS".equals(action)) {
            String stringExtra = intent.getStringExtra(Fields.VERSION_CODE);
            l.c("StrategyReceiver", "received recruitId = " + stringExtra);
            if (TextUtils.isEmpty(stringExtra)) {
                if (!TextUtils.isEmpty(Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid"))) {
                    g.r();
                }
                Settings.Global.putString(context.getContentResolver(), "recordOtaRecruitAid", null);
                l.c("StrategyReceiver", "cancel appointment!!!");
                g.f(5, context);
                Intent intent2 = new Intent();
                intent2.setAction("oplus.intent.action.DELETE_OTA_ITEM_BECAUSE_OF_APPOINTMENT");
                intent2.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
                context.startService(intent2);
                return;
            }
            String string = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
            l.c("StrategyReceiver", "recordRecruitId = " + string);
            if (TextUtils.isEmpty(string) || !string.equals(stringExtra)) {
                g.r();
                Settings.Global.putString(context.getContentResolver(), "recordOtaRecruitAid", stringExtra);
                g.f(6, context);
                Intent intent3 = new Intent();
                intent3.setAction("oplus.intent.action.DELETE_OTA_ITEM_BECAUSE_OF_APPOINTMENT");
                intent3.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
                context.startService(intent3);
                return;
            }
            return;
        }
        if ("oplus.intent.action.OTA_SHOW_DOWNLOAD_DIALOG".equals(action)) {
            if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(context) && (instructionTypeD = fc.e.d("amapi_uuc_download_instruction")) != null && (instructionTypeD == Instruction.InstructionType.FORCE || instructionTypeD == Instruction.InstructionType.BLOCK)) {
                l.c("StrategyReceiver", "UUC DOWNLOAD is " + instructionTypeD + ", skip download remind");
                return;
            }
            if (dd.a.P(context)) {
                if (e(f.v().e(0, "key_download_remind_count"), f.v().e(3, "upgrade_show_download_dialog_max_count"), f.v().e(9, "upgrade_download_remind_max_count"), 1).equals("pop")) {
                    a("pop");
                    q.l().I(context);
                    return;
                } else {
                    a("notice");
                    hd.g.j(context).w();
                    return;
                }
            }
            return;
        }
        if ("oplus.intent.action.START_OTA_QUESTIONNAIRE".equals(action)) {
            boolean booleanExtra = intent.getBooleanExtra("extra_questionnaire_from_alarm", false);
            a.q("ACTION_START_OTA_QUESTIONNAIRE isFromAlarm = ", "StrategyReceiver", booleanExtra);
            if (!booleanExtra) {
                hd.g.j(context).F();
                return;
            } else {
                Settings.Secure.putInt(context.getContentResolver(), "settings_need_start_ota_questionnaire", 1);
                i.v().m("expect_show_questionnaire_time");
                return;
            }
        }
        if ("oplus.intent.action.OTA_DELAY_NOTIFY_REBOOT".equals(action)) {
            int iF = f.v().f("update_state");
            boolean zW = dd.a.W();
            l.c("StrategyReceiver", "ACTION_OTA_DELAY_NOTIFY_REBOOT state = " + iF + " ,isSilenceUpdate = " + zW);
            if (zW) {
                return;
            }
            if (iF == 12 || iF == 6) {
                g.M1(context);
                return;
            }
            return;
        }
        if ("android.intent.action.LOCALE_CHANGED".equals(action)) {
            int iF2 = f.v().f("update_state");
            l.c("StrategyReceiver", "ACTION_LOCALE_CHANGED OTA State:" + iF2);
            if (com.oplus.ota.shelf.g.q()) {
                g.L2(context);
            }
            if (iF2 < 1) {
                g.L2(context);
                g.u2(context, false);
            } else if (iF2 == 2) {
                hd.g.j(context).b();
                hd.g.j(context).D();
            }
            Intent intent4 = new Intent();
            if (OTAService.M.contains(Integer.valueOf(iF2))) {
                intent4.setAction("oplus.intent.action.START_QUERY_DESCRIPTION");
            } else {
                intent4.setAction("oplus.intent.ota.CHECK_NEW_VERSION_UPDATE");
            }
            intent4.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
            context.startService(intent4);
            if (b.f9630h) {
                g.o(context);
                return;
            }
            return;
        }
        if ("com.coloros.bootreg".equals(action)) {
            try {
                Bundle extras = intent.getExtras();
                if (extras == null || extras.getBoolean("period")) {
                    return;
                }
                c(context);
                return;
            } catch (Exception e3) {
                l.d("StrategyReceiver", e3.getMessage());
                e3.printStackTrace();
                return;
            }
        }
        if ("oplus.intent.action.ACTION_CANCEL_NOTIFY".equals(action)) {
            hd.g.j(context).b();
            return;
        }
        if ("oplus.intent.action.ACTION_INSTALL_TONIGHT".equals(action)) {
            hd.g.j(context).b();
            hd.g.j(context).e();
            if (g.v(context, "notification_install_tonight")) {
                Toast.makeText(context, R.string.device_will_update_at_night_msg, 1).show();
                dd.a.l0(context, "notification_install_tonight");
                return;
            }
            return;
        }
        if ("oplus.intent.ota.OTA_CHECK_NEW_VERSION_UPDATE".equals(action)) {
            String stringExtra2 = intent.getStringExtra("query_update_mode");
            Intent intent5 = new Intent();
            intent5.setAction("oplus.intent.ota.CHECK_NEW_VERSION_UPDATE");
            intent5.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
            if (!TextUtils.isEmpty(stringExtra2)) {
                intent5.putExtra("query_update_mode", stringExtra2);
            }
            context.startService(intent5);
            return;
        }
        if ("oplus.intent.action.NEW_USER_QUESTIONNAIRE_NOTIFY".equals(action)) {
            l.c("StrategyReceiver", "ACTION_NEW_USER_QUESTIONNAIRE_NOTIFY broadcast come");
            ed.a.I(context, "200", "questionnaire_notify");
            hd.g.j(context).B();
            i.v().m("key_questionnaire_alarm_time");
            return;
        }
        if ("oplus.intent.action.NEW_USER_QUESTIONNAIRE_LATER".equals(action)) {
            l.c("StrategyReceiver", "ACTION_NEW_USER_QUESTIONNAIRE_LATER broadcast come");
            ed.a.I(context, "202", "questionnaire_notify");
            hd.g.j(context).a();
            e.L(context, System.currentTimeMillis() + 7200000);
            StatusBarManager statusBarManager = (StatusBarManager) context.getSystemService(StatusBarManager.class);
            Objects.requireNonNull(statusBarManager);
            statusBarManager.collapsePanels();
            return;
        }
        if ("oplus.intent.action.NEW_USER_QUESTIONNAIRE_JOIN".equals(action)) {
            l.c("StrategyReceiver", "ACTION_NEW_USER_QUESTIONNAIRE_JOIN broadcast come");
            ed.a.I(context, "201", "questionnaire_notify");
            hd.g.j(context).a();
            i.v().m("key_questionnaire_alarm_time");
            i.v().m("key_questionnaire_alarm_delay_count");
            String strJ = i.v().j("key_questionnaire_link", "");
            if (TextUtils.isEmpty(strJ)) {
                l.c("StrategyReceiver", "questionnaire link empty, return");
                return;
            } else {
                d(context, strJ);
                return;
            }
        }
        if ("oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_NOTIFY".equals(action)) {
            l.c("StrategyReceiver", "ACTION_UPGRADE_SATISFACTION_QUESTIONNAIRE_NOTIFY broadcast come");
            ed.a.I(context, "203", "upgrade_satisfaction_questionnaire_notify");
            hd.g.j(context).H();
            i.v().m("key_upgrade_satisfaction_questionnaire_alarm_time");
            return;
        }
        if ("oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_LATER".equals(action)) {
            l.c("StrategyReceiver", "ACTION_UPGRADE_SATISFACTION_QUESTIONNAIRE_LATER broadcast come");
            ed.a.I(context, "205", "upgrade_satisfaction_questionnaire_notify");
            hd.g.j(context).f();
            e.P(context, System.currentTimeMillis() + 7200000);
            StatusBarManager statusBarManager2 = (StatusBarManager) context.getSystemService(StatusBarManager.class);
            Objects.requireNonNull(statusBarManager2);
            statusBarManager2.collapsePanels();
            return;
        }
        if ("oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_JOIN".equals(action)) {
            l.c("StrategyReceiver", "ACTION_UPGRADE_SATISFACTION_QUESTIONNAIRE_JOIN broadcast come");
            ed.a.I(context, "204", "upgrade_satisfaction_questionnaire_notify");
            hd.g.j(context).f();
            i.v().m("key_upgrade_satisfaction_questionnaire_alarm_time");
            i.v().m("key_upgrade_satisfaction_questionnaire_alarm_delay_count");
            String strJ2 = i.v().j("key_upgrade_satisfaction_questionnaire_link", "");
            if (TextUtils.isEmpty(strJ2)) {
                l.c("StrategyReceiver", "upgrade satisfaction questionnaire link empty, return");
                return;
            } else {
                d(context, strJ2);
                return;
            }
        }
        if ("oplus.intent.action.PHONE_QUESTIONNAIRE_NOTIFY".equals(action)) {
            l.c("StrategyReceiver", "ACTION_PHONE_QUESTIONNAIRE_NOTIFY broadcast come");
            ed.a.I(context, "206", "phone_questionnaire_notify");
            hd.g.j(context).C();
            i.v().m("key_phone_questionnaire_alarm_time");
            return;
        }
        if ("oplus.intent.action.PHONE_QUESTIONNAIRE_LATER".equals(action)) {
            l.c("StrategyReceiver", "ACTION_PHONE_QUESTIONNAIRE_LATER broadcast come");
            ed.a.I(context, "208", "phone_questionnaire_notify");
            hd.g.j(context).c();
            e.M(context, System.currentTimeMillis() + 7200000);
            StatusBarManager statusBarManager3 = (StatusBarManager) context.getSystemService(StatusBarManager.class);
            Objects.requireNonNull(statusBarManager3);
            statusBarManager3.collapsePanels();
            return;
        }
        if ("oplus.intent.action.PHONE_QUESTIONNAIRE_JOIN".equals(action)) {
            l.c("StrategyReceiver", "ACTION_PHONE_QUESTIONNAIRE_JOIN broadcast come");
            ed.a.I(context, "207", "phone_questionnaire_notify");
            hd.g.j(context).c();
            i.v().m("key_phone_questionnaire_alarm_time");
            i.v().m("key_phone_questionnaire_alarm_delay_count");
            String strJ3 = i.v().j("key_phone_questionnaire_link", "");
            if (TextUtils.isEmpty(strJ3)) {
                l.c("StrategyReceiver", "phone questionnaire link empty, return");
                return;
            } else {
                d(context, strJ3);
                return;
            }
        }
        if ("oplus.intent.action.TABLET_QUESTIONNAIRE_NOTIFY".equals(action)) {
            l.c("StrategyReceiver", "ACTION_TABLET_QUESTIONNAIRE_NOTIFY broadcast come");
            ed.a.I(context, "209", "tablet_questionnaire_notify");
            hd.g.j(context).G();
            i.v().m("key_tablet_questionnaire_alarm_time");
            return;
        }
        if ("oplus.intent.action.TABLET_QUESTIONNAIRE_LATER".equals(action)) {
            l.c("StrategyReceiver", "ACTION_TABLET_QUESTIONNAIRE_LATER broadcast come");
            ed.a.I(context, "211", "tablet_questionnaire_notify");
            hd.g.j(context).d();
            e.O(context, System.currentTimeMillis() + 7200000);
            StatusBarManager statusBarManager4 = (StatusBarManager) context.getSystemService(StatusBarManager.class);
            Objects.requireNonNull(statusBarManager4);
            statusBarManager4.collapsePanels();
            return;
        }
        if (!"oplus.intent.action.TABLET_QUESTIONNAIRE_JOIN".equals(action)) {
            if ("oplus.intent.action.UPLOAD_MAINLINE_SESSION".equals(action) && h.I() && Settings.Secure.getInt(context.getContentResolver(), "user_setup_complete", 0) == 1 && h.s() == 1) {
                l.c("StrategyReceiver", "get the ACTION_UPLOAD_MAINLINE_SESSION broadcast");
                context.startService(new Intent().setAction("com.oplus.ota.action.HANDLE_UPLOAD_MAINLINE_SESSION").putExtras(intent).setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService")));
                return;
            }
            return;
        }
        l.c("StrategyReceiver", "ACTION_TABLET_QUESTIONNAIRE_JOIN broadcast come");
        ed.a.I(context, "210", "tablet_questionnaire_notify");
        hd.g.j(context).d();
        i.v().m("key_tablet_questionnaire_alarm_time");
        i.v().m("key_tablet_questionnaire_alarm_delay_count");
        String strJ4 = i.v().j("key_tablet_questionnaire_link", "");
        if (TextUtils.isEmpty(strJ4)) {
            l.c("StrategyReceiver", "tablet questionnaire link empty, return");
        } else {
            d(context, strJ4);
        }
    }
}
