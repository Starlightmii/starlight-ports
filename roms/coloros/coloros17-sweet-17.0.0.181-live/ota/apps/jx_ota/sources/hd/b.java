package hd;

import android.content.Context;
import android.provider.Settings;
import com.oplus.ota.OTAApplication;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static String A;
    public static boolean B;
    public static boolean C;
    public static String D;
    public static final List E = Arrays.asList("com.oplus.ota.component_update_url", "com.oplus.ota.contributors_url", "com.oplus.ota.new_appointment_url", "com.oplus.ota.recruit_promote_url", "com.oplus.ota.recruit_type_url", "com.oplus.ota.show_appointment_entry", "com.oplus.ota.cellular_download_choice_type", "com.oplus.ota.show_enterprise_update_entry", "com.oplus.ota.allow_auto_download_under_wifi", "com.oplus.ota.later_button_exist", "com.oplus.ota.notify_low_memory", "com.oplus.ota.not_in_wifi_dialog_type", "com.oplus.ota.show_version_type", "com.oplus.ota.allow_download_under_2g", "com.oplus.ota.allow_download_under_roaming", "com.oplus.ota.enterprise_url", "com.oplus.ota.show_confidential_version", "com.oplus.ota.questionnaire_support", "com.oplus.ota.print_log", "com.oplus.ota.ab_streaming_enabled", "com.oplus.ota.hide_subversion", "com.oplus.ota.use_gota", "com.oplus.ota.skin_thermal_threshold", "com.oplus.ota.pubkey", "com.oplus.ota.pubkey_ver", "com.oplus.ota.customized_auto_download_type", "com.oplus.ota.compability_support", "com.oplus.ota.cellular_download_notice_string", "com.oplus.ota.brand", "com.oplus.ota.install_check_support", "com.oplus.ota.feedback_activity_region_mark");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f9625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f9626b;
    public static String c;
    public static String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f9627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f9628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f9629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f9630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f9631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f9632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f9633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f9634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f9635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f9636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f9637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f9638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f9639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f9640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f9641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f9642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f9643u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f9644v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static float f9645w;
    public static int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f9646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f9647z;

    public static void a(OTAApplication oTAApplication) {
        int iE;
        int i9;
        if (x != -1 && (iE = ic.i.f9941f.e(-1, "already_customized_auto_download_type")) != (i9 = x)) {
            if (i9 < 0 || i9 > 3) {
                n8.l.c("AppFeature", "sCustomizedAutoDownloadType out of range!");
            } else {
                Settings.Global.putInt(oTAApplication.getContentResolver(), "auto_download_network_type", x);
                n8.g.h2(x, oTAApplication);
                ic.i.f9941f.r(x, "already_customized_auto_download_type");
                StringBuilder sb2 = new StringBuilder("Change auto_download_network_type from ");
                sb2.append(iE);
                sb2.append(" to ");
                dc.a.r(sb2, x, "AppFeature");
            }
        }
        if (n8.h.O()) {
            f9631i = 3;
            dc.a.r(new StringBuilder("choose wifi switch item :"), f9631i, "AppFeature");
        }
    }

    public static boolean b(Context context) {
        return o8.d.b(context.getContentResolver(), "com.oplus.ota.show_appointment_entry", true);
    }

    public static boolean c(Context context) {
        return o8.d.b(context.getContentResolver(), "com.oplus.ota.use_gota", false);
    }

    public static void d() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            n8.l.g("AppFeature", "printConfig currentTimeMillis : " + jCurrentTimeMillis);
            if (f9641s) {
                n8.l.g("AppFeature", "com.oplus.ota.component_update_url : " + f9625a);
                n8.l.g("AppFeature", "com.oplus.ota.enterprise_url : " + f9638p);
                n8.l.g("AppFeature", "com.oplus.ota.contributors_url : " + f9626b);
                n8.l.g("AppFeature", "com.oplus.ota.new_appointment_url : " + d);
                n8.l.g("AppFeature", "com.oplus.ota.recruit_promote_url : " + c);
                n8.l.g("AppFeature", "com.oplus.ota.recruit_type_url : " + f9627e);
                n8.l.g("AppFeature", "com.oplus.ota.feedback_h5_url : " + f9628f);
                n8.l.g("AppFeature", "com.oplus.ota.feedback_server_url : " + f9629g);
            }
            n8.l.g("AppFeature", "com.oplus.ota.show_appointment_entry : " + f9630h);
            n8.l.g("AppFeature", "com.oplus.ota.cellular_download_choice_type : " + f9631i);
            n8.l.g("AppFeature", "com.oplus.ota.show_enterprise_update_entry : " + f9632j);
            n8.l.g("AppFeature", "com.oplus.ota.allow_auto_download_under_wifi : " + f9633k);
            n8.l.g("AppFeature", "com.oplus.ota.later_button_exist : " + f9634l);
            n8.l.g("AppFeature", "com.oplus.ota.notify_low_memory : " + f9635m);
            n8.l.g("AppFeature", "com.oplus.ota.show_version_type : " + f9636n);
            n8.l.g("AppFeature", "com.oplus.ota.allow_download_under_2g : " + f9637o);
            n8.l.g("AppFeature", "com.oplus.ota.show_confidential_version : " + f9639q);
            n8.l.g("AppFeature", "com.oplus.ota.questionnaire_support : " + f9640r);
            n8.l.g("AppFeature", "com.oplus.ota.print_log : " + f9641s);
            n8.l.g("AppFeature", "com.oplus.ota.ab_streaming_enabled : " + f9642t);
            n8.l.g("AppFeature", "com.oplus.ota.hide_subversion : " + f9643u);
            n8.l.g("AppFeature", "com.oplus.ota.use_gota : " + f9644v);
            n8.l.g("AppFeature", "com.oplus.ota.skin_thermal_threshold : " + f9645w);
            n8.l.g("AppFeature", "com.oplus.ota.customized_auto_download_type : " + x);
            n8.l.g("AppFeature", "com.oplus.ota.compability_support : " + f9646y);
            n8.l.g("AppFeature", "com.oplus.ota.install_check_support : " + B);
            n8.l.g("AppFeature", "com.oplus.ota.cellular_download_notice_string : " + f9647z);
            n8.l.g("AppFeature", "com.oplus.ota.brand : " + A);
            n8.l.g("AppFeature", "com.oplus.ota.allow_download_under_roaming : " + C);
            n8.l.g("AppFeature", "com.oplus.ota.feedback_activity_region_mark : " + D);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            n8.l.g("AppFeature", "printConfig currentTimeMillis : " + jCurrentTimeMillis2 + " ,cost time(ms) :" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
