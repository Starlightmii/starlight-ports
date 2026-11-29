package r8;

import android.content.SharedPreferences;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public long A;
    public long B;
    public int C;
    public int D;
    public boolean E;
    public HashMap F;
    public boolean G;
    public boolean H;
    public String I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public int N;
    public String O;
    public String P;
    public String Q;
    public int R;
    public SharedPreferences S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f8666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f8667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8668c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8673i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f8674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f8675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f8678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8679p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8680q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f8681r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f8682s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8683t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8684u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8685v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f8686w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8687x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f8688y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f8689z;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object a(Object obj, String str) {
        ka.i.e(str, "key");
        if (!this.S.contains(str)) {
            return obj;
        }
        switch (str.hashCode()) {
            case -2084575350:
                if (str.equals("historical_download_failure_reported")) {
                    return Boolean.valueOf(this.f8672h);
                }
                break;
            case -2079633991:
                if (str.equals("pref.install_from")) {
                    return this.f8688y;
                }
                break;
            case -1856351488:
                if (str.equals("pref.prompt_update_times")) {
                    return Integer.valueOf(this.f8684u);
                }
                break;
            case -1789505382:
                if (str.equals("pref.pkg_verity_failed_times")) {
                    return Integer.valueOf(this.f8685v);
                }
                break;
            case -1770287357:
                if (str.equals("pref.query_result_query_cycle_offset")) {
                    return Long.valueOf(this.f8678o);
                }
                break;
            case -1644216581:
                if (str.equals("pref.company_force_upgrade")) {
                    return Boolean.valueOf(this.G);
                }
                break;
            case -1478474620:
                if (str.equals("user_uninstall_reported")) {
                    return Boolean.valueOf(this.f8673i);
                }
                break;
            case -1463427616:
                if (str.equals("pref.wifi_appointment")) {
                    return Integer.valueOf(this.C);
                }
                break;
            case -1302812922:
                if (str.equals("has_pending_cota")) {
                    return Boolean.valueOf(this.K);
                }
                break;
            case -962912128:
                if (str.equals("pref.query_result_zip_md5")) {
                    return this.f8675l;
                }
                break;
            case -892481550:
                if (str.equals("status")) {
                    return Integer.valueOf(this.f8668c);
                }
                break;
            case -834225201:
                if (str.equals("pref.query_result_query_cycle")) {
                    return Integer.valueOf(this.f8677n);
                }
                break;
            case -764717945:
                if (str.equals("pref.last_screenoff_time")) {
                    return Long.valueOf(this.A);
                }
                break;
            case -658687707:
                if (str.equals("pref.mount_company_version_name")) {
                    return this.Q;
                }
                break;
            case -460560017:
                if (str.equals("pref.company_appointment_upgrade")) {
                    return Boolean.valueOf(this.H);
                }
                break;
            case -89012585:
                if (str.equals("pref.pending_verity_version")) {
                    return this.f8686w;
                }
                break;
            case 62527800:
                if (str.equals("pref.company_force_upgrade_resume_from")) {
                    return this.I;
                }
                break;
            case 75713764:
                if (str.equals("pref.cota_has_new_ver")) {
                    return Integer.valueOf(this.f8687x);
                }
                break;
            case 94851343:
                if (str.equals("count")) {
                    return Integer.valueOf(this.d);
                }
                break;
            case 105574826:
                if (str.equals("pref.cancel_update_times")) {
                    return Integer.valueOf(this.f8683t);
                }
                break;
            case 178375045:
                if (str.equals("triggered_has_pac")) {
                    return Boolean.valueOf(this.f8671g);
                }
                break;
            case 203107061:
                if (str.equals("pref.query_result_domain_type")) {
                    return Integer.valueOf(this.f8676m);
                }
                break;
            case 338703037:
                if (str.equals("already_load_count")) {
                    return Integer.valueOf(this.f8670f);
                }
                break;
            case 542531121:
                if (str.equals("pref.mount_company_pkg_name")) {
                    return this.P;
                }
                break;
            case 555993525:
                if (str.equals("pref.trigger_mode")) {
                    return Integer.valueOf(this.N);
                }
                break;
            case 709754331:
                if (str.equals("pac_wlan_notification")) {
                    return Boolean.valueOf(this.j);
                }
                break;
            case 748765778:
                if (str.equals("pref.query_result_silent_download")) {
                    return Boolean.valueOf(this.J);
                }
                break;
            case 855872839:
                if (str.equals("apk_icon_download_failure_list")) {
                    return this.f8674k;
                }
                break;
            case 986165697:
                if (str.equals("pref.query_result_json_data")) {
                    return this.f8681r;
                }
                break;
            case 988804510:
                if (str.equals("pref.report_result_again")) {
                    return Integer.valueOf(this.D);
                }
                break;
            case 992400156:
                if (str.equals("pref.query_result_max_cancel_times")) {
                    return Integer.valueOf(this.f8680q);
                }
                break;
            case 1081088014:
                if (str.equals("pref.query_result_hint_cycle")) {
                    return Integer.valueOf(this.f8679p);
                }
                break;
            case 1097381237:
                if (str.equals("pref.reboot_notify_upgrade")) {
                    return Boolean.valueOf(this.E);
                }
                break;
            case 1245423059:
                if (str.equals("success_count")) {
                    return Integer.valueOf(this.f8669e);
                }
                break;
            case 1328218230:
                if (str.equals("pref.download_from")) {
                    return this.f8689z;
                }
                break;
            case 1470635323:
                if (str.equals("pref.last_cota_ver")) {
                    return this.f8682s;
                }
                break;
            case 1482006469:
                if (str.equals("has_pending_pac")) {
                    return Boolean.valueOf(this.M);
                }
                break;
            case 1513773616:
                if (str.equals("has_pending_company")) {
                    return Boolean.valueOf(this.L);
                }
                break;
            case 1758088718:
                if (str.equals("pref.cota_download_status")) {
                    return Integer.valueOf(this.R);
                }
                break;
            case 1767800910:
                if (str.equals("pref.downloaded_size")) {
                    return Long.valueOf(this.B);
                }
                break;
            case 2077353340:
                if (str.equals("pref.company_orderId")) {
                    return this.O;
                }
                break;
        }
        if (sa.m.J(str, "item_", false)) {
            return this.f8666a.get(Integer.valueOf(Integer.parseInt((String) sa.e.Y(str, new String[]{"_"}).get(1))));
        }
        if (sa.m.J(str, "load_", false)) {
            return this.f8667b.get((String) sa.e.Y(str, new String[]{"_"}).get(1));
        }
        if (!sa.m.J(str, "pref.appointment_install_", false)) {
            return "";
        }
        return this.F.get((String) sa.e.Y(str, new String[]{"_"}).get(2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object b(String str) {
        ka.i.e(str, "key");
        switch (str.hashCode()) {
            case -2084575350:
                if (str.equals("historical_download_failure_reported")) {
                    return Boolean.valueOf(this.f8672h);
                }
                break;
            case -2079633991:
                if (str.equals("pref.install_from")) {
                    return this.f8688y;
                }
                break;
            case -1856351488:
                if (str.equals("pref.prompt_update_times")) {
                    return Integer.valueOf(this.f8684u);
                }
                break;
            case -1789505382:
                if (str.equals("pref.pkg_verity_failed_times")) {
                    return Integer.valueOf(this.f8685v);
                }
                break;
            case -1770287357:
                if (str.equals("pref.query_result_query_cycle_offset")) {
                    return Long.valueOf(this.f8678o);
                }
                break;
            case -1644216581:
                if (str.equals("pref.company_force_upgrade")) {
                    return Boolean.valueOf(this.G);
                }
                break;
            case -1478474620:
                if (str.equals("user_uninstall_reported")) {
                    return Boolean.valueOf(this.f8673i);
                }
                break;
            case -1463427616:
                if (str.equals("pref.wifi_appointment")) {
                    return Integer.valueOf(this.C);
                }
                break;
            case -1302812922:
                if (str.equals("has_pending_cota")) {
                    return Boolean.valueOf(this.K);
                }
                break;
            case -962912128:
                if (str.equals("pref.query_result_zip_md5")) {
                    return this.f8675l;
                }
                break;
            case -892481550:
                if (str.equals("status")) {
                    return Integer.valueOf(this.f8668c);
                }
                break;
            case -834225201:
                if (str.equals("pref.query_result_query_cycle")) {
                    return Integer.valueOf(this.f8677n);
                }
                break;
            case -764717945:
                if (str.equals("pref.last_screenoff_time")) {
                    return Long.valueOf(this.A);
                }
                break;
            case -658687707:
                if (str.equals("pref.mount_company_version_name")) {
                    return this.Q;
                }
                break;
            case -460560017:
                if (str.equals("pref.company_appointment_upgrade")) {
                    return Boolean.valueOf(this.H);
                }
                break;
            case -89012585:
                if (str.equals("pref.pending_verity_version")) {
                    return this.f8686w;
                }
                break;
            case 62527800:
                if (str.equals("pref.company_force_upgrade_resume_from")) {
                    return this.I;
                }
                break;
            case 75713764:
                if (str.equals("pref.cota_has_new_ver")) {
                    return Integer.valueOf(this.f8687x);
                }
                break;
            case 94851343:
                if (str.equals("count")) {
                    return Integer.valueOf(this.d);
                }
                break;
            case 105574826:
                if (str.equals("pref.cancel_update_times")) {
                    return Integer.valueOf(this.f8683t);
                }
                break;
            case 178375045:
                if (str.equals("triggered_has_pac")) {
                    return Boolean.valueOf(this.f8671g);
                }
                break;
            case 203107061:
                if (str.equals("pref.query_result_domain_type")) {
                    return Integer.valueOf(this.f8676m);
                }
                break;
            case 338703037:
                if (str.equals("already_load_count")) {
                    return Integer.valueOf(this.f8670f);
                }
                break;
            case 542531121:
                if (str.equals("pref.mount_company_pkg_name")) {
                    return this.P;
                }
                break;
            case 555993525:
                if (str.equals("pref.trigger_mode")) {
                    return Integer.valueOf(this.N);
                }
                break;
            case 709754331:
                if (str.equals("pac_wlan_notification")) {
                    return Boolean.valueOf(this.j);
                }
                break;
            case 748765778:
                if (str.equals("pref.query_result_silent_download")) {
                    return Boolean.valueOf(this.J);
                }
                break;
            case 855872839:
                if (str.equals("apk_icon_download_failure_list")) {
                    return this.f8674k;
                }
                break;
            case 986165697:
                if (str.equals("pref.query_result_json_data")) {
                    return this.f8681r;
                }
                break;
            case 988804510:
                if (str.equals("pref.report_result_again")) {
                    return Integer.valueOf(this.D);
                }
                break;
            case 992400156:
                if (str.equals("pref.query_result_max_cancel_times")) {
                    return Integer.valueOf(this.f8680q);
                }
                break;
            case 1081088014:
                if (str.equals("pref.query_result_hint_cycle")) {
                    return Integer.valueOf(this.f8679p);
                }
                break;
            case 1097381237:
                if (str.equals("pref.reboot_notify_upgrade")) {
                    return Boolean.valueOf(this.E);
                }
                break;
            case 1245423059:
                if (str.equals("success_count")) {
                    return Integer.valueOf(this.f8669e);
                }
                break;
            case 1328218230:
                if (str.equals("pref.download_from")) {
                    return this.f8689z;
                }
                break;
            case 1470635323:
                if (str.equals("pref.last_cota_ver")) {
                    return this.f8682s;
                }
                break;
            case 1482006469:
                if (str.equals("has_pending_pac")) {
                    return Boolean.valueOf(this.M);
                }
                break;
            case 1513773616:
                if (str.equals("has_pending_company")) {
                    return Boolean.valueOf(this.L);
                }
                break;
            case 1758088718:
                if (str.equals("pref.cota_download_status")) {
                    return Integer.valueOf(this.R);
                }
                break;
            case 1767800910:
                if (str.equals("pref.downloaded_size")) {
                    return Long.valueOf(this.B);
                }
                break;
            case 2077353340:
                if (str.equals("pref.company_orderId")) {
                    return this.O;
                }
                break;
        }
        if (sa.m.J(str, "item_", false)) {
            return this.f8666a.get(Integer.valueOf(Integer.parseInt((String) sa.e.Y(str, new String[]{"_"}).get(1))));
        }
        if (sa.m.J(str, "load_", false)) {
            return this.f8667b.get((String) sa.e.Y(str, new String[]{"_"}).get(1));
        }
        if (!sa.m.J(str, "pref.appointment_install_", false)) {
            return "";
        }
        return this.F.get((String) sa.e.Y(str, new String[]{"_"}).get(2));
    }

    public final void c(String str) {
        ka.i.e(str, "key");
        this.S.edit().remove(str).apply();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void d(Object obj, String str) {
        switch (str.hashCode()) {
            case -2084575350:
                if (str.equals("historical_download_failure_reported")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.f8672h = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -2079633991:
                if (str.equals("pref.install_from")) {
                    this.f8688y = String.valueOf(obj);
                    return;
                }
                break;
            case -1856351488:
                if (str.equals("pref.prompt_update_times")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8684u = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -1789505382:
                if (str.equals("pref.pkg_verity_failed_times")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8685v = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -1770287357:
                if (str.equals("pref.query_result_query_cycle_offset")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Long");
                    this.f8678o = ((Long) obj).longValue();
                    return;
                }
                break;
            case -1644216581:
                if (str.equals("pref.company_force_upgrade")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.G = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1478474620:
                if (str.equals("user_uninstall_reported")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.f8673i = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -1463427616:
                if (str.equals("pref.wifi_appointment")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.C = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -1302812922:
                if (str.equals("has_pending_cota")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.K = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -962912128:
                if (str.equals("pref.query_result_zip_md5")) {
                    this.f8675l = String.valueOf(obj);
                    return;
                }
                break;
            case -892481550:
                if (str.equals("status")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8668c = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -834225201:
                if (str.equals("pref.query_result_query_cycle")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8677n = ((Integer) obj).intValue();
                    return;
                }
                break;
            case -764717945:
                if (str.equals("pref.last_screenoff_time")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Long");
                    this.A = ((Long) obj).longValue();
                    return;
                }
                break;
            case -658687707:
                if (str.equals("pref.mount_company_version_name")) {
                    this.Q = String.valueOf(obj);
                    return;
                }
                break;
            case -460560017:
                if (str.equals("pref.company_appointment_upgrade")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.H = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case -89012585:
                if (str.equals("pref.pending_verity_version")) {
                    this.f8686w = String.valueOf(obj);
                    return;
                }
                break;
            case 62527800:
                if (str.equals("pref.company_force_upgrade_resume_from")) {
                    this.I = String.valueOf(obj);
                    return;
                }
                break;
            case 75713764:
                if (str.equals("pref.cota_has_new_ver")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8687x = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 94851343:
                if (str.equals("count")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.d = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 105574826:
                if (str.equals("pref.cancel_update_times")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8683t = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 178375045:
                if (str.equals("triggered_has_pac")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.f8671g = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 203107061:
                if (str.equals("pref.query_result_domain_type")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8676m = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 338703037:
                if (str.equals("already_load_count")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8670f = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 542531121:
                if (str.equals("pref.mount_company_pkg_name")) {
                    this.P = String.valueOf(obj);
                    return;
                }
                break;
            case 555993525:
                if (str.equals("pref.trigger_mode")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.N = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 709754331:
                if (str.equals("pac_wlan_notification")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.j = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 748765778:
                if (str.equals("pref.query_result_silent_download")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.J = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 855872839:
                if (str.equals("apk_icon_download_failure_list")) {
                    this.f8674k = String.valueOf(obj);
                    return;
                }
                break;
            case 986165697:
                if (str.equals("pref.query_result_json_data")) {
                    this.f8681r = String.valueOf(obj);
                    return;
                }
                break;
            case 988804510:
                if (str.equals("pref.report_result_again")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.D = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 992400156:
                if (str.equals("pref.query_result_max_cancel_times")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8680q = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 1081088014:
                if (str.equals("pref.query_result_hint_cycle")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8679p = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 1097381237:
                if (str.equals("pref.reboot_notify_upgrade")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.E = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1245423059:
                if (str.equals("success_count")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.f8669e = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 1328218230:
                if (str.equals("pref.download_from")) {
                    this.f8689z = String.valueOf(obj);
                    return;
                }
                break;
            case 1470635323:
                if (str.equals("pref.last_cota_ver")) {
                    this.f8682s = String.valueOf(obj);
                    return;
                }
                break;
            case 1482006469:
                if (str.equals("has_pending_pac")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.M = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1513773616:
                if (str.equals("has_pending_company")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    this.L = ((Boolean) obj).booleanValue();
                    return;
                }
                break;
            case 1758088718:
                if (str.equals("pref.cota_download_status")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                    this.R = ((Integer) obj).intValue();
                    return;
                }
                break;
            case 1767800910:
                if (str.equals("pref.downloaded_size")) {
                    ka.i.c(obj, "null cannot be cast to non-null type kotlin.Long");
                    this.B = ((Long) obj).longValue();
                    return;
                }
                break;
            case 2077353340:
                if (str.equals("pref.company_orderId")) {
                    this.O = String.valueOf(obj);
                    return;
                }
                break;
        }
        if (sa.m.J(str, "item_", false)) {
            this.f8666a.put(Integer.valueOf(Integer.parseInt((String) sa.e.Y(str, new String[]{"_"}).get(1))), String.valueOf(obj));
        } else {
            if (sa.m.J(str, "load_", false)) {
                String str2 = (String) sa.e.Y(str, new String[]{"_"}).get(1);
                ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                this.f8667b.put(str2, (Boolean) obj);
                return;
            }
            if (sa.m.J(str, "pref.appointment_install_", false)) {
                String str3 = (String) sa.e.Y(str, new String[]{"_"}).get(2);
                ka.i.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                this.F.put(str3, (Boolean) obj);
            }
        }
    }

    public final void e(Object obj, String str) {
        ka.i.e(str, "key");
        ka.i.e(obj, "value");
        SharedPreferences.Editor editorEdit = this.S.edit();
        if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Number) obj).intValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Number) obj).longValue());
        } else if (obj instanceof String) {
            editorEdit.putString(str, (String) obj);
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        }
        editorEdit.apply();
        d(obj, str);
    }
}
