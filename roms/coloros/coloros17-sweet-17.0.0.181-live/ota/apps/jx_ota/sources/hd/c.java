package hd;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f9649b;

    public /* synthetic */ c(d dVar, int i9) {
        this.f9648a = i9;
        this.f9649b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f9648a) {
            case 0:
                n8.l.c("ConfigUpdateUtil", "update delay time list");
                d dVar = this.f9649b;
                String strA = d.a(dVar, "sys_ota_alarmtime_list");
                if (strA != null) {
                    dVar.c(strA);
                    Context context = dVar.f9653b;
                    dVar.getClass();
                    n8.l.c("ConfigUpdateUtil", "1.write delay time list");
                    n8.l.c("ConfigUpdateUtil", "mOtaStateTrackerTime-->" + dVar.c);
                    n8.l.c("ConfigUpdateUtil", "2.update data strategy control time list");
                    n8.l.c("ConfigUpdateUtil", "mAutoDownloadInterval-->" + dVar.d);
                    n8.l.c("ConfigUpdateUtil", "mAutoInstallStart-->" + dVar.f9654e);
                    n8.l.c("ConfigUpdateUtil", "mAutoInstallend-->" + dVar.f9655f);
                    n8.l.c("ConfigUpdateUtil", "mOtaAllDownloadSpace-->" + dVar.f9656g);
                    n8.l.c("ConfigUpdateUtil", "4. update ota scan repair list");
                    n8.l.c("ConfigUpdateUtil", "mOtaTriggerReport-->" + dVar.f9657h);
                    ic.h hVar = new ic.h(context, 1);
                    hVar.r(dVar.f9652a, "com.oplus.ota.install_delay_single_time");
                    hVar.r(dVar.c, "ota_state_track_begin_delay_time");
                    hVar.s("ota_auto_download_interval_tag", dVar.d);
                    hVar.u(dVar.f9654e + "#" + dVar.f9655f, "ota_auto_install_time_tag");
                    hVar.s("ota_all_download_space_tag", dVar.f9656g);
                    hVar.s("ota_trigger_report_data_tag", dVar.f9657h);
                }
                break;
            case 1:
                n8.l.c("ConfigUpdateUtil", "update upgrade testing notify!");
                d dVar2 = this.f9649b;
                String strA2 = d.a(dVar2, "sys_ota_upgrade_testing_notify");
                if (strA2 != null) {
                    dVar2.c(strA2);
                }
                break;
            default:
                n8.l.c("ConfigUpdateUtil", "update upgrade satisfaction questionnaire list");
                String strA3 = d.a(this.f9649b, "sys_ota_upgrade_satisfaction_questionnaire_list");
                if (strA3 != null) {
                    d dVar3 = this.f9649b;
                    dVar3.getClass();
                    if (TextUtils.isEmpty(strA3)) {
                        n8.l.c("ConfigUpdateUtil", "parserUpgradeSatisfactionQuestionnaireXml xml is empty, do nothing");
                    } else {
                        try {
                            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                            xmlPullParserNewPullParser.setInput(new StringReader(strA3));
                            String strNextText = null;
                            String strNextText2 = null;
                            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                                if (eventType == 2) {
                                    String name = xmlPullParserNewPullParser.getName();
                                    if (BRPluginConfig.VERSION.equals(name)) {
                                        strNextText = xmlPullParserNewPullParser.nextText();
                                    } else if ("upgrade_satisfaction_questionnaire_clear_alarm".equals(name)) {
                                        strNextText2 = xmlPullParserNewPullParser.nextText();
                                    }
                                }
                            }
                            n8.l.c("ConfigUpdateUtil", "parserUpgradeSatisfactionQuestionnaireXml rusVersion:" + strNextText + ", clearAlarm:" + strNextText2);
                            if (!"true".equals(strNextText2)) {
                                n8.l.c("ConfigUpdateUtil", "processQuestionnaireClearCommand clear field is not true, do nothing");
                            } else if (TextUtils.isEmpty(strNextText)) {
                                n8.l.d("ConfigUpdateUtil", "processQuestionnaireClearCommand rus version is empty, do nothing");
                            } else if (strNextText.equals((String) ic.i.f9941f.l("", "questionnaire_rus_clear_handled_version"))) {
                                n8.l.c("ConfigUpdateUtil", "processQuestionnaireClearCommand rus version " + strNextText + " already handled, skip");
                            } else {
                                if (ic.i.f9941f.g("expect_show_questionnaire_time", 0L) > 0) {
                                    n8.l.c("ConfigUpdateUtil", "processQuestionnaireClearCommand clear local questionnaire task");
                                    dd.a.p(dVar3.f9653b);
                                } else {
                                    n8.l.c("ConfigUpdateUtil", "processQuestionnaireClearCommand no unshown questionnaire task, skip clear");
                                }
                                ic.i.f9941f.u(strNextText, "questionnaire_rus_clear_handled_version");
                            }
                        } catch (IOException | NullPointerException | XmlPullParserException e3) {
                            n8.l.e("ConfigUpdateUtil", "parserUpgradeSatisfactionQuestionnaireXml parse failed, do nothing", e3);
                        }
                    }
                }
                break;
        }
    }
}
