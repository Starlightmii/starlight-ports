package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.a;
import com.oplusos.romupdate.service.KillSelfService;
import com.oplusos.romupdate.service.UpdateService;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ye {
    public static volatile boolean a;
    public static volatile boolean b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static final SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    public static String a(SimpleDateFormat simpleDateFormat, long j) {
        try {
            return simpleDateFormat.format(Long.valueOf(j));
        } catch (Exception e2) {
            nb.a("TimeUtils", "change epoch to date error:" + e2);
            return null;
        }
    }

    public static void b(Context context, String str) {
        String str2;
        if ("com.oplusos.romupdate.correct_time".equals(str)) {
            str2 = "pref.correct_last_alarm_time";
        } else if ("com.oplus.romupdate.pre_romupdate".equals(str)) {
            str2 = "pref.pre_rom_last_alarm_time";
        } else if ("oplus.intent.action.RUS_OTA_UPGRADE_WORK".equals(str)) {
            str2 = "pref.ota_up_last_alarm_time";
        } else if ("com.oplusos.romupdate.post_romupdate".equals(str)) {
            str2 = "pref.post_check_last_alarm_time";
        } else {
            str2 = "com.oplus.romupdate.broadcast.rom_update_filter_check".equals(str) ? "pref.last_alarm_time" : null;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        g8.F(context, str2);
    }

    public static long c(int i, String str) {
        int i2;
        long time;
        SimpleDateFormat simpleDateFormat = f;
        if (str == null || str.length() < 11) {
            return d();
        }
        if (i < 2 || i > 24) {
            return d();
        }
        String strSubstring = str.substring(11, 13);
        nb.a("TimeUtils", "currentHourString is ".concat(strSubstring));
        try {
            i2 = Integer.parseInt(strSubstring);
        } catch (Exception e2) {
            nb.a("TimeUtils", "get current hour error:" + e2);
            i2 = -1;
        }
        nb.a("TimeUtils", "currentHour is " + i2);
        if (i2 == -1) {
            return d();
        }
        int i3 = 24 / i;
        int i4 = ((i2 / i3) * i3) + i3;
        nb.a("TimeUtils", "baseHour is " + i4);
        try {
            time = simpleDateFormat.parse(str.substring(0, 10).concat(" 00:00:00")).getTime();
        } catch (Exception e3) {
            nb.a("TimeUtils", "change date to epoch error:" + e3.getMessage());
            time = -1L;
        }
        if (time == -1) {
            return d();
        }
        nb.a("TimeUtils", "baseDay is " + time + ", " + a(simpleDateFormat, time));
        long j = (((long) i4) * a.e) + time;
        nb.a("TimeUtils", "baseTime is " + j + ", " + a(simpleDateFormat, j));
        return j;
    }

    public static long d() {
        return System.currentTimeMillis() + ((long) (((Math.random() * 0.5d) + 0.5d) * 8.64E7d));
    }

    public static void e(String str, boolean z) {
        nb.a("TimeUtils", "set alarm running: " + str + ", running: " + z);
        if ("com.oplusos.romupdate.correct_time".equals(str)) {
            a = z;
            return;
        }
        if ("com.oplus.romupdate.pre_romupdate".equals(str)) {
            b = z;
            return;
        }
        if ("oplus.intent.action.RUS_OTA_UPGRADE_WORK".equals(str)) {
            c = z;
        } else if ("com.oplusos.romupdate.post_romupdate".equals(str)) {
            d = z;
        } else if ("com.oplus.romupdate.broadcast.rom_update_filter_check".equals(str)) {
            e = z;
        }
    }

    public static void f(UpdateService updateService, int i) {
        nb.a("TimeUtils", "post_rom update will be executed in 10 minutes");
        Intent intent = new Intent("com.oplusos.romupdate.post_romupdate");
        intent.setPackage(updateService.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(updateService, 0, intent, 67108864);
        AlarmManager alarmManager = (AlarmManager) updateService.getSystemService("alarm");
        if (alarmManager != null) {
            alarmManager.cancel(broadcast);
            long j = (((long) i) * 600000) + 1200000;
            alarmManager.set(2, j, broadcast);
            g8.I(updateService, "pref.post_check_last_alarm_time", j);
        }
    }

    public static void g(Context context, long j, String str, String str2) {
        Intent intent = new Intent("com.oplus.romupdate.broadcast.rom_update_filter_check");
        intent.setPackage(context.getPackageName());
        intent.putExtra("query_mode", str);
        intent.putExtra("msg_code", str2);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager == null) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            alarmManager.cancel(broadcast);
            g8.I(context, "pref.last_alarm_time", j);
            alarmManager.set(0, j, broadcast);
            return;
        }
        we weVar = new we();
        weVar.a = context;
        weVar.b = j;
        weVar.c = alarmManager;
        weVar.d = broadcast;
        VarHandle.storeStoreFence();
        new Thread(weVar).start();
    }

    public static void h(Context context) {
        nb.a("TimeUtils", "setRomUpdateFilterCheckAlarmByClientStrategy");
        long jQ = g8.q(context, "pref.last_alarm_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = f;
        String strA = a(simpleDateFormat, jCurrentTimeMillis);
        int i = g8.A(context).getInt("pref.update_frequency", 2);
        int i2 = 1;
        if (i < 1 || i > 24) {
            i = 1;
        }
        long jC = c(i, strA) + ((long) (Math.random() * ((double) (24 / i)) * 3600000.0d));
        String strA2 = a(simpleDateFormat, System.currentTimeMillis());
        int i3 = g8.A(context).getInt("pref.update_frequency", 2);
        if (i3 >= 1 && i3 <= 24) {
            i2 = i3;
        }
        long jC2 = (((long) (24 / i2)) * a.e) + c(i2, strA2);
        if (jQ > System.currentTimeMillis() && jQ <= jC2) {
            nb.a("TimeUtils", "reset alarm based on lastSetTime, " + a(simpleDateFormat, jQ));
            g(context, jQ, "client_auto", "");
            return;
        }
        nb.a("TimeUtils", "the nextTriggerTime is " + jC + ", " + a(simpleDateFormat, jC));
        g(context, jC, "client_auto", "");
    }

    public static void i(Context context, boolean z) {
        long jCurrentTimeMillis;
        long j;
        nb.a("TimeUtils", "setRomUpdateFilterCheckAlarmByServerStrategy");
        long jQ = g8.q(context, "check_cycle_round");
        long j2 = g8.A(context).getLong("check_cycle_offset", 0L);
        nb.a("TimeUtils", "checkCycleRound: " + jQ + ", checkCycleOffset: " + j2);
        if (jQ <= 0 || jQ > 86400 || j2 > jQ || j2 < 0) {
            g8.F(context, "check_cycle_strategy_version");
            nb.b("TimeUtils", "getServerCheckNextTriggerTime: round or offset have something wrong, return");
            jCurrentTimeMillis = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            for (long j3 = j2; j3 < 86400 && j3 >= 0; j3 += jQ) {
                arrayList.add(Long.valueOf(j3));
            }
            arrayList.add(Long.valueOf(j2 + 86400));
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(11);
            int i2 = calendar.get(12);
            int i3 = calendar.get(13);
            int i4 = (i2 * 60) + (i * 3600) + i3;
            nb.a("TimeUtils", "hour: " + i + ", minute: " + i2 + ", second: " + i3 + ", currentTime: " + i4);
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    j = 0;
                    break;
                }
                Object obj = arrayList.get(i5);
                i5++;
                long jLongValue = ((Long) obj).longValue();
                long j4 = i4;
                if (j4 < jLongValue) {
                    j = (jLongValue - j4) * 1000;
                    break;
                }
            }
            nb.a("TimeUtils", "TriggerTime: " + j);
            jCurrentTimeMillis = System.currentTimeMillis() + j;
        }
        if (jCurrentTimeMillis == 0) {
            nb.b("TimeUtils", "setRomUpdateFilterCheckAlarmByServerStrategy: trigger time is zero, use client strategy");
            h(context);
            return;
        }
        long j5 = g8.A(context).getLong("pref.last_alarm_time", 0L);
        SimpleDateFormat simpleDateFormat = f;
        if (!z && j5 > System.currentTimeMillis() && j5 - System.currentTimeMillis() <= a.f) {
            nb.a("TimeUtils", "reset alarm based on lastSetTime, " + a(simpleDateFormat, j5));
            g(context, j5, "server_auto", "");
            return;
        }
        nb.a("TimeUtils", "the nextTriggerTime is " + jCurrentTimeMillis + ", " + a(simpleDateFormat, jCurrentTimeMillis));
        g(context, jCurrentTimeMillis, "server_auto", "");
    }

    public static void j(Context context) {
        if (TextUtils.isEmpty(g8.B(context, "check_cycle_strategy_version", null))) {
            h(context);
        } else {
            i(context, false);
        }
    }

    public static void k(Context context) {
        long j;
        boolean z = g8.A(context).getBoolean("short_self_kill_switch", true);
        nb.a("Utils", "get short delay: return=" + z);
        if (z) {
            nb.a("TimeUtils", "set rus kill self alarm!! (8min)");
            j = 480000;
        } else {
            nb.a("TimeUtils", "set rus kill self alarm!! (15min)");
            j = a.h;
        }
        nb.a("TimeUtils", "set rus kill self when idle alarm!!");
        Intent intent = new Intent(context, (Class<?>) KillSelfService.class);
        intent.setAction("oplus.intent.action.RUS_KILL_SELF_WHEN_IDLE");
        PendingIntent service = PendingIntent.getService(context, 0, intent, 67108864);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager == null) {
            return;
        }
        alarmManager.cancel(service);
        long jCurrentTimeMillis = System.currentTimeMillis() + j;
        nb.a("TimeUtils", "show rus kill self when idle alarm time: " + jCurrentTimeMillis + "(" + a(f, jCurrentTimeMillis) + ")");
        alarmManager.set(0, jCurrentTimeMillis, service);
    }
}
