package dd;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.admin.DevicePolicyManager;
import android.app.admin.FreezePeriod;
import android.app.admin.SystemUpdatePolicy;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.OplusOSTelephonyManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.allawn.cryptography.Session;
import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.strategy.ConnectivityJobService;
import com.oplus.otaui.activity.OtaInstallCheckActivity;
import hd.e;
import hd.u;
import hd.v;
import hd.w;
import ic.f;
import ic.h;
import ic.i;
import java.math.BigDecimal;
import java.time.MonthDay;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n8.g;
import n8.k;
import n8.l;
import okhttp3.f0;
import okhttp3.k0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f8590a = new ArrayList(Arrays.asList("24001", "24002", "24201", "25001", "25002", "25201"));

    public static int A(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "settings_need_start_ota_questionnaire", -1);
        } catch (Exception e3) {
            l.c("OTAStrategy", "getNeedStartQuestionnaireSettingsValue e =" + e3.getMessage());
            return -1;
        }
    }

    public static int B(String str) {
        String[] strArrSplit;
        int length;
        int i9;
        String str2;
        if (str == null || (length = (strArrSplit = str.split("_")).length) <= 2 || (str2 = strArrSplit[(i9 = length - 2)]) == null || "".equals(str2)) {
            return -1;
        }
        return Integer.parseInt(strArrSplit[i9]);
    }

    public static int C() {
        float fB = v.c().b();
        String[] strArrSplit = f8590a.contains(SystemProperties.get("ro.separate.soft", "")) ? i.v().j("key_ota_thermal_delay_range", "35,40").split(",") : i.v().j("key_ota_thermal_delay_range", "38,40").split(",");
        String[] strArrSplit2 = i.v().j("key_ota_thermal_delay_interval", "1,30,60").split(",");
        l.c("OTAStrategy", "get current thermal:" + fB + ", ranges:" + Arrays.toString(strArrSplit) + ", intervals:" + Arrays.toString(strArrSplit2));
        if (strArrSplit.length != 2 || strArrSplit2.length != 3) {
            l.d("OTAStrategy", "ranges or intervals format error, return default value");
            return 1;
        }
        try {
            if (fB < Integer.parseInt(strArrSplit[0])) {
                return Integer.parseInt(strArrSplit2[0]);
            }
            return fB >= ((float) Integer.parseInt(strArrSplit[1])) ? Integer.parseInt(strArrSplit2[2]) : Integer.parseInt(strArrSplit2[1]);
        } catch (NumberFormatException unused) {
            l.d("OTAStrategy", "ranges or intervals parse error, return default value");
            return 1;
        }
    }

    public static void D(OTAApplication oTAApplication) {
        if (oTAApplication == null) {
            l.i("OTAStrategy", "getTimePowerConfig context is null");
            return;
        }
        Context applicationContext = oTAApplication.getApplicationContext();
        try {
            i iVarV = i.v();
            if (iVarV == null) {
                l.i("OTAStrategy", "getTimePowerConfig SharedPrefPersistentHelper is null");
                return;
            }
            String stringForUser = Settings.Secure.getStringForUser(applicationContext.getContentResolver(), "timepower_config", UserHandle.myUserId());
            if (stringForUser == null) {
                stringForUser = "090011127220001127";
            }
            String strJ = iVarV.j("ota.last_timepower_config.value", null);
            if (TextUtils.equals(stringForUser, strJ)) {
                l.c("OTAStrategy", "timepower_config unchanged: value=".concat(stringForUser));
                return;
            }
            iVarV.o("ota.last_timepower_config.value", stringForUser);
            l(applicationContext);
            l.g("OTAStrategy", "timepower_config changed: userId=, new=" + stringForUser + ", last=" + strJ);
        } catch (Exception e3) {
            l.e("OTAStrategy", "getTimePowerConfig error, reason=", e3);
        }
    }

    public static void E(Context context, String str) {
        f.f9938f.u(str, "install_entry");
        Intent intentK = g.K(context, new Intent("com.oplus.ota.MAIN"));
        if (intentK == null) {
            l.c("OTAStrategy", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setPackage("com.oplus.ota");
        intent.setFlags(268435456);
        intent.putExtra("button_click", "install_from_dialog");
        context.startActivity(intent);
    }

    public static boolean F(Context context) {
        int iB;
        int iB2;
        if (!com.oplus.ota.shelf.g.q()) {
            String strI = f.f9938f.i("new_otaVersion");
            if (!TextUtils.isEmpty(strI) && (iB = B(g.p0(context))) > (iB2 = B(strI))) {
                l.g("OTAStrategy", "curVer = " + iB + " updateVer= " + iB2);
                g.j(context);
                g.z(context, true);
                g.C(context);
                return false;
            }
        }
        if (!V(context)) {
            return true;
        }
        l.g("OTAStrategy", "ota low power, skip download");
        return false;
    }

    public static boolean G(Context context) {
        if (V(context)) {
            l.g("OTAStrategy", "ota low power, skip setup");
            return false;
        }
        if (!g.B1() && X(context)) {
            l.g("OTAStrategy", "ota screen on, skip setup");
            return false;
        }
        if (S(context)) {
            l.g("OTAStrategy", "ota phone in call, skip setup");
            return false;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "ota:ota_audio_active_judge");
        wakeLockNewWakeLock.acquire(20000L);
        int i9 = 0;
        boolean zEquals = false;
        while (i9 < 3) {
            String str = g.f11863a;
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                zEquals = true;
            } else if (audioManager.getMode() == 3) {
                l.c("CommonUtil", "phone in wechat call， Mode: " + audioManager.getMode());
                zEquals = true;
            } else {
                zEquals = "0".equals(audioManager.getParameters("get_silence"));
            }
            if (zEquals) {
                break;
            }
            i9++;
            try {
                Thread.sleep(5000L);
            } catch (InterruptedException e3) {
                e3.printStackTrace();
                zEquals = true;
            }
        }
        if (wakeLockNewWakeLock.isHeld()) {
            wakeLockNewWakeLock.release();
        }
        if (zEquals) {
            l.g("OTAStrategy", "audio active, skip setup");
            return false;
        }
        if (!g.B1() && X(context)) {
            l.g("OTAStrategy", "ota screen on again, skip setup");
            return false;
        }
        if (S(context)) {
            l.g("OTAStrategy", "ota phone in call again, skip setup");
            return false;
        }
        if (!K(context)) {
            return true;
        }
        l.c("OTAStrategy", "isAllowAutoInstall false, big version upgrade and not has enough space");
        ed.a.p(5, context);
        return false;
    }

    public static int H(Context context) {
        long jL = (com.oplus.ota.shelf.g.q() ? ic.b.f9933g.l() : ic.b.f9933g.n()) - ic.b.f9933g.m();
        if (L(context, jL)) {
            return 1;
        }
        double d = jL * 1.2d;
        if (d < 5.24288E8d) {
            d = 5.24288E8d;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("need_memory", String.valueOf(d));
        arrayMap.put("remain_memory", String.valueOf(e.f(e.j())));
        arrayMap.put("package_size", String.valueOf(ic.b.f9933g.n()));
        if (com.oplus.ota.shelf.g.q()) {
            arrayMap.put("upgrade_type", String.valueOf(1));
        } else {
            arrayMap.put("upgrade_type", String.valueOf(0));
        }
        ed.a.b(arrayMap, "report ota download low memory: ");
        ed.a.c(context, arrayMap);
        OplusTrack.getInstance("2002").onCommon(context, "ota_report", "ota_download_low_memory", arrayMap);
        return 0;
    }

    public static boolean I(Context context) {
        try {
            if (Settings.System.getInt(context.getContentResolver(), "oplus_customize_cta_update_service") != -1) {
                return true;
            }
            l.c("OTAStrategy", "CTA switch is off");
            return false;
        } catch (Settings.SettingNotFoundException e3) {
            e3.printStackTrace();
            return true;
        }
    }

    public static boolean J(Context context) {
        List<JobInfo> allPendingJobs = ((JobScheduler) context.getSystemService("jobscheduler")).getAllPendingJobs();
        if (allPendingJobs.isEmpty()) {
            return false;
        }
        Iterator<JobInfo> it = allPendingJobs.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == 2002101) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(Context context) {
        String str = g.f11863a;
        if (context == null) {
            return false;
        }
        int iE = new h(context, 0).e(0, "key_disable_low_storage_strategy");
        dc.a.m(iE, "isLowStorageStrategyAllowed =", "CommonUtil");
        if (iE != 0 || !g.Q0(context)) {
            return false;
        }
        long jC = w.d(context).c();
        long jN = ic.b.f9933g.n();
        long j2 = 0 != jN ? (long) (jN * 1.5f) : 6291456000L;
        w wVarD = w.d(context);
        l.c("StorageCheckUtil", "getDataLowThreshold: mDataLowThreshold: " + g.G(wVarD.d));
        long j3 = wVarD.d;
        l.c("OTAStrategy", "isVersionEnoughSpace: extraSpace:" + g.G(jC) + "  updateImgsize:" + g.G(j2) + "  dataThreshold:" + g.G(j3));
        return jC <= j2 + j3;
    }

    public static boolean L(Context context, long j2) {
        double d = j2 * 1.2d;
        if (d < 5.24288E8d) {
            d = 5.24288E8d;
        }
        String str = g.f11863a;
        long jG = new h(context, 1).g("ota_all_download_space_tag", -1L);
        l.c("CommonUtil", "get ota all download space: " + jG);
        if (jG != -1) {
            d = jG;
        }
        if (ec.g.r() && !com.oplus.ota.shelf.g.q()) {
            d = -1.0d;
        }
        String strM = e.m();
        return ((double) ((strM == null || strM.equals("")) ? e.f(e.m()) : e.f(strM))) > d;
    }

    public static boolean M(Context context) {
        List<FreezePeriod> freezePeriods;
        SystemUpdatePolicy systemUpdatePolicy = ((DevicePolicyManager) context.getSystemService("device_policy")).getSystemUpdatePolicy();
        if (systemUpdatePolicy == null || (freezePeriods = systemUpdatePolicy.getFreezePeriods()) == null || freezePeriods.size() <= 0) {
            return false;
        }
        for (FreezePeriod freezePeriod : freezePeriods) {
            MonthDay start = freezePeriod.getStart();
            MonthDay end = freezePeriod.getEnd();
            MonthDay monthDayNow = MonthDay.now();
            l.c("OTAStrategy", "startDay: " + start + ", endDay: " + end + " and today: " + monthDayNow);
            if (monthDayNow.isAfter(start) && monthDayNow.isBefore(end)) {
                l.c("OTAStrategy", "within freeze periods, update is blocked");
                return true;
            }
        }
        return false;
    }

    public static boolean N() {
        String str = (String) f.f9938f.l("", "download_cycle_reminder_type");
        int iE = f.f9938f.e(0, "download_cycle_reminder_interval");
        if ((str.equals("notice") || str.equals("pop")) && iE > 0) {
            return true;
        }
        l.b("illegal download cycle reminder!");
        return false;
    }

    public static boolean O() {
        String str = (String) f.f9938f.l("", "install_cycle_reminder_type");
        int iE = f.f9938f.e(0, "install_cycle_reminder_interval");
        if ((str.equals("notice") || str.equals("pop")) && iE > 0) {
            return true;
        }
        l.b("illegal install cycle reminder!");
        return false;
    }

    public static boolean P(Context context) {
        if (g.h1()) {
            l.c("OTAStrategy", "silence update, don't remind user to download");
            return false;
        }
        int iE = f.f9938f.e(-1, "update_state");
        if (!k.f11874j.contains(Integer.valueOf(iE))) {
            if (iE != -1 && iE != 0) {
                return false;
            }
            g.p2(context, false);
            return false;
        }
        if (K(context)) {
            l.c("OTAStrategy", "show download remind false, big version upgrade and not has enough space");
            ed.a.p(2, context);
            return false;
        }
        if (f.f9938f.e(0, "key_disable_download_install_remind") == 1) {
            l.c("OTAStrategy", "show download remind false,  has disable download and install remind");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iG = (int) ((jCurrentTimeMillis - f.f9938f.g("key_last_show_download_notify_time", jCurrentTimeMillis)) / 86400000);
        int iE2 = f.f9938f.e(0, "key_download_remind_count");
        String str = (String) f.f9938f.l("1,1,1,1,3,5,7,7,7", "upgrade_show_download_remind_time_interval");
        int iZ = z(iE2, str);
        if (iZ > 0) {
            dc.a.p("The download interval string is: ", str, "OTAStrategy");
        } else if (N()) {
            int iE3 = f.f9938f.e(3, "upgrade_show_download_dialog_max_count");
            int iE4 = f.f9938f.e(9, "upgrade_download_remind_max_count");
            if (iE2 < iE3) {
                f.f9938f.r(iE2, "upgrade_show_download_dialog_max_count");
            }
            if (iE2 < iE4) {
                f.f9938f.r(iE2, "upgrade_download_remind_max_count");
            }
            iZ = f.f9938f.e(0, "download_cycle_reminder_interval");
            dc.a.m(iZ, "Using cycle reminder strategy, the reminder interval is ", "OTAStrategy");
        }
        StringBuilder sb2 = new StringBuilder("This is the ");
        int i9 = iE2 + 1;
        sb2.append(i9);
        sb2.append("th times to remind download, passed(day) = ");
        sb2.append(iG);
        sb2.append(", nextTimeInterval(day) = ");
        sb2.append(iZ);
        sb2.append(", gap(day) = ");
        sb2.append(iZ - iG);
        l.c("OTAStrategy", sb2.toString());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (iZ <= 0) {
            l.c("OTAStrategy", "The number of reminders has been exhausted, don't remind user to download");
            return false;
        }
        if (iG < iZ) {
            l.c("OTAStrategy", "The reminder interval has not been reached, don't remind user to download");
            return false;
        }
        f.f9938f.s("key_last_show_download_notify_time", jCurrentTimeMillis2);
        f.f9938f.r(i9, "key_download_remind_count");
        g.Z1(context, jCurrentTimeMillis2);
        return true;
    }

    public static boolean Q(Context context) {
        String[] strArrSplit;
        int iE = f.f9938f.e(-1, "update_state");
        if (iE != 6 && iE != 12) {
            dc.a.m(iE, "do not allow to popup dialog ,state = ", "OTAStrategy");
            g.g2(Boolean.FALSE, context);
            return false;
        }
        String strP0 = g.p0(context);
        if (((strP0 == null || (strArrSplit = strP0.split("_")) == null || strArrSplit.length < 1) ? "" : strArrSplit[0]).endsWith("PRE")) {
            l.c("OTAStrategy", "PRE version do not popup dialog");
            l0(context, "global_dialog_install_delay");
            return false;
        }
        if (S(context)) {
            l.c("OTAStrategy", "in call do not popup dialog");
            return false;
        }
        if (V(context)) {
            l.c("OTAStrategy", "low battery do not popup dialog");
            return false;
        }
        if (ec.g.m() && ec.g.p()) {
            l.c("OTAStrategy", "sau popup ,ota do not popup dialog");
            return false;
        }
        if (K(context)) {
            l.c("OTAStrategy", "showGlobalInstallOrRootDialog false, big version upgrade and not has enough space");
            ed.a.p(3, context);
            return false;
        }
        if (f.f9938f.e(0, "key_disable_download_install_remind") == 1) {
            l.c("OTAStrategy", "showGlobalInstallOrRootDialog false, has disable download and install remind");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iG = (int) ((jCurrentTimeMillis - f.f9938f.g("key_last_show_install_dialog_time", jCurrentTimeMillis)) / 86400000);
        int iE2 = f.f9938f.e(0, "key_install_remind_count");
        String str = (String) f.f9938f.l("3,3,3,3,3,3,5,7,7,7", "upgrade_show_install_remind_time_interval");
        int iZ = z(iE2, str);
        if (iZ > 0) {
            dc.a.p("The install interval string is: ", str, "OTAStrategy");
        } else if (O()) {
            int iE3 = f.f9938f.e(5, "upgrade_show_install_dialog_max_count");
            int iE4 = f.f9938f.e(10, "upgrade_install_remind_max_count");
            if (iE2 < iE3) {
                f.f9938f.r(iE2, "upgrade_show_install_dialog_max_count");
            }
            if (iE2 < iE4) {
                f.f9938f.r(iE2, "upgrade_install_remind_max_count");
            }
            iZ = f.f9938f.e(0, "install_cycle_reminder_interval");
            dc.a.m(iZ, "Using cycle reminder strategy, the reminder interval is ", "OTAStrategy");
        }
        StringBuilder sb2 = new StringBuilder("This is the ");
        int i9 = iE2 + 1;
        sb2.append(i9);
        sb2.append("th times to remind install, passed(day) = ");
        sb2.append(iG);
        sb2.append(", nextTimeInterval(day) = ");
        sb2.append(iZ);
        sb2.append(", gap(day) = ");
        sb2.append(iZ - iG);
        l.c("OTAStrategy", sb2.toString());
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (iZ <= 0) {
            l.c("OTAStrategy", "The number of reminders has been exhausted, don't remind user to install");
            return false;
        }
        if (iG < iZ) {
            l.c("OTAStrategy", "The reminder interval has not been reached, don't remind user to install");
            return false;
        }
        f.f9938f.s("key_last_show_install_dialog_time", jCurrentTimeMillis2);
        f.f9938f.r(i9, "key_install_remind_count");
        g.Z1(context, jCurrentTimeMillis2);
        return true;
    }

    public static boolean R() {
        long jG = f.f9938f.g("postpone_begin_time", 0L);
        if (jG == 0) {
            f.f9938f.s("postpone_begin_time", System.currentTimeMillis());
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbK = dc.a.k("postponeBeginTime: ", jG, " and now: ");
        sbK.append(jCurrentTimeMillis);
        l.c("OTAStrategy", sbK.toString());
        return jCurrentTimeMillis - jG < 2592000000L;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:13:0x003d->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d A[LOOP:1: B:19:0x005b->B:23:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[SYNTHETIC] */
    public static boolean S(Context context) {
        boolean z10;
        boolean zHasSystemFeature;
        int phoneCount;
        int i9;
        int simCount;
        int i10;
        if (!context.getPackageManager().hasSystemFeature("oplus.hw.manufacturer.qualcomm")) {
            if (context.getPackageManager().hasSystemFeature("oplus.hw.manufacturer.mtk")) {
                zHasSystemFeature = context.getPackageManager().hasSystemFeature("mtk.gemini.support");
            } else {
                z10 = true;
            }
            if (z10) {
                simCount = TelephonyManager.getDefault().getSimCount();
                for (i10 = 0; i10 < simCount; i10++) {
                    if (OplusOSTelephonyManager.getDefault(context).getCallStateGemini(i10) != 0) {
                        l.g("OTAStrategy", "Single card phone in call!!");
                        return true;
                    }
                }
            } else {
                phoneCount = TelephonyManager.getDefault().getPhoneCount();
                for (i9 = 0; i9 < phoneCount; i9++) {
                    if (OplusOSTelephonyManager.getDefault(context).getCallStateGemini(i9) != 0) {
                        l.g("OTAStrategy", "Phone in call!!");
                        return true;
                    }
                }
            }
            return false;
        }
        zHasSystemFeature = TelephonyManager.getDefault().isMultiSimEnabled();
        z10 = !zHasSystemFeature;
        if (z10) {
            simCount = TelephonyManager.getDefault().getSimCount();
            while (i10 < simCount) {
                if (OplusOSTelephonyManager.getDefault(context).getCallStateGemini(i10) != 0) {
                    l.g("OTAStrategy", "Single card phone in call!!");
                    return true;
                }
            }
        } else {
            phoneCount = TelephonyManager.getDefault().getPhoneCount();
            while (i9 < phoneCount) {
                if (OplusOSTelephonyManager.getDefault(context).getCallStateGemini(i9) != 0) {
                    l.g("OTAStrategy", "Phone in call!!");
                    return true;
                }
            }
        }
        return false;
    }

    public static Boolean T(Context context) {
        OplusOSTelephonyManager oplusOSTelephonyManager = OplusOSTelephonyManager.getDefault(context);
        try {
            boolean zOplusGetIccLockEnabled = oplusOSTelephonyManager.oplusGetIccLockEnabled(0);
            boolean zOplusGetIccLockEnabled2 = oplusOSTelephonyManager.oplusGetIccLockEnabled(1);
            if (zOplusGetIccLockEnabled || zOplusGetIccLockEnabled2) {
                l.g("OTAStrategy", "zip phone set pin");
                return Boolean.TRUE;
            }
        } catch (Exception unused) {
            l.c("OTAStrategy", "get pin RemoteException!!");
        }
        l.c("OTAStrategy", "no pin !!");
        return Boolean.FALSE;
    }

    public static boolean U(Context context) {
        SystemUpdatePolicy systemUpdatePolicy = ((DevicePolicyManager) context.getSystemService("device_policy")).getSystemUpdatePolicy();
        return systemUpdatePolicy != null && systemUpdatePolicy.getPolicyType() == 3;
    }

    public static boolean V(Context context) {
        return x(context) < 20;
    }

    public static boolean W() {
        return g.h1();
    }

    public static boolean X(Context context) {
        String string;
        long j2;
        if (((PowerManager) context.getSystemService("power")).isScreenOn()) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            string = Settings.System.getString(context.getContentResolver(), "com.oplus.appmanager.last_screenoff");
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("can not get SETTINGS_APP_MANAGER_LAST_SCREEN_OFF_TIME"), "OTAStrategy");
            string = null;
        }
        try {
            j2 = !TextUtils.isEmpty(string) ? Long.parseLong(string) : jCurrentTimeMillis;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (jCurrentTimeMillis - j2 >= 300000) {
            return false;
        }
        l.g("OTAStrategy", "zip screen off time less than 5 minutes!!!");
        return true;
    }

    public static boolean Y(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        int[] iArrM = g.M(context);
        calendar.set(11, 0);
        calendar.set(12, iArrM[0]);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, 0);
        calendar.set(12, iArrM[1]);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        StringBuilder sbK = dc.a.k("windowStart: ", timeInMillis, " and windowEnd: ");
        sbK.append(timeInMillis2);
        sbK.append(" and current time: ");
        sbK.append(jCurrentTimeMillis);
        l.c("OTAStrategy", sbK.toString());
        return timeInMillis <= jCurrentTimeMillis && jCurrentTimeMillis <= timeInMillis2;
    }

    public static void Z(Context context) {
        h hVar = new h(context, 1);
        long jG = hVar.g("time_of_trigger_report_data", System.currentTimeMillis());
        hVar.s("time_of_trigger_report_data", jG);
        long jCurrentTimeMillis = System.currentTimeMillis();
        l.c("OTAStrategy", "System current time: " + g.E2(jCurrentTimeMillis) + " report time: " + g.E2(jG));
        if (jCurrentTimeMillis >= jG) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("auto_download_switch_value", String.valueOf(Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1)));
            arrayMap.put("auto_install_switch_value", String.valueOf(Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0)));
            arrayMap.put("auto_install_time_range", y(context));
            arrayMap.put("ota_status", String.valueOf(f.f9938f.e(-1, "update_state")));
            arrayMap.put("test_mode", String.valueOf(g.D0()));
            dc.a.d(arrayMap, new StringBuilder("report report switch state: "), "DcsUtil", "2002").onCommon(context, "ota_report", "report_switch_state", arrayMap);
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
            a5.e eVar = new a5.e();
            eVar.f145b = null;
            eVar.c = context;
            executorServiceNewCachedThreadPool.execute(eVar);
            long jG2 = new h(context, 1).g("ota_trigger_report_data_tag", 604800000L);
            l.c("CommonUtil", "get ota trigger report time: " + jG2);
            hVar.s("time_of_trigger_report_data", jG + jG2);
        }
    }

    public static void a() {
        f.f9938f.r(f.f9938f.e(0, "ab_update_retry_times") + 1, "ab_update_retry_times");
    }

    public static void a0(Context context, String str) {
        Intent intentK = g.K(context, new Intent(context, (Class<?>) OtaInstallCheckActivity.class));
        if (intentK == null) {
            l.c("OTAStrategy", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setFlags(268468224);
        intent.putExtra("install_from_type", str);
        context.startActivity(intent);
    }

    public static long b(Context context) {
        int[] iArrM = g.M(context);
        int iNextInt = new Random().nextInt(iArrM[1] - iArrM[0]) + iArrM[0];
        int i9 = iNextInt / 60;
        int i10 = iNextInt % 60;
        l.g("OTAStrategy", "ramdomHour = " + i9 + " ramdomMinute = " + i10);
        String str = Integer.valueOf(i9).toString() + " : " + Integer.valueOf(i10).toString();
        if (str != null) {
            SystemProperties.set("oplus.ota.autoinstall.time", str);
        }
        long jF0 = g.F0(iNextInt * 60, System.currentTimeMillis());
        l.g("OTAStrategy", "the triggerTime is : " + jF0);
        return jF0;
    }

    public static boolean b0() {
        int i9 = v.c;
        float fB = u.f9696a.b();
        float f3 = hd.b.f9645w;
        l.c("OTAStrategy", "currentSkinThermal = " + fB + " ,skinThermalThreshold = " + f3);
        return (new BigDecimal((double) fB).compareTo(new BigDecimal(-1)) == 0 || new BigDecimal((double) f3).compareTo(new BigDecimal(0)) == 0 || fB <= f3) ? false : true;
    }

    public static boolean c() {
        int iE = f.f9938f.e(0, "ab_update_retry_times");
        l.c("OTAStrategy", "canRetry :" + iE + "/3");
        return iE < 3;
    }

    public static boolean c0() {
        return (f.f9938f.e(-1, "noticeType") & 64) == 64;
    }

    public static boolean d(Context context) {
        if (context == null || g.h1() || !hd.b.f9640r) {
            return false;
        }
        if (i.f9941f.c("questionnaire_has_showed_" + n8.h.x(), false)) {
            return false;
        }
        if (i.f9941f.g("expect_show_questionnaire_time", 0L) > 0) {
            l.c("OTAStrategy", "canStartCheckOtaQuestionnaire expect_show_questionnaire_time > 0, has local task!");
            return false;
        }
        if (A(context) <= 0) {
            return true;
        }
        l.c("OTAStrategy", "canStartCheckOtaQuestionnaire settings_need_start_ota_questionnaire > 0, task pending show!");
        return false;
    }

    public static void d0(Context context, boolean z10) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (g.h1()) {
            l.c("OTAStrategy", "rebootToUpdate silence");
            Settings.Global.putLong(context.getContentResolver(), "silent_reboot", SystemClock.elapsedRealtime());
            powerManager.reboot("silence");
        } else if (z10) {
            l.c("OTAStrategy", "rebootToUpdate novib");
            powerManager.reboot("novib");
        } else {
            l.c("OTAStrategy", "rebootToUpdate normal");
            powerManager.reboot("System update success");
        }
    }

    public static boolean e(Context context) {
        if (context == null) {
            return false;
        }
        SystemUpdatePolicy systemUpdatePolicy = ((DevicePolicyManager) context.getSystemService("device_policy")).getSystemUpdatePolicy();
        if (systemUpdatePolicy != null && systemUpdatePolicy.getPolicyType() == 1) {
            return true;
        }
        if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(context)) {
            Instruction.InstructionType instructionTypeD = fc.e.d("amapi_uuc_apply_instruction");
            if (instructionTypeD == Instruction.InstructionType.USER_PROMPT || instructionTypeD == Instruction.InstructionType.BLOCK) {
                l.c("OTAStrategy", "UUC APPLY is USER_PROMPT OR BLOCK, can't UpdateAtNight");
                return false;
            }
            if (instructionTypeD == Instruction.InstructionType.FORCE) {
                l.c("OTAStrategy", "UUC APPLY is FORCE, canUpdateAtNight");
                return true;
            }
        }
        int i9 = Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0) & g.L();
        dc.a.m(i9, "show at night update flags: ", "OTAStrategy");
        return i9 == 1 || g.c0();
    }

    public static void e0() {
        long jG = f.f9938f.g("receiver_new_version_time", 0L);
        if (jG == 0) {
            l.c("OTAStrategy", "recordCheckToUpgradeInterval and receiverNewVersionTime is 0, so do not update the upgrade interval and update success time");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iCeil = (int) Math.ceil((jCurrentTimeMillis - jG) / 8.64E7d);
        StringBuilder sbK = dc.a.k("feedbackInstallResultToDCS: the currentTime is: ", jCurrentTimeMillis, " and the receiverNewVersionTime is: ");
        sbK.append(jG);
        sbK.append(" and the checkToUpgradeInterval is: ");
        sbK.append(iCeil);
        l.c("OTAStrategy", sbK.toString());
        i.f9941f.s("last_update_success_time", jCurrentTimeMillis);
        i.f9941f.r(iCeil, "last_check_to_upgrade_interval");
    }

    public static void f(Context context) {
        Intent intent = new Intent("oplus.intent.action.OTA_AUTO_DOWNLOAD");
        intent.setPackage(context.getPackageName());
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        l.c("OTAStrategy", "cancelAutoDownload alarm!");
        alarmManager.cancel(service);
    }

    public static void f0(Context context) {
        k0 k0VarF = null;
        try {
            f0 f0VarK = com.oplus.ota.query.i.k(context);
            if (f0VarK == null) {
                l.g("OTAStrategy", "OTAStrategyreportInstallReadyToService request is null");
                return;
            }
            if (Settings.Secure.getInt(context.getContentResolver(), "user_setup_complete", 0) == 1) {
                k0VarF = ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarK)).f();
            }
            if (k0VarF == null) {
                l.g("OTAStrategy", "reportInstallReadyToService HttpResponse responseBody is null");
            } else {
                int iB = k0VarF.b();
                dc.a.v(iB, "reportInstallReadyToService response state is ", "OTAStrategy");
                if (iB == 200) {
                    l.g("OTAStrategy", "reportInstallReadyToService feedback success!");
                } else {
                    l.d("OTAStrategy", "reportInstallReadyToService response return error.");
                }
            }
            if (k0VarF != null) {
                k0VarF.close();
            }
        } catch (Exception e3) {
            l.d("OTAStrategy", "" + e3);
        }
    }

    public static void g(Context context) {
        ((JobScheduler) context.getSystemService("jobscheduler")).cancel(2002101);
    }

    public static void g0(Context context) {
        long j2;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.cancel(20190905);
        Calendar calendar = Calendar.getInstance();
        int i9 = calendar.get(11);
        int i10 = calendar.get(12);
        int i11 = calendar.get(13);
        int i12 = (i10 * 60) + (i9 * 3600) + i11;
        StringBuilder sbT = androidx.view.e.t("hour: ", i9, ", minute: ", i10, ", second: ");
        sbT.append(i11);
        sbT.append(", currentTime: ");
        sbT.append(i12);
        l.c("OTAStrategy", sbT.toString());
        int iE = i.f9941f.e(28800, "check_cycle_round");
        if (g.e1()) {
            iE = 7200;
        }
        int iE2 = i.f9941f.e(-1, "check_cycle_offset");
        if (iE2 >= 86400 || iE2 < 0) {
            iE2 = new Random().nextInt(28800);
            if (g.e1()) {
                iE2 = new Random().nextInt(7200);
            }
            i.f9941f.r(iE2, "check_cycle_offset");
            i.f9941f.m("check_cycle_stregy_version");
        }
        if (iE <= 0) {
            int i13 = g.e1() ? 7200 : 28800;
            i.f9941f.m("check_cycle_stregy_version");
            iE = i13;
        }
        l.c("OTAStrategy", "checkCycleRound: " + iE + ", checkCycleOffset: " + iE2);
        ArrayList arrayList = new ArrayList();
        for (int i14 = iE2; i14 < 86400 && i14 >= 0; i14 += iE) {
            arrayList.add(Integer.valueOf(i14));
        }
        arrayList.add(Integer.valueOf(iE2 + 86400));
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                j2 = -1;
                break;
            }
            int iIntValue = ((Integer) it.next()).intValue();
            if (i12 <= iIntValue) {
                j2 = ((long) (iIntValue - i12)) * 1000;
                break;
            }
        }
        l.c("OTAStrategy", "diTriggerTime: " + j2);
        if (j2 >= 0) {
            JobInfo.Builder builder = new JobInfo.Builder(20190905, new ComponentName(context.getPackageName(), ConnectivityJobService.class.getName()));
            builder.setMinimumLatency(j2);
            builder.setRequiredNetworkType(1);
            JobInfo jobInfoBuild = builder.build();
            jobScheduler.schedule(jobInfoBuild);
            l.c("OTAStrategy", "set job : id is " + jobInfoBuild.getId());
        }
    }

    public static void h(Context context) {
        l.c("OTAStrategy", "cancel the delay auto install alarm!");
        Intent intent = new Intent("oplus.intent.action.OTA_DELAY_AUTO_INSTALL");
        intent.setPackage("com.oplus.ota");
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getService(context, 0, intent, 335544320));
    }

    public static void h0(Context context, long j2) {
        Intent intent = new Intent("oplus.intent.action.OTA_AUTO_DOWNLOAD");
        intent.setPackage(context.getPackageName());
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        l.d("OTAStrategy", "setDelayAutoDownloadAlarm!");
        alarmManager.setExact(1, j2 + ((long) (Math.random() * (g.e1() ? 7200000L : new h(context, 1).g("ota_auto_download_interval_tag", 28800000L)))), service);
    }

    public static void i(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("oplus.intent.action.FLOW_CONTROL_CHECK");
        intent.setPackage(context.getPackageName());
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getService(context, 0, intent, 335544320));
        l.c("OTAStrategy", "flowcontrol cancelDelayFlowControlCheckAlarm");
    }

    public static void i0(Context context, long j2) {
        Intent intent = new Intent("oplus.intent.action.FLOW_CONTROL_CHECK");
        intent.setPackage(context.getPackageName());
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        l.c("OTAStrategy", "flowcontrol setDelayFlowControlCheckAlarm " + j2);
        alarmManager.setExact(1, System.currentTimeMillis() + j2, service);
    }

    public static void j(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("oplus.intent.action.START_OTA_QUESTIONNAIRE");
        intent.setPackage(context.getPackageName());
        intent.putExtra("extra_questionnaire_from_alarm", true);
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, 0, intent, 335544320));
        l.c("OTAStrategy", "cancelOtaQuestionnaireAlarm");
    }

    public static void j0(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("oplus.intent.action.OTA_DELAY_NOTIFY_REBOOT");
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 335544320);
        long jCurrentTimeMillis = System.currentTimeMillis() + 3600000;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(broadcast);
        l.c("OTAStrategy", "setDelayNotifyRebootAlarm triggerTime =" + g.E2(jCurrentTimeMillis));
        alarmManager.setExact(1, jCurrentTimeMillis, broadcast);
    }

    public static void k(Context context) {
        if (context == null) {
            return;
        }
        String str = g.f11863a;
        boolean z10 = i.f9941f.c("is_cross_version_upgrade", false) || i.f9941f.c("is_little_os_version_cross_update", false);
        l.c("OTAStrategy", "checkClearOtaQuestionnaireForCrossOs crossOsUpgrade = " + z10 + ", frameworkFlag = " + i.f9941f.c("is_cross_version_upgrade", false) + ", littleOsCrossFlag = " + i.f9941f.c("is_little_os_version_cross_update", false));
        if (z10) {
            String strX = n8.h.x();
            String str2 = (String) i.f9941f.l("", "questionnaire_cross_os_clear_version");
            if (TextUtils.isEmpty(strX) || !strX.equals(str2)) {
                if (i.f9941f.g("expect_show_questionnaire_time", 0L) > 0) {
                    l.c("OTAStrategy", "checkClearOtaQuestionnaireForCrossOs cross os upgrade, clear old questionnaire task");
                    p(context);
                } else {
                    l.c("OTAStrategy", "checkClearOtaQuestionnaireForCrossOs no unshown questionnaire task, skip clear");
                }
                i.f9941f.u(strX, "questionnaire_cross_os_clear_version");
            } else {
                l.c("OTAStrategy", "checkClearOtaQuestionnaireForCrossOs already handled for ".concat(strX));
            }
        } else {
            l.c("OTAStrategy", "checkClearOtaQuestionnaireForCrossOs not cross os upgrade, return");
        }
        int iA = A(context);
        long jG = i.f9941f.g("expect_show_questionnaire_time", -1L);
        l.c("OTAStrategy", "checkResetOtaQuestionnaireAlarm expectShowTime =" + jG + ", startOtaQuestionnaireValue =" + iA);
        if (iA > 0 || jG <= 0) {
            return;
        }
        if (System.currentTimeMillis() < jG) {
            o0(context, jG);
        } else {
            Settings.Secure.putInt(context.getContentResolver(), "settings_need_start_ota_questionnaire", 1);
            i.f9941f.m("expect_show_questionnaire_time");
        }
    }

    public static void k0(Context context, long j2) {
        l.d("OTAStrategy", "setDelayUpgradeCardDataAlarm!");
        Intent intent = new Intent("oplus.intent.action.OTA_UPGRADE_CARD_DATA");
        intent.setPackage("com.oplus.ota");
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        long j3 = j2 + 86400000;
        l.g("OTAStrategy", "the triggerTime is : " + j3);
        alarmManager.setExact(1, j3, service);
    }

    public static void l(Context context) {
        if (context != null && g.B1()) {
            long jG = f.f9938f.g("key_sell_mode_sota_upgrade_alarm_time", 0L);
            l.g("OTAStrategy", "checkSellModeSotaUpgradeAlarm:" + jG);
            if (jG != 0) {
                f.f9938f.m("key_sell_mode_sota_upgrade_alarm_time");
                l0(context, "at_night_install_entry");
            }
        }
    }

    public static void l0(Context context, String str) {
        long jB;
        if (g.d1()) {
            l.c("OTAStrategy", "device is a game version, never set auto install alarm");
            return;
        }
        l.d("OTAStrategy", "setGlobalAutoInstallPowerOnAlarm");
        f.f9938f.u(str, "install_entry");
        Intent intent = new Intent("oplus.intent.action.OTA_DELAY_AUTO_INSTALL");
        intent.setPackage("com.oplus.ota");
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        if (g.B1() && g.H1(context) && com.oplus.ota.shelf.g.q()) {
            try {
                String stringForUser = Settings.Secure.getStringForUser(context.getContentResolver(), "timepower_config", UserHandle.myUserId());
                if (stringForUser == null) {
                    stringForUser = "090011127220001127";
                }
                if (stringForUser.length() != 18) {
                    l.d("OTAStrategy", "calculateTheSotaSellMode shutdownTime length=" + stringForUser.length());
                    jB = b(context);
                } else {
                    int i9 = Integer.parseInt(stringForUser.substring(9, 11));
                    int i10 = Integer.parseInt(stringForUser.substring(11, 13));
                    if (i9 < 0 || i9 >= 24 || i10 < 0 || i10 >= 60) {
                        l.d("OTAStrategy", "calculateTheSotaSellModeAutoInstallTriggerTime: invalid time range, hour=" + i9 + ", minute=" + i10);
                        jB = b(context);
                    } else {
                        int iE = ((i9 * 60) + i10) - i.v().e(30, "key_sell_mode_sota_reboot_in_advance_time");
                        if (iE < 0) {
                            iE += 1440;
                        }
                        int i11 = iE / 60;
                        int i12 = iE % 60;
                        l.g("OTAStrategy", "rootHour = " + i11 + " rootMinute = " + i12);
                        SystemProperties.set("oplus.ota.autoinstall.time", i11 + " : " + i12);
                        long jF0 = g.F0(iE * 60, System.currentTimeMillis());
                        StringBuilder sb2 = new StringBuilder("the triggerTime is : ");
                        sb2.append(jF0);
                        l.g("OTAStrategy", sb2.toString());
                        jB = jF0;
                    }
                }
            } catch (Exception e3) {
                l.e("OTAStrategy", "calculateTheSotaSellModeAutoInstallTriggerTime: exception occurred", e3);
                jB = b(context);
            }
            f.v().s("key_sell_mode_sota_upgrade_alarm_time", jB);
        } else {
            jB = b(context);
        }
        alarmManager.setExact(0, jB, service);
    }

    public static void m(Context context) {
        if (context != null && i.f9941f.c("need_send_upgrade_card", false)) {
            long jG = i.f9941f.g("ota_update_time", -1L);
            if (System.currentTimeMillis() - jG < 86400000) {
                k0(context, jG);
            } else {
                i.f9941f.p("need_send_upgrade_card", false);
            }
        }
    }

    public static void m0() {
        f.f9938f.r(3, "ab_update_retry_times");
    }

    public static void n() {
        l.c("OTAStrategy", "clearDisableDownloadAndInstallRemind");
        f.f9938f.m("key_disable_download_install_remind");
    }

    public static void n0(Context context) {
        l.c("OTAStrategy", "set ota kill self when idle");
        Intent intent = new Intent("oplus.intent.action.OTA_KILL_SELF_WHEN_IDLE");
        intent.setPackage("com.oplus.ota");
        context.startService(intent);
    }

    public static void o() {
        l.c("OTAStrategy", "clear install notify cache!");
        f.f9938f.m("key_install_remind_count");
    }

    public static void o0(Context context, long j2) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("oplus.intent.action.START_OTA_QUESTIONNAIRE");
        intent.setPackage(context.getPackageName());
        intent.putExtra("extra_questionnaire_from_alarm", true);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(broadcast);
        l.c("OTAStrategy", "setOtaQuestionnaireAlarm triggerTime =" + g.E2(j2));
        alarmManager.setExact(1, j2, broadcast);
    }

    public static void p(Context context) {
        if (context == null) {
            return;
        }
        l.c("OTAStrategy", "clearOtaQuestionnaireTask");
        j(context);
        i.f9941f.m("expect_show_questionnaire_time");
        i.f9941f.m("questionnaire_delay_days");
        if (A(context) > 0) {
            Settings.Secure.putInt(context.getContentResolver(), "settings_need_start_ota_questionnaire", 0);
        }
    }

    public static void p0(Context context) {
        Intent intent = new Intent("oplus.intent.action.OTA_AUTO_DOWNLOAD");
        intent.setPackage(context.getPackageName());
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        l.c("OTAStrategy", "setDelayAutoDownloadAlarm!");
        new h(context, 1);
        alarmManager.setExact(1, System.currentTimeMillis() + 600000, service);
    }

    public static String q(String str) {
        String strF = id.a.f(str);
        l.c("OTAStrategy", "decryptStr: " + strF);
        return TextUtils.isEmpty(strF) ? "" : strF;
    }

    public static void q0(int i9, Context context) {
        if (context == null) {
            return;
        }
        if (!d(context)) {
            l.c("OTAStrategy", "tryStartOtaQuestionnaire check false, return!");
            return;
        }
        if (i.f9941f.g("expect_show_questionnaire_time", -1L) > 0) {
            l.c("OTAStrategy", "tryStartOtaQuestionnaire expect_show_questionnaire_time > 0, return!");
            return;
        }
        if (A(context) > 0) {
            l.c("OTAStrategy", "tryStartOtaQuestionnaire settings_need_start_ota_questionnaire > 0, return!");
            return;
        }
        if (i9 <= 0) {
            l.d("OTAStrategy", "tryStartOtaQuestionnaire delayDays illegal: " + i9 + ", use default 7");
            i9 = 7;
        }
        l.c("OTAStrategy", "tryStartOtaQuestionnaire delayDays = " + i9);
        long jCurrentTimeMillis = (((long) i9) * 86400000) + System.currentTimeMillis();
        boolean zR = i.f9941f.r(i9, "questionnaire_delay_days");
        boolean zS = i.f9941f.s("expect_show_questionnaire_time", jCurrentTimeMillis);
        if (zR && zS) {
            o0(context, jCurrentTimeMillis);
            return;
        }
        l.d("OTAStrategy", "tryStartOtaQuestionnaire write sp failed, skip set alarm! delayDaysWritten:" + zR + ", expectTimeWritten:" + zS);
    }

    public static JSONObject r(String str) {
        try {
            if (str.contains("{")) {
                l.c("OTAStrategy", "oh, maybe it is a decrypt string, so return!");
                return new JSONObject(str);
            }
            String strE = id.a.e(str);
            if (TextUtils.isEmpty(strE)) {
                return null;
            }
            l.c("OTAStrategy", "decryptParams: " + strE);
            return new JSONObject(strE);
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 7, instructions: 21 */
    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.removeConnection(BlockSplitter.java:166)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.removeExcHandler(BlockExceptionHandler.java:325)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.lambda$prepareTryBlocks$2(BlockExceptionHandler.java:208)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.prepareTryBlocks(BlockExceptionHandler.java:208)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static org.json.JSONObject s(org.json.JSONObject r2, com.allawn.cryptography.Session r3) {
        /*
            return r2
            r0.<init>()
            if (r3 != 0) goto L8
            goto L23
        L8:
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L16
            java.lang.String r2 = id.a.g(r2, r3)     // Catch: java.lang.Exception -> L16
            java.lang.String r3 = "params"
            r0.put(r3, r2)     // Catch: java.lang.Exception -> L16
            goto L23
        L16:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "encryptJson failed: "
            r3.<init>(r1)
            java.lang.String r1 = "OtaCryptoEnvelope"
            dc.a.o(r2, r3, r1)
        L23:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "encrypt json: "
            r2.<init>(r3)
            java.lang.String r3 = r0.toString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "OTAStrategy"
            n8.l.c(r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dd.a.s(org.json.JSONObject, com.allawn.cryptography.Session):org.json.JSONObject");
    }

    public static String t(String str, Session session) {
        String strG = id.a.g(str, session);
        dc.a.p("encrypt str: ", strG, "OTAStrategy");
        return strG;
    }

    public static void u(Context context) {
        Intent intent = new Intent("oplus.intent.action.OTA_DELAY_AUTO_INSTALL");
        intent.setPackage("com.oplus.ota");
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        int[] iArrM = g.M(context);
        int i9 = iArrM[0];
        int i10 = iArrM[1] - 30;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, i9);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(jCurrentTimeMillis);
        calendar2.set(11, 0);
        calendar2.set(12, i10);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        long timeInMillis2 = calendar2.getTimeInMillis();
        if (timeInMillis < jCurrentTimeMillis && jCurrentTimeMillis < timeInMillis2) {
            alarmManager.setExact(0, System.currentTimeMillis() + 1800000, service);
            return;
        }
        l.c("OTAStrategy", "not in install delay time");
        if (e(context)) {
            f.f9938f.u("at_night_install_entry", "install_entry");
            l0(context, "at_night_install_entry");
        }
    }

    public static void v(Context context, int i9, String str) {
        Intent intentK = g.K(context, new Intent("com.oplus.ota.MAIN"));
        if (intentK == null) {
            l.c("OTAStrategy", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentK);
        intent.setPackage("com.oplus.ota");
        intent.setFlags(268435456);
        intent.putExtra("button_click", "manualDownloadStart");
        intent.putExtra("downloadType", str);
        intent.putExtra("enter_from_any", i9);
        context.startActivity(intent);
    }

    public static void w(Context context, ExecutorService executorService, String str, boolean z10, int i9, String str2, String str3) {
        dc.a.q("feedbackInstallResultToServer: ", "OTAStrategy", z10);
        if (z10) {
            i.f9941f.p("last_install_failed", false);
        } else {
            i.f9941f.p("last_install_failed", true);
        }
        i.f9941f.m("ota_push_action_flags");
        i.f9941f.m("ota_push_expect_version_code");
        String str4 = (String) f.f9938f.l("unKnowPkgName", "old_otaVersion");
        String str5 = (String) f.f9938f.l(n8.h.x(), "new_otaVersion");
        String strI = f.f9938f.i("realOsVersion");
        String str6 = (String) f.f9938f.l(g.k0(), "old_colorosVersion");
        String strI2 = f.f9938f.i("new_androidVersion");
        boolean zC = f.f9938f.c("auto_download", false);
        boolean zQ0 = g.Q0(context);
        int iR1 = g.r1(strI, str6);
        String str7 = (String) f.f9938f.l("unKnow", "install_entry");
        String strA = n8.h.a();
        HashMap map = new HashMap();
        map.put(str4, g.v0(str4));
        map.put(str5, g.v0(str5));
        StringBuilder sbL = dc.a.l(" fromVer = ", str4, " toVer = ", str5, " dbNewOS = ");
        dc.a.s(sbL, strI, " localOS = ", str6, " newAndroidVer = ");
        l.h("OTAStrategy", androidx.view.e.q(sbL, strI2, " baseAndroidVersion = ", strA), map);
        fd.c cVar = new fd.c();
        cVar.f8923a = str4;
        cVar.f8924b = str5;
        cVar.c = z10;
        cVar.d = i9;
        cVar.f8925e = str2;
        cVar.f8926f = strI;
        cVar.f8927g = str6;
        cVar.f8928h = strI2;
        cVar.f8929i = strA;
        cVar.f8930j = str;
        cVar.f8931k = str3;
        cVar.f8932l = zC;
        cVar.f8933m = zQ0;
        cVar.f8934n = iR1;
        cVar.f8935o = str7;
        cVar.f8936p = false;
        executorService.execute(new ab.f(context, new fd.c(cVar)));
    }

    public static int x(Context context) {
        int intProperty = ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
        dc.a.m(intProperty, "current battery level is ", "OTAStrategy");
        return intProperty;
    }

    public static String y(Context context) {
        String str = (String) new h(context, 1).l("120#300", "ota_auto_install_time_tag");
        SystemUpdatePolicy systemUpdatePolicy = ((DevicePolicyManager) context.getSystemService("device_policy")).getSystemUpdatePolicy();
        if (systemUpdatePolicy == null || systemUpdatePolicy.getPolicyType() != 2) {
            return str;
        }
        String str2 = systemUpdatePolicy.getInstallWindowStart() + "#" + systemUpdatePolicy.getInstallWindowEnd();
        dc.a.p("maintenanceWindow: ", str2, "OTAStrategy");
        return str2;
    }

    public static int z(int i9, String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        try {
            if (str.contains(",")) {
                for (String str2 : str.split(",")) {
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList.add(Integer.valueOf(Integer.parseInt(str2.trim())));
                    }
                }
            } else {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.trim())));
            }
        } catch (NumberFormatException e3) {
            l.d("OTAStrategy", "There are illegal elements in the reminder array, get interval fail: " + e3.getMessage());
        }
        if (i9 >= arrayList.size()) {
            return -1;
        }
        try {
            return ((Integer) arrayList.get(i9)).intValue();
        } catch (IndexOutOfBoundsException unused) {
            return -1;
        }
    }
}
