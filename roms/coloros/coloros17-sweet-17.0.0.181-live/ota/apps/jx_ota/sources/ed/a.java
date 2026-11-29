package ed;

import android.content.Context;
import android.provider.Settings;
import android.util.ArrayMap;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.backup.sdk.host.listener.ProgressHelper;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.OTAApplication;
import com.oplus.otaui.activity.AppointmentActivity;
import ec.g;
import hd.e;
import hd.w;
import ic.f;
import ic.i;
import java.util.ArrayList;
import n8.h;
import n8.k;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static void A(OTAApplication oTAApplication, long j2, float f3) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("total_time", String.valueOf(j2));
        arrayMap.put("upgrade_type", String.valueOf(0));
        arrayMap.put("update_success_temperature", String.valueOf(f3));
        h(arrayMap, "report update success: ");
        c(oTAApplication, arrayMap);
        OplusTrack.getInstance("2002").onCommon(oTAApplication, "ota_report", "update_success", arrayMap);
    }

    public static void B(int i9, Context context) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("result", String.valueOf(i9));
        if (g.r()) {
            arrayMap.put("vab_type", "vab_streaming");
        } else {
            arrayMap.put("vab_type", "vab");
        }
        arrayMap.put("error_code", String.valueOf(f.f9938f.e(-1, "ab_update_error_code")));
        arrayMap.put("new_version_name", n8.g.v0(f.f9938f.i("new_otaVersion")));
        if (f.f9938f.c("is_local_update", false)) {
            arrayMap.put("update_type", "local");
        } else {
            arrayMap.put("update_type", "ota");
        }
        arrayMap.put("package_type", String.valueOf(ic.b.f9933g.g()));
        arrayMap.put("base_component_info", n8.g.T());
        arrayMap.put("target_component_info", f.f9938f.i("key_target_component_info"));
        arrayMap.put("log_file_name", f.f9938f.i("key_log_file_name"));
        arrayMap.put("zip_file_size", String.valueOf(f.f9938f.g("key_zip_file_size", -1L)));
        a(arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report vab payload copy failed log: "), "DcsUtil", "2002").onCommon(context, "ota_report", "vab_payload_failed_copy_log", arrayMap);
    }

    public static void C(int i9, Context context) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("failed_reason", String.valueOf(i9));
        i(arrayMap, "report verify cert failed: ");
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "verify_cert_failed", arrayMap);
    }

    public static void D(Context context, int i9, int i10) {
        E(context, i9, i10, 0);
    }

    public static void E(Context context, int i9, int i10, int i11) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("failed_reason", String.valueOf(i9));
        arrayMap.put("verify_trigger", String.valueOf(i10));
        arrayMap.put("payload_premise_failed_reason", String.valueOf(i11));
        i(arrayMap, "report verify metadata failed: ");
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "verify_metadata_failed", arrayMap);
    }

    public static void F(Context context, long j2) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("need_memory", String.valueOf(j2));
        arrayMap.put("remain_memory", String.valueOf(e.f(e.j())));
        arrayMap.put("package_size", String.valueOf(ic.b.f9933g.n()));
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
            e(arrayMap, "report sota vab low memory: ");
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
            d(arrayMap, "report vab low memory: ");
        }
        c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "vab_low_memory", arrayMap);
    }

    public static void G() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        l.c("DcsUtil", "setRecruitApplySuccess: currentTime is: " + jCurrentTimeMillis);
        i.f9941f.s("last_recruit_apply_success_time", jCurrentTimeMillis);
    }

    public static void H(AppointmentActivity appointmentActivity, ArrayMap arrayMap) {
        dc.a.d(arrayMap, new StringBuilder("report global dialog click: "), "DcsUtil", "2002").onCommon(appointmentActivity, "ota_report", "button_clicked_data", arrayMap);
    }

    public static void I(Context context, String str, String str2) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("clicked_button", str);
        arrayMap.put("button_type", str2);
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
        arrayMap.put("new_version_name", n8.g.v0(f.f9938f.i("new_otaVersion")));
        dc.a.d(arrayMap, new StringBuilder("report global dialog click: "), "DcsUtil", "2002").onCommon(context, "ota_report", "button_clicked_data", arrayMap);
    }

    public static void a(ArrayMap arrayMap) {
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
        arrayMap.put("cur_version_name", n8.g.v0(com.oplus.ota.shelf.g.q() ? com.oplus.ota.shelf.g.f() : h.x()));
        if (n8.g.B1()) {
            arrayMap.put("is_sell_mode", String.valueOf(n8.g.B1()));
        }
    }

    public static void b(ArrayMap arrayMap, String str) {
        String str2;
        a(arrayMap);
        arrayMap.put("new_version_name", n8.g.v0(com.oplus.ota.shelf.g.q() ? f.f9938f.i("new_shelf_version") : f.f9938f.i("new_otaVersion")));
        if (f.f9938f.c("auto_download", false)) {
            arrayMap.put("trigger_type", String.valueOf(1));
        } else {
            arrayMap.put("trigger_type", String.valueOf(0));
        }
        arrayMap.put("package_type", String.valueOf(ic.b.f9933g.g()));
        if (g.q()) {
            str2 = "vab";
        } else {
            str2 = g.r() ? "vab_streaming" : "recovery";
        }
        arrayMap.put("update_tech", str2);
        arrayMap.put("download_url_type", (String) f.f9938f.l("cdn", "download_url_type"));
        arrayMap.put("file_piece", String.valueOf(f.f9938f.e(3, "download_threads_number")));
        l.c("DcsUtil", str + arrayMap.toString());
    }

    public static void c(Context context, ArrayMap arrayMap) {
        String strI = f.f9938f.i("realOsVersion");
        String str = (String) f.f9938f.l(n8.g.k0(), "old_colorosVersion");
        String strI2 = f.f9938f.i("new_androidVersion");
        arrayMap.put("base_os_version", str);
        arrayMap.put("target_os_version", strI);
        arrayMap.put("is_android_upgrade_version", String.valueOf(n8.g.Q0(context)));
        arrayMap.put("base_android_version", h.a());
        arrayMap.put("target_android_version", strI2);
        arrayMap.put("os_upgrade_version_type", String.valueOf(n8.g.r1(strI, str)));
        l.c("DcsUtil", "dbNewOS = " + strI + " localOS = " + str);
    }

    public static void d(ArrayMap arrayMap, String str) {
        a(arrayMap);
        arrayMap.put("new_version_name", n8.g.v0(com.oplus.ota.shelf.g.q() ? f.f9938f.i("new_shelf_version") : f.f9938f.i("new_otaVersion")));
        if (f.f9938f.c("is_local_update", false)) {
            arrayMap.put("update_type", "local");
            arrayMap.put("package_type", f.f9938f.i("local_pkg_ota_patch_type"));
        } else {
            arrayMap.put("update_type", "ota");
            arrayMap.put("package_type", String.valueOf(ic.b.f9933g.g()));
        }
        StringBuilder sbS = androidx.view.e.s(str);
        sbS.append(arrayMap.toString());
        l.c("DcsUtil", sbS.toString());
    }

    public static void e(ArrayMap arrayMap, String str) {
        a(arrayMap);
        arrayMap.put("new_version_name", n8.g.v0(f.f9938f.i("new_shelf_version")));
        l.c("DcsUtil", str + arrayMap.toString());
    }

    public static void f(ArrayMap arrayMap, String str) {
        a(arrayMap);
        arrayMap.put("new_version_name", n8.g.v0(com.oplus.ota.shelf.g.q() ? f.f9938f.i("new_shelf_version") : f.f9938f.i("new_otaVersion")));
        arrayMap.put("trigger_type", (String) f.f9938f.l("unKnow", "install_entry"));
        l.c("DcsUtil", str + arrayMap.toString());
    }

    public static void g(ArrayMap arrayMap) {
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
    }

    public static void h(ArrayMap arrayMap, String str) {
        String strI;
        String str2;
        a(arrayMap);
        arrayMap.put("new_version_name", n8.g.v0(f.f9938f.i("new_otaVersion")));
        arrayMap.put("trigger_type", (String) f.f9938f.l("unKnow", "install_entry"));
        arrayMap.put("package_type", String.valueOf(ic.b.f9933g.g()));
        if (f.f9938f.c("is_local_update", false)) {
            arrayMap.put("update_type", "local");
            strI = f.f9938f.i("local_pkg_path");
        } else {
            arrayMap.put("update_type", "ota");
            strI = f.f9938f.i("ab_update_pkg_path");
        }
        if (g.q()) {
            str2 = "vab";
        } else {
            str2 = g.r() ? "vab_streaming" : "recovery";
        }
        arrayMap.put("update_tech", str2);
        arrayMap.put(Constants.MessagerConstants.PATH_KEY, strI);
        arrayMap.put("base_component_info", n8.g.T());
        arrayMap.put("target_component_info", f.f9938f.i("key_target_component_info"));
        arrayMap.put("update_record", f.f9938f.i("update_record_key"));
        l.c("DcsUtil", str + arrayMap.toString());
    }

    public static void i(ArrayMap arrayMap, String str) {
        String strI;
        String str2;
        a(arrayMap);
        arrayMap.put("new_version_name", n8.g.v0(f.f9938f.i("new_otaVersion")));
        arrayMap.put("package_type", String.valueOf(ic.b.f9933g.g()));
        if (f.f9938f.c("is_local_update", false)) {
            arrayMap.put("update_type", "local");
            strI = f.f9938f.i("local_pkg_path");
        } else {
            arrayMap.put("update_type", "ota");
            strI = f.f9938f.i("ab_update_pkg_path");
        }
        if (g.q()) {
            str2 = "vab";
        } else {
            str2 = g.r() ? "vab_streaming" : "recovery";
        }
        arrayMap.put("update_tech", str2);
        arrayMap.put(Constants.MessagerConstants.PATH_KEY, strI);
        l.c("DcsUtil", str + arrayMap.toString());
    }

    public static void j(Context context, int i9, int i10) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("existent", String.valueOf(i9));
        arrayMap.put("new_version_name", n8.g.v0(com.oplus.ota.shelf.g.q() ? f.f9938f.i("new_shelf_version") : f.f9938f.i("new_otaVersion")));
        arrayMap.put("upgrade_type", String.valueOf(i10));
        a(arrayMap);
        c(context, arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report check down result: "), "DcsUtil", "2002").onCommon(context, "ota_report", "check_down_result", arrayMap);
    }

    public static void k(Context context, int i9, int i10) {
        String strI;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("detected", String.valueOf(i9));
        arrayMap.put("upgrade_type", String.valueOf(i10));
        String strI2 = f.f9938f.i("pre_new_version_name");
        int iE = f.f9938f.e(0, "download_reminder_strategy_parse_result");
        int iE2 = f.f9938f.e(0, "install_reminder_strategy_parse_result");
        String str = (String) f.f9938f.l("", "key_download_remind_version");
        arrayMap.put("download_reminder_strategy_parse_result", String.valueOf(iE));
        arrayMap.put("install_reminder_strategy_parse_result", String.valueOf(iE2));
        arrayMap.put("key_download_remind_version", str);
        arrayMap.put("pre_new_version_name", n8.g.v0(strI2));
        arrayMap.put("auto_download_switch_value", String.valueOf(Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1)));
        if (com.oplus.ota.shelf.g.q()) {
            strI = f.f9938f.i("new_shelf_version");
        } else {
            arrayMap.put("package_type", String.valueOf(ic.b.f9933g.g()));
            if (n8.g.y1(context)) {
                arrayMap.put("is_recruit_version", String.valueOf(1));
            } else {
                arrayMap.put("is_recruit_version", String.valueOf(0));
            }
            strI = f.f9938f.i("new_otaVersion");
        }
        arrayMap.put("new_version_name", n8.g.v0(strI));
        a(arrayMap);
        c(context, arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report check result: "), "DcsUtil", "2002").onCommon(context, "ota_report", "check_result", arrayMap);
    }

    public static void l(int i9, Context context) {
        ArrayMap arrayMap = new ArrayMap();
        int i10 = Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1);
        arrayMap.put("old_value", String.valueOf(i9));
        arrayMap.put("new_value", String.valueOf(i10));
        int iE = f.f9938f.e(-1, "update_state");
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
        arrayMap.put("ota_status", String.valueOf(iE));
        dc.a.d(arrayMap, new StringBuilder("report click auto download switch: "), "DcsUtil", "2002").onCommon(context, "ota_report", "click_auto_download_switch", arrayMap);
    }

    public static void m(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("new_value", String.valueOf(Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0)));
        int iE = f.f9938f.e(-1, "update_state");
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
        arrayMap.put("ota_status", String.valueOf(iE));
        dc.a.d(arrayMap, new StringBuilder("report click auto install switch: "), "DcsUtil", "2002").onCommon(context, "ota_report", "click_auto_install_switch", arrayMap);
    }

    public static void n(Context context, ArrayMap arrayMap) {
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
        arrayMap.put("new_version_name", n8.g.v0(f.f9938f.i("new_otaVersion")));
        dc.a.d(arrayMap, new StringBuilder("report download notification answered: "), "DcsUtil", "2002").onCommon(context, "ota_report", "download_notification_answered", arrayMap);
    }

    public static void o(Context context, ArrayMap arrayMap) {
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
        arrayMap.put("new_version_name", n8.g.v0(f.f9938f.i("new_otaVersion")));
        dc.a.d(arrayMap, new StringBuilder("report install notification answered: "), "DcsUtil", "2002").onCommon(context, "ota_report", "install_notification_answered", arrayMap);
    }

    public static void p(int i9, Context context) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("strategy_type", String.valueOf(i9));
        arrayMap.put("free_space", n8.g.G(w.d(context).c()));
        w wVarD = w.d(context);
        l.c("StorageCheckUtil", "getDataLowThreshold: mDataLowThreshold: " + n8.g.G(wVarD.d));
        arrayMap.put("low_threshold", n8.g.G(wVarD.d));
        a(arrayMap);
        dc.a.d(arrayMap, new StringBuilder("sendNearmeLowStorageStrategy: "), "DcsUtil", "2002").onCommon(context, "ota_report", "low_storage_strategy", arrayMap);
    }

    public static void q(Context context, ArrayMap arrayMap) {
        if (arrayMap.size() == 0) {
            return;
        }
        l.c("DcsUtil", "report data manifest component version error: " + arrayMap.toString());
        arrayMap.put("before_version_name", n8.g.v0(h.b()));
        arrayMap.put("cur_version_name", n8.g.v0(h.x()));
        l.c("DcsUtil", "report data manifest component version error: " + arrayMap.toString());
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "manifest_component_version_error", arrayMap);
    }

    public static void r(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        long jM = ic.b.f9933g.m();
        long jN = ic.b.f9933g.n();
        arrayMap.put("download_progress", String.valueOf(0 != jN ? (int) (((jM * 1.0f) / jN) * 100.0f) : 0));
        arrayMap.put("pause_reason", String.valueOf(f.f9938f.e(-1, "reason")));
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
        }
        b(arrayMap, "report ota download pause: ");
        c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "ota_download_pause", arrayMap);
    }

    public static void s(Context context, long j2) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("auto_download_switch_value", String.valueOf(Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1)));
        arrayMap.put("start_position", String.valueOf(j2));
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
        }
        b(arrayMap, "report ota download start: ");
        c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "ota_download_start", arrayMap);
        boolean zC = f.f9938f.c("auto_download", false);
        dc.a.q("sendOtaDownloadStart autoDownload: ", "DcsUtil", zC);
        if (zC) {
            return;
        }
        i.f9941f.r(i.f9941f.e(0, "manual_download_number") + 1, "manual_download_number");
    }

    public static void t(int i9, Context context) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("error_code", String.valueOf(i9));
        ArrayList arrayList = dd.a.f8590a;
        arrayMap.put("payload_retry_times", String.valueOf(f.f9938f.e(0, "ab_update_retry_times")));
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
            e(arrayMap, "report payload failed: ");
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
            d(arrayMap, "report payload failed: ");
        }
        c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "payload_failed", arrayMap);
    }

    public static void u(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("merged_result", String.valueOf(g.n()));
        d(arrayMap, "report payload start: ");
        c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "payload_start", arrayMap);
    }

    public static void v(Context context, int i9, String str, int i10) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("push_action_type", str);
        arrayMap.put("push_register_id", (String) i.f9941f.l("", "ota_register_trigger_id"));
        arrayMap.put("push_match", String.valueOf(i9));
        if (i9 == 0) {
            arrayMap.put("not_match_reason", String.valueOf(i10));
        }
        arrayMap.put("new_version_name", n8.g.v0(com.oplus.ota.shelf.g.q() ? f.f9938f.i("new_shelf_version") : f.f9938f.i("new_otaVersion")));
        arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
        dc.a.d(arrayMap, new StringBuilder("report ota push action trigger: "), "DcsUtil", "2002").onCommon(context, "ota_report", "push_action_trigger", arrayMap);
    }

    public static void w(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        g(arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report show recruit notification: "), "DcsUtil", "2002").onCommon(context, "ota_report", "show_recruit_notification", arrayMap);
    }

    public static void x(Context context, String str, String str2) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("initiate_mode", str);
        arrayMap.put("full_flag", str2);
        arrayMap.put("update_via_reboot", String.valueOf(2));
        a(arrayMap);
        c(context, arrayMap);
        l.c("DcsUtil", "report start check: " + arrayMap.toString() + "   initiateMode:" + str);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "start_check", arrayMap);
        str.getClass();
        if (str.equals("manual")) {
            i.f9941f.r(i.f9941f.e(0, "manual_check_number") + 1, "manual_check_number");
        } else if (!str.equals("taste")) {
            l.c("DcsUtil", "not manual and not taste,do nothing");
        } else {
            i.f9941f.r(i.f9941f.e(0, "taste_check_number") + 1, "taste_check_number");
        }
    }

    public static void y(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
            f(arrayMap, "report triger update: ");
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
            h(arrayMap, "report triger update: ");
        }
        String str = (String) f.f9938f.l("unKnow", "install_entry");
        dc.a.p("installType: ", str, "DcsUtil");
        if (k.d.contains(str)) {
            i.f9941f.r(i.f9941f.e(0, "manual_install_number") + 1, "manual_install_number");
        }
        c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "triger_update", arrayMap);
    }

    public static void z(OTAApplication oTAApplication, int i9, String str) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("error_code", String.valueOf(i9));
        arrayMap.put(ProgressHelper.ERROR_TYPE, str);
        arrayMap.put("upgrade_type", String.valueOf(0));
        h(arrayMap, "report update failed: ");
        c(oTAApplication, arrayMap);
        OplusTrack.getInstance("2002").onCommon(oTAApplication, "ota_report", "update_failed", arrayMap);
    }
}
