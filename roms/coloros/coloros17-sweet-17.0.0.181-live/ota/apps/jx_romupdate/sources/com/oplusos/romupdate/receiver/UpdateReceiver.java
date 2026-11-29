package com.oplusos.romupdate.receiver;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.OplusPackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.a;
import com.oplus.ota.OplusSystemUpdateInfo;
import com.oplusos.romupdate.service.ConnectivityJobService;
import com.oplusos.romupdate.service.UpdateService;
import defpackage.cg;
import defpackage.eg;
import defpackage.f3;
import defpackage.g8;
import defpackage.j5;
import defpackage.nb;
import defpackage.o1;
import defpackage.ye;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class UpdateReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int c = 0;
    public Context a;
    public o1 b;

    public static void d(Context context) {
        nb.a("UpdateReceiver", "setOtaUpgradeWorkAlarm");
        Intent intent = new Intent(context, (Class<?>) UpdateService.class);
        intent.setAction("oplus.intent.action.RUS_OTA_UPGRADE_WORK");
        PendingIntent service = PendingIntent.getService(context, 1, intent, 67108864);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager != null) {
            alarmManager.cancel(service);
            long jCurrentTimeMillis = System.currentTimeMillis() + 300000;
            alarmManager.set(0, jCurrentTimeMillis, service);
            nb.a("UpdateReceiver", "setOtaUpgradeWorkAlarm: set 5min alarm, time is: " + jCurrentTimeMillis);
            g8.I(context, "pref.ota_up_last_alarm_time", jCurrentTimeMillis);
        }
    }

    public final boolean a() {
        long jQ = g8.q(this.a, "first_right_time");
        if (jQ != 0) {
            return System.currentTimeMillis() - jQ > a.f;
        }
        nb.c("UpdateReceiver", "set correct time alarm");
        Context context = this.a;
        Intent intent = new Intent("com.oplusos.romupdate.correct_time");
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(broadcast);
        long jCurrentTimeMillis = System.currentTimeMillis() + 120000;
        alarmManager.set(0, jCurrentTimeMillis, broadcast);
        g8.I(context, "pref.correct_last_alarm_time", jCurrentTimeMillis);
        return false;
    }

    public final void b(Context context) {
        if (TextUtils.isEmpty(g8.B(context, "last_record_os_version", ""))) {
            g8.J(context, "last_record_os_version", g8.s(context));
        }
        if (TextUtils.isEmpty(g8.A(context).getString("last_record_product_name", ""))) {
            g8.J(context, "last_record_product_name", g8.x());
        }
        String string = g8.A(context).getString("last_record_product_name", "");
        String strX = g8.x();
        if (TextUtils.isEmpty(string) || !string.equals(strX)) {
            context.getContentResolver().delete(j5.a, null, null);
            g8.J(context, "last_record_product_name", strX);
            e();
        }
        String string2 = g8.A(context).getString("last_record_os_version", "");
        String strS = g8.s(context);
        try {
            nb.a("UpdateReceiver", "OSVersion:" + strS + " and recordOSVersion:" + string2);
            if (string2.equals(strS) && !g8.g("sys.oplus.cross.upgrade", "0").equals("1")) {
                return;
            }
            nb.a("UpdateReceiver", "clear db");
            context.getContentResolver().delete(j5.a, null, null);
            g8.J(context, "last_record_os_version", strS);
            e();
        } catch (Exception unused) {
            nb.a("UpdateReceiver", "error occurs when rus database configuration");
        }
    }

    public final void c() {
        ComponentName service;
        Context context = this.a;
        boolean z = false;
        if (context != null) {
            ComponentName componentName = new ComponentName(context.getPackageName(), ConnectivityJobService.class.getName());
            JobInfo pendingJob = ((JobScheduler) context.getSystemService("jobscheduler")).getPendingJob(20190919);
            if (pendingJob != null) {
                nb.a("Utils", "job id is " + pendingJob.getId());
                if (pendingJob.getId() == 20190919 && !pendingJob.isPersisted() && (service = pendingJob.getService()) != null && service.getClassName().equals(componentName.getClassName())) {
                    nb.a("Utils", "job 20190919 already exists");
                    z = true;
                }
            }
        }
        nb.a("UpdateReceiver", "isJobExist = " + Boolean.valueOf(z));
        if (z) {
            return;
        }
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        JobInfo.Builder builder = new JobInfo.Builder(20190919, new ComponentName(this.a.getPackageName(), ConnectivityJobService.class.getName()));
        builder.setRequiredNetworkType(1);
        jobScheduler.schedule(builder.build());
    }

    public final void e() {
        Context context = this.a;
        boolean z = ye.a;
        nb.a("TimeUtils", "pre_rom update will be executed in 10 minutes");
        Intent intent = new Intent("com.oplus.romupdate.pre_romupdate");
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager != null) {
            alarmManager.cancel(broadcast);
            alarmManager.set(2, 600000L, broadcast);
            g8.I(context, "pref.pre_rom_last_alarm_time", 600000L);
        }
    }

    public final void f(String str) {
        String string = Settings.Global.getString(this.a.getContentResolver(), "auto_time");
        boolean z = string != null && string.equals("1");
        long jQ = g8.q(this.a, "first_right_time");
        nb.c("UpdateReceiver", "autoTimeEnabled=" + z + ", firstRightTime=" + jQ + ", type=" + str);
        if (z && jQ == 0 && eg.e(this.a)) {
            g8.I(this.a, "first_right_time", System.currentTimeMillis());
            nb.c("UpdateReceiver", "setFirstRightTime " + System.currentTimeMillis());
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    public final boolean g(String str) {
        boolean zE = eg.e(this.a);
        nb.a("UpdateReceiver", "isNetworkEnable=" + zE);
        try {
            int i = Settings.System.getInt(this.a.getContentResolver(), "oplus_cta_update_service");
            if (i != 1 && i != 0) {
                c();
            } else {
                if (zE) {
                    NetworkInfo networkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getNetworkInfo(1);
                    if (networkInfo != null && networkInfo.isConnected()) {
                        i(false, str, "");
                        return true;
                    }
                    if (!a()) {
                        boolean zB = f3.c(this.a).b("com.oplus.romupdate.is_exp");
                        nb.a("AppFeature", "isExp: " + zB);
                        if (!zB) {
                            nb.c("UpdateReceiver", "alarmUpdate mobile network in one day, do not update");
                        }
                    }
                    i(false, str, "");
                    return true;
                }
                c();
            }
        } catch (Settings.SettingNotFoundException unused) {
        }
        return false;
    }

    public final boolean h(Context context, boolean z, String str, String str2) {
        boolean zE = eg.e(this.a);
        if (z) {
            if (!zE) {
                return false;
            }
            i(z, str, str2);
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = g8.B(this.a, "pref.rom_update_filter_check_time_v3", "1980-01-01 00:00:00");
        long time = 0;
        if (!TextUtils.isEmpty(strB)) {
            try {
                time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(strB).getTime();
            } catch (Exception e) {
                nb.b("PreUtils", "reFormatTime: " + e.getMessage());
            }
        }
        if (Math.abs(jCurrentTimeMillis - time) > a.f) {
            try {
                int i = Settings.System.getInt(context.getContentResolver(), "oplus_cta_update_service");
                if (i == 1 || i == 0) {
                    if (zE) {
                        nb.c("UpdateReceiver", "now to update");
                        NetworkInfo networkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getNetworkInfo(1);
                        if (networkInfo != null && networkInfo.isConnected()) {
                            i(z, str, str2);
                            return true;
                        }
                        if (!a()) {
                            boolean zB = f3.c(this.a).b("com.oplus.romupdate.is_exp");
                            nb.a("AppFeature", "isExp: " + zB);
                            if (!zB) {
                                nb.c("UpdateReceiver", "in oneday not wifi");
                                return false;
                            }
                        }
                        i(z, str, str2);
                        return true;
                    }
                }
            } catch (Settings.SettingNotFoundException unused) {
            }
        }
        if (!zE) {
            nb.a("UpdateReceiver", "network and time condition mismatch, set job to check nexttime");
            c();
        }
        nb.c("UpdateReceiver", "today can update false!");
        return false;
    }

    public final void i(boolean z, String str, String str2) {
        nb.a("UpdateReceiver", "startUpdateService " + z + ",queryMode: " + str + ",msgCode: " + str2);
        eg.a(this.a);
        Intent intent = new Intent();
        intent.putExtra("force_update", z);
        intent.putExtra("query_mode", str);
        intent.putExtra("msg_code", str2);
        intent.setClass(this.a, UpdateService.class);
        this.a.startService(intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Throwable {
        boolean zG;
        this.a = context;
        boolean z = true;
        if (this.b == null) {
            o1 o1Var = new o1(1);
            o1Var.b = new WeakReference(this);
            VarHandle.storeStoreFence();
            this.b = o1Var;
        }
        String action = intent.getAction();
        nb.c("UpdateReceiver", "action = " + action);
        if (action == null) {
            return;
        }
        ye.b(this.a, action);
        ye.k(this.a);
        String stringExtra = "";
        if (!"com.oplus.romupdate.broadcast.rom_update_filter_check".equals(action)) {
            if ("com.oplus.romupdate.pre_romupdate".equals(action)) {
                ye.e("com.oplus.romupdate.pre_romupdate", true);
                try {
                    eg.a(this.a);
                    Intent intent2 = new Intent("com.oplusos.romupdate.pre_romupdate");
                    intent2.setClass(this.a, UpdateService.class);
                    this.a.startService(intent2);
                    return;
                } catch (Throwable th) {
                    ye.e("com.oplus.romupdate.pre_romupdate", false);
                    throw th;
                }
            }
            if ("com.oplusos.romupdate.post_romupdate".equals(action) && eg.e(this.a)) {
                ye.e("com.oplusos.romupdate.post_romupdate", true);
                try {
                    eg.a(this.a);
                    Intent intent3 = new Intent("com.oplusos.romupdate.post_romupdate");
                    intent3.setClass(this.a, UpdateService.class);
                    this.a.startService(intent3);
                    return;
                } catch (Throwable th2) {
                    ye.e("com.oplusos.romupdate.post_romupdate", false);
                    throw th2;
                }
            }
            if ("com.oplusos.romupdate.job_check".equals(action)) {
                h(context, false, "client_auto", "");
                return;
            }
            if ("android.intent.action.BOOT_COMPLETED".equals(action)) {
                try {
                    OplusSystemUpdateInfo systemUpdateInfo = OplusPackageManager.getOplusPackageManager(this.a).getSystemUpdateInfo();
                    if (systemUpdateInfo.getUpdateType() != 1 && systemUpdateInfo.getUpdateType() != 3) {
                        z = false;
                    }
                    boolean zIsUpdateSucc = systemUpdateInfo.isUpdateSucc();
                    if (z && zIsUpdateSucc) {
                        nb.c("UpdateReceiver", "ota sucess!");
                        b(context);
                        d(context);
                    }
                } catch (Exception e) {
                    nb.a("UpdateReceiver", "update has ex:" + e.getMessage());
                }
                new cg(this, context).start();
                ye.j(this.a);
                return;
            }
            if ("com.oplus.engineermode.EngineerModeMain".equals(action)) {
                try {
                    stringExtra = intent.getStringExtra("order");
                } catch (Exception e2) {
                    nb.a("UpdateReceiver", "get string failed:" + e2.getMessage());
                }
                if ("*##*8110#".equals(stringExtra)) {
                    nb.c("UpdateReceiver", "order:*##*8110#");
                    o1 o1Var2 = this.b;
                    o1Var2.sendMessageDelayed(o1Var2.obtainMessage(101), a.r);
                    return;
                }
                return;
            }
            if ("android.intent.action.TIME_SET".equals(action)) {
                f("time-change");
                ye.j(this.a);
                return;
            }
            if ("com.oplusos.romupdate.correct_time".equals(action)) {
                ye.e("com.oplusos.romupdate.correct_time", true);
                try {
                    f("alarm");
                    return;
                } finally {
                    ye.e("com.oplusos.romupdate.correct_time", false);
                }
            }
            return;
        }
        ye.e("com.oplus.romupdate.broadcast.rom_update_filter_check", true);
        try {
            if (g8.A(this.a).getBoolean("pref.filter_check_alarm_set_by_push", false)) {
                String stringExtra2 = intent.getStringExtra("msg_code");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    stringExtra = stringExtra2;
                }
                zG = h(this.a, true, "push", stringExtra);
                try {
                    g8.A(this.a).edit().putBoolean("pref.filter_check_alarm_set_by_push", false).apply();
                } catch (Throwable th3) {
                    th = th3;
                    if (!zG) {
                        ye.e("com.oplus.romupdate.broadcast.rom_update_filter_check", false);
                    }
                    throw th;
                }
            } else {
                zG = g(intent.getStringExtra("query_mode"));
            }
            if (!zG) {
                ye.e("com.oplus.romupdate.broadcast.rom_update_filter_check", false);
            }
            ye.j(this.a);
        } catch (Throwable th4) {
            th = th4;
            zG = false;
        }
    }
}
