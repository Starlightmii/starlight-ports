package dd;

import a8.e;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import ic.i;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8592b;

    public /* synthetic */ b(Context context, int i9) {
        this.f8591a = i9;
        this.f8592b = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f8591a) {
            case 0:
                long jF0 = g.f0(hd.b.f9625a);
                if (jF0 != 0) {
                    l.c("QuestionnaireStrategy", "save questionnaire active time:" + jF0);
                    Settings.System.putLong(this.f8592b.getContentResolver(), "key_questionnaire_active_time", jF0);
                }
                break;
            default:
                if (Settings.System.getLong(this.f8592b.getContentResolver(), "key_questionnaire_active_time", 0L) == 0) {
                    long jF1 = g.f0(hd.b.f9625a);
                    if (jF1 != 0) {
                        l.c("ConfigUpdateUtil", "save questionnaire active time:" + jF1);
                        Settings.System.putLong(this.f8592b.getContentResolver(), "key_questionnaire_active_time", jF1);
                    }
                }
                Context context = this.f8592b;
                boolean zC = i.f9941f.c("key_questionnaire_feature_enabled", false);
                String str = (String) i.f9941f.l("", "key_questionnaire_link");
                String str2 = (String) i.f9941f.l("", "key_questionnaire_market_date");
                long jW = g.w(str2);
                int iE = i.f9941f.e(14, "key_questionnaire_market_duration_limit");
                long j2 = Settings.System.getLong(context.getContentResolver(), "key_questionnaire_active_time", 0L);
                int iE2 = i.f9941f.e(7, "key_questionnaire_active_duration_limit");
                long jCurrentTimeMillis = System.currentTimeMillis();
                l.c("QuestionnaireStrategy", "updateNewUserQuestionnaireAlarmIfNeed, enabled:" + zC + ", link:" + str + ", marketDateStr:" + str2 + ", marketTime:" + jW + ", marketLimit:" + iE + ", activeLimit:" + iE2 + ", activeTime:" + j2 + ", currentTime:" + jCurrentTimeMillis);
                if (zC) {
                    if (!TextUtils.isEmpty(str) && jW != 0 && j2 != 0) {
                        if (j2 < jW) {
                            l.c("QuestionnaireStrategy", "activeTime less than marketTime, skip set/update Alarm");
                            break;
                        } else {
                            long j3 = ((long) iE2) * 86400000;
                            long j4 = (((long) iE) * 86400000) + jW + j3;
                            if (jCurrentTimeMillis < jW || jCurrentTimeMillis > j4) {
                                l.c("QuestionnaireStrategy", "user not meet questionnaire conditions");
                                break;
                            } else {
                                long j10 = j2 + j3;
                                if (e.H(j10)) {
                                    e.N(context, "oplus.intent.action.NEW_USER_QUESTIONNAIRE_NOTIFY", "key_questionnaire_alarm_time", "key_questionnaire_alarm_delay_count", j10);
                                    break;
                                }
                            }
                        }
                    } else {
                        l.c("QuestionnaireStrategy", "link or marketTime or activeTime is empty, skip set/update Alarm");
                        break;
                    }
                } else {
                    if (i.f9941f.g("key_questionnaire_alarm_time", 0L) != 0) {
                        l.c("QuestionnaireStrategy", "RUS disabled questionnaire, cancel the old Alarm");
                        e.h(context, "oplus.intent.action.NEW_USER_QUESTIONNAIRE_NOTIFY", "key_questionnaire_alarm_time", "key_questionnaire_alarm_delay_count");
                    }
                    break;
                }
                break;
        }
    }
}
