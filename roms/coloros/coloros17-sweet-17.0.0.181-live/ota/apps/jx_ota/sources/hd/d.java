package hd;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.msp.okipc.server.component.OkIPCProvider;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Uri f9650j = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile d f9651k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f9653b;
    public int c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.appcompat.app.z f9658i;

    /* JADX WARN: Code duplicated, block: B:16:0x0087 A[Catch: all -> 0x007e, Exception -> 0x0081, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x007e, blocks: (B:5:0x0032, B:7:0x0038, B:9:0x0079, B:16:0x0087, B:23:0x0093), top: B:30:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(d dVar, String str) throws Throwable {
        Cursor cursorQuery;
        Context context = dVar.f9653b;
        String[] strArr = {BRPluginConfig.VERSION, "xml"};
        OkIPCProvider.AnonymousClass1 anonymousClass1 = 0;
        str = null;
        str = null;
        str = null;
        String str2 = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(f9650j, strArr, "filtername=\"" + str + "\"", null, null);
                if (cursorQuery == null) {
                    n8.l.i("ConfigUpdateUtil", "The Filtrate app cursor is null !!!");
                    if (cursorQuery != null) {
                    }
                    return str2;
                }
                try {
                    if (cursorQuery.getCount() > 0) {
                        int columnIndex = cursorQuery.getColumnIndex(BRPluginConfig.VERSION);
                        int columnIndex2 = cursorQuery.getColumnIndex("xml");
                        cursorQuery.moveToNext();
                        String string = cursorQuery.getString(columnIndex2);
                        int i9 = cursorQuery.getInt(columnIndex);
                        ic.h hVar = new ic.h(context, 0);
                        String str3 = n8.h.a() + "_" + n8.g.k0() + "_romupdate_xml_version_" + str;
                        if (i9 > hVar.e(0, str3)) {
                            hVar.r(i9, str3);
                            str2 = string;
                        }
                        return str2;
                    }
                    n8.l.i("ConfigUpdateUtil", "The Filtrate app cursor is null !!!");
                    if (cursorQuery != null) {
                    }
                } catch (Exception e3) {
                    e = e3;
                    n8.l.i("ConfigUpdateUtil", "We can not get Filtrate app data from provider,because of " + e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
                return str2;
            } catch (Throwable th) {
                th = th;
                anonymousClass1 = "filtername=\"";
                if (anonymousClass1 != 0) {
                    anonymousClass1.close();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (anonymousClass1 != 0) {
                anonymousClass1.close();
            }
            throw th;
        }
        cursorQuery.close();
        return str2;
    }

    public static synchronized d b(Context context) {
        try {
            if (f9651k == null) {
                synchronized (d.class) {
                    try {
                        if (f9651k == null) {
                            d dVar = new d();
                            dVar.f9652a = 1;
                            dVar.c = 3;
                            dVar.d = 28800000L;
                            dVar.f9654e = 120;
                            dVar.f9655f = 300;
                            dVar.f9656g = -1L;
                            dVar.f9657h = 604800000L;
                            dVar.f9658i = null;
                            dVar.f9653b = context;
                            f9651k = dVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f9651k;
    }

    public static void f(Context context) {
        new dd.b(context, 1).start();
    }

    public static void g(String str, String str2, String str3, String str4, String str5) {
        int i9;
        int i10;
        boolean z10 = !TextUtils.isEmpty(str) && str.equals("true");
        if (!str2.startsWith("http://") && !str2.startsWith("https://")) {
            str2 = "";
        }
        String strConcat = str3.matches("\\d{8}") ? str3.concat("000000") : "";
        try {
            i9 = Integer.parseInt(str4);
            try {
                i10 = Integer.parseInt(str5);
            } catch (Exception e3) {
                e = e3;
                n8.l.c("ConfigUpdateUtil", "failed parsing value " + e.getMessage());
                i10 = 7;
            }
        } catch (Exception e10) {
            e = e10;
            i9 = 14;
        }
        StringBuilder sb2 = new StringBuilder("update questionnaire config value, questionnaireFeatureEnabled:");
        sb2.append(z10);
        sb2.append(", questionnaireLink:");
        sb2.append(str2);
        sb2.append(", questionnaireMarketDate:");
        sb2.append(strConcat);
        sb2.append(", questionnaireMarketDurationLimit:");
        sb2.append(i9);
        sb2.append(", questionnaireActiveDurationLimit:");
        dc.a.r(sb2, i10, "ConfigUpdateUtil");
        ic.i.f9941f.p("key_questionnaire_feature_enabled", z10);
        ic.i.f9941f.u(str2, "key_questionnaire_link");
        ic.i.f9941f.u(strConcat, "key_questionnaire_market_date");
        ic.i.f9941f.r(i9, "key_questionnaire_market_duration_limit");
        ic.i.f9941f.r(i10, "key_questionnaire_active_duration_limit");
    }

    public static void l(Context context) {
        boolean zC = ic.i.f9941f.c("key_phone_questionnaire_feature_enabled", false);
        String str = (String) ic.i.f9941f.l("", "key_phone_questionnaire_link");
        int iE = ic.i.f9941f.e(2, "key_phone_questionnaire_delay_show_time");
        StringBuilder sb2 = new StringBuilder("updatePhoneQuestionnaireAlarmIfNeed, enabled:");
        sb2.append(zC);
        sb2.append(", link:");
        sb2.append(str);
        sb2.append(", delayShowTime:");
        dc.a.r(sb2, iE, "QuestionnaireStrategy");
        if (!zC) {
            if (ic.i.f9941f.g("key_phone_questionnaire_alarm_time", 0L) != 0) {
                n8.l.c("QuestionnaireStrategy", "RUS disabled phone questionnaire, cancel the old Alarm");
                a8.e.h(context, "oplus.intent.action.PHONE_QUESTIONNAIRE_NOTIFY", "key_phone_questionnaire_alarm_time", "key_phone_questionnaire_alarm_delay_count");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            n8.l.c("QuestionnaireStrategy", "link empty, skip phone set/update Alarm");
        } else {
            a8.e.N(context, "oplus.intent.action.PHONE_QUESTIONNAIRE_NOTIFY", "key_phone_questionnaire_alarm_time", "key_phone_questionnaire_alarm_delay_count", (((long) iE) * 3600000) + System.currentTimeMillis());
        }
    }

    public static void m(String str, String str2, String str3) {
        n(str, str2, str3, "key_phone_questionnaire_feature_enabled", "key_phone_questionnaire_link", "key_phone_questionnaire_delay_show_time");
    }

    public static void n(String str, String str2, String str3, String str4, String str5, String str6) {
        int i9;
        boolean z10 = !TextUtils.isEmpty(str) && str.equals("true");
        if (!str2.startsWith("http://") && !str2.startsWith("https://")) {
            str2 = "";
        }
        try {
            i9 = Integer.parseInt(str3);
        } catch (Exception e3) {
            n8.l.c("ConfigUpdateUtil", "failed parsing value " + e3.getMessage());
            i9 = 2;
        }
        n8.l.c("ConfigUpdateUtil", "updateQuestionnaireConfig config value, questionnaireFeatureEnabled:" + z10 + ", questionnaireLink:" + str2 + ", delayShowTime:" + i9 + " hours");
        ic.i.f9941f.p(str4, z10);
        ic.i.f9941f.u(str2, str5);
        ic.i.f9941f.r(i9, str6);
    }

    public static void o(Context context) {
        boolean zC = ic.i.f9941f.c("key_tablet_questionnaire_feature_enabled", false);
        String str = (String) ic.i.f9941f.l("", "key_tablet_questionnaire_link");
        int iE = ic.i.f9941f.e(2, "key_tablet_questionnaire_delay_show_time");
        StringBuilder sb2 = new StringBuilder("updateTabletQuestionnaireAlarmIfNeed, enabled:");
        sb2.append(zC);
        sb2.append(", link:");
        sb2.append(str);
        sb2.append(", delayShowTime:");
        dc.a.r(sb2, iE, "QuestionnaireStrategy");
        if (!zC) {
            if (ic.i.f9941f.g("key_tablet_questionnaire_alarm_time", 0L) != 0) {
                n8.l.c("QuestionnaireStrategy", "RUS disabled tablet questionnaire, cancel the old Alarm");
                a8.e.h(context, "oplus.intent.action.TABLET_QUESTIONNAIRE_NOTIFY", "key_tablet_questionnaire_alarm_time", "key_tablet_questionnaire_alarm_delay_count");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            n8.l.c("QuestionnaireStrategy", "link empty, skip tablet set/update Alarm");
        } else {
            a8.e.N(context, "oplus.intent.action.TABLET_QUESTIONNAIRE_NOTIFY", "key_tablet_questionnaire_alarm_time", "key_tablet_questionnaire_alarm_delay_count", (((long) iE) * 3600000) + System.currentTimeMillis());
        }
    }

    public static void p(String str, String str2, String str3) {
        n(str, str2, str3, "key_tablet_questionnaire_feature_enabled", "key_tablet_questionnaire_link", "key_tablet_questionnaire_delay_show_time");
    }

    public static void q(Context context) {
        boolean zC = ic.i.f9941f.c("key_upgrade_satisfaction_questionnaire_feature_enabled", false);
        String str = (String) ic.i.f9941f.l("", "key_upgrade_satisfaction_questionnaire_link");
        int iE = ic.i.f9941f.e(2, "key_upgrade_satisfaction_questionnaire_delay_show_time");
        StringBuilder sb2 = new StringBuilder("updateUpgradeSatisfactionQuestionnaireAlarmIfNeed, enabled:");
        sb2.append(zC);
        sb2.append(", link:");
        sb2.append(str);
        sb2.append(", delayShowTime:");
        dc.a.r(sb2, iE, "QuestionnaireStrategy");
        if (!zC) {
            if (ic.i.f9941f.g("key_upgrade_satisfaction_questionnaire_alarm_time", 0L) != 0) {
                n8.l.c("QuestionnaireStrategy", "RUS disabled upgrade satisfaction questionnaire, cancel the old Alarm");
                a8.e.h(context, "oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_NOTIFY", "key_upgrade_satisfaction_questionnaire_alarm_time", "key_upgrade_satisfaction_questionnaire_alarm_delay_count");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            n8.l.c("QuestionnaireStrategy", "link is empty, skip upgrade satisfaction set/update Alarm");
        } else {
            a8.e.N(context, "oplus.intent.action.UPGRADE_SATISFACTION_QUESTIONNAIRE_NOTIFY", "key_upgrade_satisfaction_questionnaire_alarm_time", "key_upgrade_satisfaction_questionnaire_alarm_delay_count", (((long) iE) * 3600000) + System.currentTimeMillis());
        }
    }

    public static void r(String str, String str2, String str3) {
        n(str, str2, str3, "key_upgrade_satisfaction_questionnaire_feature_enabled", "key_upgrade_satisfaction_questionnaire_link", "key_upgrade_satisfaction_questionnaire_delay_show_time");
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0366  */
    /* JADX WARN: Code duplicated, block: B:227:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:266:0x0592  */
    /* JADX WARN: Code duplicated, block: B:305:0x0635  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(String str) {
        String str2;
        int i9;
        int i10;
        int i11;
        String strNextText;
        int i12;
        byte b4;
        byte b6;
        byte b10;
        String str3;
        byte b11;
        String str4 = "upgrade_testing_notify_version";
        if (str.isEmpty()) {
            return;
        }
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.nextTag();
            while (true) {
                int next = xmlPullParserNewPullParser.next();
                if (next == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if ("InstallDelaySingleAlarm".equals(name)) {
                        String strNextText2 = xmlPullParserNewPullParser.nextText();
                        e(strNextText2 != null ? Integer.parseInt(strNextText2) : 1);
                    } else if ("otaStateTrackTime".equals(name)) {
                        String strNextText3 = xmlPullParserNewPullParser.nextText();
                        if (strNextText3 != null) {
                            j(strNextText3);
                        }
                    } else if ("ota_auto_download_interval_tag".equals(name)) {
                        String strNextText4 = xmlPullParserNewPullParser.nextText();
                        if (strNextText4 != null) {
                            i(strNextText4);
                        }
                    } else if ("ota_auto_install_time_tag".equals(name)) {
                        String strNextText5 = xmlPullParserNewPullParser.nextText();
                        if (strNextText5 != null) {
                            d(strNextText5);
                        }
                    } else if ("ota_all_download_space_tag".equals(name)) {
                        String strNextText6 = xmlPullParserNewPullParser.nextText();
                        if (strNextText6 != null) {
                            h(strNextText6);
                        }
                    } else if ("ota_trigger_report_data_tag".equals(name)) {
                        String strNextText7 = xmlPullParserNewPullParser.nextText();
                        if (strNextText7 != null) {
                            k(Integer.valueOf(strNextText7).intValue());
                        }
                    } else {
                        boolean zEquals = "JobSchedulerDeepsleepDelayTime".equals(name);
                        Context context = this.f9653b;
                        if (zEquals) {
                            String strNextText8 = xmlPullParserNewPullParser.nextText();
                            if (strNextText8 != null) {
                                new ic.h(context, 0).s("jobscheduler_deepsleep_delay_time", Long.parseLong(strNextText8));
                            }
                        } else if ("notify-version".equals(name)) {
                            String strNextText9 = xmlPullParserNewPullParser.nextText();
                            if (strNextText9 != null) {
                                ic.h hVar = new ic.h(context, 0);
                                String strJ = hVar.j(str4, "0");
                                if (b.f9630h && Integer.parseInt(strNextText9) > Integer.parseInt(strJ)) {
                                    hVar.o(str4, strNextText9);
                                    hVar.p("upgrade_testing_notify_flag", true);
                                    n8.g.r2(1, context);
                                }
                            }
                        } else if ("date-begin".equals(name)) {
                            String strNextText10 = xmlPullParserNewPullParser.nextText();
                            if (strNextText10 != null) {
                                new ic.h(context, 0).o("upgrade_testing_notify_version_date_begin", strNextText10);
                            }
                        } else if ("date-end".equals(name)) {
                            String strNextText11 = xmlPullParserNewPullParser.nextText();
                            if (strNextText11 != null) {
                                new ic.h(context, 0).o("upgrade_testing_notify_version_date_end", strNextText11);
                            }
                        } else {
                            if ((n8.g.b0(context) + "-title").equals(name)) {
                                String strNextText12 = xmlPullParserNewPullParser.nextText();
                                if (strNextText12 != null) {
                                    new ic.h(context, 0).o("upgrade_testing_notify_title", strNextText12);
                                }
                            } else {
                                if ((n8.g.b0(context) + "-content").equals(name)) {
                                    String strNextText13 = xmlPullParserNewPullParser.nextText();
                                    if (strNextText13 != null) {
                                        new ic.h(context, 0).o("upgrade_testing_notify_content", strNextText13);
                                    }
                                } else if ("en-title".equals(name)) {
                                    String strNextText14 = xmlPullParserNewPullParser.nextText();
                                    if (strNextText14 != null) {
                                        ic.h hVar2 = new ic.h(context, 0);
                                        if (TextUtils.isEmpty(hVar2.i("upgrade_testing_notify_title"))) {
                                            hVar2.o("upgrade_testing_notify_title", strNextText14);
                                        }
                                    }
                                } else if ("en-content".equals(name)) {
                                    String strNextText15 = xmlPullParserNewPullParser.nextText();
                                    if (strNextText15 != null) {
                                        ic.h hVar3 = new ic.h(context, 0);
                                        if (TextUtils.isEmpty(hVar3.i("upgrade_testing_notify_content"))) {
                                            hVar3.o("upgrade_testing_notify_content", strNextText15);
                                        }
                                    }
                                } else if ("disable_low_storage_strategy_tag".equals(name)) {
                                    String strNextText16 = xmlPullParserNewPullParser.nextText();
                                    n8.l.c("ConfigUpdateUtil", "disable_low_storage_strategy_tag -- value = " + strNextText16);
                                    if (strNextText16 != null) {
                                        new ic.h(context, 0).r(Integer.parseInt(strNextText16), "key_disable_low_storage_strategy");
                                    }
                                } else if ("disable_compability_dialog_tag".equals(name)) {
                                    String strNextText17 = xmlPullParserNewPullParser.nextText();
                                    n8.l.c("ConfigUpdateUtil", "disable_compability_dialog_tag -- value = " + strNextText17);
                                    if (strNextText17 != null) {
                                        new ic.h(context, 0).r(Integer.parseInt(strNextText17), "key_disable_compability_dialog");
                                    }
                                } else if ("ota_download_thread_number".equals(name)) {
                                    String strNextText18 = xmlPullParserNewPullParser.nextText();
                                    n8.l.c("ConfigUpdateUtil", "ota_download_threads_number -- value = " + strNextText18);
                                    if (strNextText18 != null) {
                                        int i13 = Integer.parseInt(strNextText18);
                                        new ic.h(context, 0).r(i13 < 1 ? 1 : Math.min(i13, 8), "key_download_threads_number");
                                    }
                                } else if ("disable_ota_install_check_tag".equals(name)) {
                                    String strNextText19 = xmlPullParserNewPullParser.nextText();
                                    n8.l.c("ConfigUpdateUtil", "disable_ota_install_check_tag -- value = " + strNextText19);
                                    if (strNextText19 != null) {
                                        new ic.h(context, 0).r(Integer.parseInt(strNextText19), "key_disable_ota_install_check");
                                    }
                                } else {
                                    if ("ota_shelf_filter_time_out".equals(name)) {
                                        String strNextText20 = xmlPullParserNewPullParser.nextText();
                                        n8.l.c("ConfigUpdateUtil", "ota_shelf_filter_time_out_tag -- value = " + strNextText20);
                                        if (strNextText20 != null) {
                                            ic.i.v().s("key_ota_shelf_filter_time_out", Long.parseLong(strNextText20));
                                        }
                                    } else {
                                        int i14 = 3;
                                        if ("new_user_questionnaire_tag".equals(name)) {
                                            n8.l.c("ConfigUpdateUtil", "new_user_questionnaire_tag -- start ");
                                            int eventType = xmlPullParserNewPullParser.getEventType();
                                            str2 = str4;
                                            i11 = next;
                                            String strNextText21 = "false";
                                            String strNextText22 = "";
                                            String strNextText23 = strNextText22;
                                            String strNextText24 = strNextText23;
                                            String strNextText25 = strNextText24;
                                            while (true) {
                                                if (eventType == i14 && xmlPullParserNewPullParser.getName().equals("new_user_questionnaire_tag")) {
                                                    g(strNextText21, strNextText25, strNextText22, strNextText23, strNextText24);
                                                    f(context);
                                                } else {
                                                    if (eventType == 2) {
                                                        String name2 = xmlPullParserNewPullParser.getName();
                                                        str3 = strNextText22;
                                                        switch (name2.hashCode()) {
                                                            case -2015102441:
                                                                if (!name2.equals("questionnaire_market_duration_limit")) {
                                                                    b11 = -1;
                                                                } else {
                                                                    b11 = 3;
                                                                }
                                                                break;
                                                            case -639953828:
                                                                if (!name2.equals("questionnaire_feature_enabled")) {
                                                                    b11 = -1;
                                                                } else {
                                                                    b11 = 0;
                                                                }
                                                                break;
                                                            case -169287155:
                                                                if (!name2.equals("questionnaire_active_duration_limit")) {
                                                                    b11 = -1;
                                                                } else {
                                                                    b11 = 4;
                                                                }
                                                                break;
                                                            case 713779509:
                                                                if (!name2.equals("questionnaire_market_date")) {
                                                                    b11 = -1;
                                                                } else {
                                                                    b11 = 2;
                                                                }
                                                                break;
                                                            case 2077387030:
                                                                if (!name2.equals("questionnaire_link")) {
                                                                    b11 = -1;
                                                                } else {
                                                                    b11 = 1;
                                                                }
                                                                break;
                                                            default:
                                                                b11 = -1;
                                                                break;
                                                        }
                                                        if (b11 == 0) {
                                                            strNextText21 = xmlPullParserNewPullParser.nextText();
                                                        } else if (b11 != 1) {
                                                            if (b11 == 2) {
                                                                strNextText22 = xmlPullParserNewPullParser.nextText();
                                                            } else if (b11 == 3) {
                                                                strNextText23 = xmlPullParserNewPullParser.nextText();
                                                            } else if (b11 != 4) {
                                                                n8.l.c("ConfigUpdateUtil", "invalid tagName: " + name2);
                                                            } else {
                                                                strNextText24 = xmlPullParserNewPullParser.nextText();
                                                            }
                                                            eventType = xmlPullParserNewPullParser.next();
                                                            i14 = 3;
                                                        } else {
                                                            strNextText25 = xmlPullParserNewPullParser.nextText();
                                                        }
                                                    } else {
                                                        str3 = strNextText22;
                                                    }
                                                    strNextText22 = str3;
                                                    eventType = xmlPullParserNewPullParser.next();
                                                    i14 = 3;
                                                }
                                            }
                                        } else {
                                            str2 = str4;
                                            i11 = next;
                                            if ("feedback_open".equals(name)) {
                                                n8.l.c("ConfigUpdateUtil", "feedback_open -- start ");
                                                String strNextText26 = xmlPullParserNewPullParser.nextText();
                                                n8.l.c("ConfigUpdateUtil", "feedback_open -- value = " + strNextText26);
                                                if (strNextText26 != null) {
                                                    ic.i.v().p("key_disable_feedback", Boolean.parseBoolean(strNextText26));
                                                    if (!Boolean.parseBoolean(strNextText26)) {
                                                        n8.g.D2(context, n8.h.x());
                                                    }
                                                }
                                            } else if ("ota_thermal_delay_enabled".equals(name)) {
                                                String strNextText27 = xmlPullParserNewPullParser.nextText();
                                                n8.l.c("ConfigUpdateUtil", "ota_thermal_delay_enabled -- value = " + strNextText27);
                                                if (strNextText27 != null) {
                                                    ic.i.v().p("key_ota_thermal_delay_enabled", Boolean.parseBoolean(strNextText27));
                                                }
                                            } else if ("ota_thermal_delay_interval".equals(name)) {
                                                String strNextText28 = xmlPullParserNewPullParser.nextText();
                                                n8.l.c("ConfigUpdateUtil", "ota_thermal_delay_interval -- value = " + strNextText28);
                                                if (strNextText28 != null && strNextText28.matches("^\\d+,\\d+,\\d+$")) {
                                                    ic.i.v().o("key_ota_thermal_delay_interval", strNextText28);
                                                }
                                            } else if ("ota_thermal_delay_range".equals(name)) {
                                                String strNextText29 = xmlPullParserNewPullParser.nextText();
                                                n8.l.c("ConfigUpdateUtil", "ota_thermal_delay_range -- value = " + strNextText29);
                                                if (strNextText29 != null && strNextText29.matches("^\\d+,\\d+$")) {
                                                    ic.i.v().o("key_ota_thermal_delay_range", strNextText29);
                                                }
                                            } else if ("upgrade_satisfaction_questionnaire_tag".equals(name)) {
                                                n8.l.c("ConfigUpdateUtil", "upgrade_satisfaction_questionnaire_tag -- start ");
                                                int eventType2 = xmlPullParserNewPullParser.getEventType();
                                                String strNextText30 = "false";
                                                String strNextText31 = "";
                                                String strNextText32 = strNextText31;
                                                while (true) {
                                                    if (eventType2 == 3 && xmlPullParserNewPullParser.getName().equals("upgrade_satisfaction_questionnaire_tag")) {
                                                        r(strNextText30, strNextText31, strNextText32);
                                                        q(context);
                                                    } else {
                                                        if (eventType2 == 2) {
                                                            String name3 = xmlPullParserNewPullParser.getName();
                                                            int iHashCode = name3.hashCode();
                                                            if (iHashCode != -823190036) {
                                                                if (iHashCode != -575129081) {
                                                                    if (iHashCode == -387663482 && name3.equals("upgrade_satisfaction_questionnaire_link")) {
                                                                        b10 = 1;
                                                                    } else {
                                                                        b10 = -1;
                                                                    }
                                                                } else if (name3.equals("upgrade_satisfaction_questionnaire_delay_show_time")) {
                                                                    b10 = 2;
                                                                } else {
                                                                    b10 = -1;
                                                                }
                                                            } else if (name3.equals("upgrade_satisfaction_questionnaire_feature_enabled")) {
                                                                b10 = 0;
                                                            } else {
                                                                b10 = -1;
                                                            }
                                                            if (b10 == 0) {
                                                                strNextText30 = xmlPullParserNewPullParser.nextText();
                                                            } else if (b10 == 1) {
                                                                strNextText31 = xmlPullParserNewPullParser.nextText();
                                                            } else if (b10 != 2) {
                                                                n8.l.c("ConfigUpdateUtil", "invalid tagName: " + name3);
                                                            } else {
                                                                strNextText32 = xmlPullParserNewPullParser.nextText();
                                                            }
                                                        }
                                                        eventType2 = xmlPullParserNewPullParser.next();
                                                    }
                                                }
                                            } else if ("phone_questionnaire_tag".equals(name)) {
                                                n8.l.c("ConfigUpdateUtil", "phone_questionnaire_tag -- start ");
                                                if (n8.h.O()) {
                                                    n8.l.c("ConfigUpdateUtil", "current machine is tablet, but tag is phone, so do nonting");
                                                } else {
                                                    int eventType3 = xmlPullParserNewPullParser.getEventType();
                                                    String strNextText33 = "false";
                                                    String strNextText34 = "";
                                                    String strNextText35 = strNextText34;
                                                    while (true) {
                                                        if (eventType3 == 3 && xmlPullParserNewPullParser.getName().equals("phone_questionnaire_tag")) {
                                                            m(strNextText33, strNextText34, strNextText35);
                                                            l(context);
                                                        } else {
                                                            if (eventType3 == 2) {
                                                                String name4 = xmlPullParserNewPullParser.getName();
                                                                int iHashCode2 = name4.hashCode();
                                                                if (iHashCode2 != 1120357707) {
                                                                    if (iHashCode2 != 1368418662) {
                                                                        if (iHashCode2 == 1399877511 && name4.equals("phone_questionnaire_link")) {
                                                                            b6 = 1;
                                                                        } else {
                                                                            b6 = -1;
                                                                        }
                                                                    } else if (name4.equals("phone_questionnaire_delay_show_time")) {
                                                                        b6 = 2;
                                                                    } else {
                                                                        b6 = -1;
                                                                    }
                                                                } else if (name4.equals("phone_questionnaire_feature_enabled")) {
                                                                    b6 = 0;
                                                                } else {
                                                                    b6 = -1;
                                                                }
                                                                if (b6 == 0) {
                                                                    strNextText33 = xmlPullParserNewPullParser.nextText();
                                                                } else if (b6 == 1) {
                                                                    strNextText34 = xmlPullParserNewPullParser.nextText();
                                                                } else if (b6 != 2) {
                                                                    n8.l.c("ConfigUpdateUtil", "invalid tagName: " + name4);
                                                                } else {
                                                                    strNextText35 = xmlPullParserNewPullParser.nextText();
                                                                }
                                                            }
                                                            eventType3 = xmlPullParserNewPullParser.next();
                                                        }
                                                    }
                                                }
                                            } else if ("table_questionnaire_tag".equals(name)) {
                                                n8.l.c("ConfigUpdateUtil", "table_questionnaire_tag -- start ");
                                                if (n8.h.O()) {
                                                    int eventType4 = xmlPullParserNewPullParser.getEventType();
                                                    String strNextText36 = "false";
                                                    String strNextText37 = "";
                                                    String strNextText38 = strNextText37;
                                                    while (true) {
                                                        if (eventType4 == 3 && xmlPullParserNewPullParser.getName().equals("table_questionnaire_tag")) {
                                                            p(strNextText36, strNextText37, strNextText38);
                                                            o(context);
                                                        } else {
                                                            if (eventType4 == 2) {
                                                                String name5 = xmlPullParserNewPullParser.getName();
                                                                int iHashCode3 = name5.hashCode();
                                                                if (iHashCode3 != -1107893333) {
                                                                    if (iHashCode3 != -859832378) {
                                                                        if (iHashCode3 == 1310659879 && name5.equals("table_questionnaire_link")) {
                                                                            b4 = 1;
                                                                        } else {
                                                                            b4 = -1;
                                                                        }
                                                                    } else if (name5.equals("table_questionnaire_delay_show_time")) {
                                                                        b4 = 2;
                                                                    } else {
                                                                        b4 = -1;
                                                                    }
                                                                } else if (name5.equals("table_questionnaire_feature_enabled")) {
                                                                    b4 = 0;
                                                                } else {
                                                                    b4 = -1;
                                                                }
                                                                if (b4 == 0) {
                                                                    strNextText36 = xmlPullParserNewPullParser.nextText();
                                                                } else if (b4 == 1) {
                                                                    strNextText37 = xmlPullParserNewPullParser.nextText();
                                                                } else if (b4 != 2) {
                                                                    n8.l.c("ConfigUpdateUtil", "invalid tagName: " + name5);
                                                                } else {
                                                                    strNextText38 = xmlPullParserNewPullParser.nextText();
                                                                }
                                                            }
                                                            eventType4 = xmlPullParserNewPullParser.next();
                                                        }
                                                    }
                                                } else {
                                                    n8.l.c("ConfigUpdateUtil", "current machine is not tablet, but tag is tablet, so do nonting");
                                                }
                                            } else if ("sell_mode_sota_reboot_in_advance_time".equals(name) && (strNextText = xmlPullParserNewPullParser.nextText()) != null) {
                                                try {
                                                    i12 = Integer.parseInt(strNextText);
                                                } catch (Exception e3) {
                                                    n8.l.c("ConfigUpdateUtil", "failed parsing value " + e3.getMessage());
                                                    i12 = 30;
                                                }
                                                ic.i.v().r(i12, "key_sell_mode_sota_reboot_in_advance_time");
                                                dd.a.l(context.getApplicationContext());
                                            }
                                        }
                                        i9 = i11;
                                    }
                                    i10 = 1;
                                }
                                str2 = str4;
                                i9 = next;
                                i10 = 1;
                            }
                        }
                    }
                    str2 = str4;
                    i9 = next;
                    i10 = 1;
                } else {
                    str2 = str4;
                    i9 = next;
                    i10 = 1;
                }
                if (i9 == i10) {
                    return;
                } else {
                    str4 = str2;
                }
            }
            n8.l.c("ConfigUpdateUtil", "notify nothing");
        } catch (IOException | IndexOutOfBoundsException | NullPointerException | NumberFormatException | XmlPullParserException e10) {
            n8.l.e("ConfigUpdateUtil", "failed parsing ", e10);
        }
    }

    public final void d(String str) {
        try {
            if (!str.contains("#")) {
                throw new Exception("format error");
            }
            String[] strArrSplit = str.split("#");
            this.f9654e = Integer.parseInt(strArrSplit[0]);
            int i9 = Integer.parseInt(strArrSplit[1]);
            this.f9655f = i9;
            if (this.f9654e < 0 || i9 < 0) {
                throw new Exception("negative error!");
            }
        } catch (Exception e3) {
            n8.l.c("ConfigUpdateUtil", "failed parsing value " + e3);
            this.f9654e = 120;
            this.f9655f = 300;
        }
    }

    public final void e(int i9) {
        try {
            this.f9652a = i9;
        } catch (NumberFormatException e3) {
            this.f9652a = 1;
            n8.l.g("ConfigUpdateUtil", "failed parsing value " + e3);
        }
    }

    public final void h(String str) {
        try {
            long j2 = Long.parseLong(str);
            this.f9656g = j2;
            if (j2 > 0) {
            } else {
                throw new Exception("error all number!");
            }
        } catch (Exception e3) {
            n8.l.c("ConfigUpdateUtil", "failed parsing value " + e3);
            this.f9656g = -1L;
        }
    }

    public final void i(String str) {
        try {
            this.d = ((long) Integer.parseInt(str)) * 3600000;
        } catch (NumberFormatException e3) {
            this.d = 28800000L;
            n8.l.c("ConfigUpdateUtil", "failed parsing value " + e3);
        }
    }

    public final void j(String str) {
        try {
            this.c = Integer.parseInt(str);
        } catch (NumberFormatException e3) {
            this.c = 3;
            n8.l.g("ConfigUpdateUtil", "failed parsing value " + e3);
        }
    }

    public final void k(int i9) {
        try {
            this.f9657h = ((long) i9) * 86400000;
        } catch (NumberFormatException e3) {
            this.f9657h = 604800000L;
            n8.l.g("ConfigUpdateUtil", "failed parsing value " + e3);
        }
    }
}
