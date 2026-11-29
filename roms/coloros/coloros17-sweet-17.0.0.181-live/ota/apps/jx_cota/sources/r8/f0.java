package r8;

import android.R;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.main.service.LowBatteryForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SparseArray f8545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile f0 f8546g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Notification.Builder f8548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Notification f8549c;
    public final NotificationManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f8550e = {88866, 1988922, 1988923, 2019924, 1988925, 1988926, 20200512, 20200610};

    static {
        SparseArray sparseArray = new SparseArray();
        f8545f = sparseArray;
        sparseArray.put(20230702, "pac_install_success_group");
        sparseArray.put(20231127, "company_group");
    }

    public f0(Context context) {
        this.f8547a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.d = notificationManager;
        new Notification().icon = R.drawable.stat_sys_download;
        if (notificationManager.getNotificationChannel("cota_notify_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("cota_notify_channel_id", context.getString(com.oplus.cota.R.string.channel_name), 4));
        }
        if (notificationManager.getNotificationChannel("notify_downloading") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("notify_downloading", context.getString(com.oplus.cota.R.string.channel_name), 2));
        }
        if (notificationManager.getNotificationChannel("cota_notify_download_finish_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("cota_notify_download_finish_channel_id", context.getString(com.oplus.cota.R.string.channel_name), 5));
        }
        if (notificationManager.getNotificationChannel("notify_pac_update") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("notify_pac_update", context.getString(com.oplus.cota.R.string.channel_name), 4));
        }
        if (notificationManager.getNotificationChannel("notify_company_update") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("notify_company_update", context.getString(com.oplus.cota.R.string.channel_name), 5));
        }
        if (notificationManager.getNotificationChannel("notify_company_downloading") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("notify_company_downloading", context.getString(com.oplus.cota.R.string.channel_name), 2));
        }
    }

    public static f0 j(Context context) {
        if (f8546g == null) {
            synchronized (f0.class) {
                try {
                    if (f8546g == null) {
                        f8546g = new f0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8546g;
    }

    public static void v(Notification.Builder builder, String str) {
        g0.a("NotificationHelper", "setting notification header: " + str);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", str);
        builder.addExtras(bundle);
    }

    public final void a(String str) {
        g0.a("NotificationHelper", "building group notification");
        Notification.Builder channelId = new Notification.Builder(this.f8547a, str).setAutoCancel(true).setGroup("company_group").setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setGroupSummary(true).setOnlyAlertOnce(true).setChannelId(str);
        w(channelId);
        this.d.notify(20231127, channelId.build());
    }

    public final void b() {
        g0.a("NotificationHelper", "building group notification");
        Notification.Builder channelId = new Notification.Builder(this.f8547a, "notify_pac_update").setGroup("pac_install_success_group").setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setGroupSummary(true).setOnlyAlertOnce(true).setChannelId("notify_pac_update");
        x(channelId);
        this.d.notify(20230702, channelId.build());
    }

    public final void c() {
        Log.getStackTraceString(new Throwable());
        boolean z10 = g0.f8555a;
        if (a.u0() && t.b().j) {
            Context context = this.f8547a;
            context.stopService(new Intent(context, (Class<?>) LowBatteryForegroundService.class));
        }
        int i7 = 0;
        while (true) {
            int[] iArr = this.f8550e;
            if (i7 >= iArr.length) {
                ((x) a.f8516f.get(t.b().f8645m)).e(Boolean.FALSE, "pref.reboot_notify_upgrade");
                return;
            } else {
                this.d.cancel(iArr[i7]);
                i7++;
            }
        }
    }

    public final void d() {
        this.d.cancel(2019924);
        this.f8548b = null;
        this.f8549c = null;
    }

    public final void e(int i7, int i10) {
        NotificationManager notificationManager = this.d;
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        String str = (String) f8545f.get(i10);
        if (TextUtils.isEmpty(str)) {
            a0.c.w("no group found for id:", i10, "NotificationHelper");
            return;
        }
        if (activeNotifications != null) {
            ArrayList arrayList = new ArrayList();
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (str.equals(statusBarNotification.getNotification().getGroup())) {
                    g0.a("NotificationHelper", "find pac group notification:" + statusBarNotification.getId());
                    if (i7 == statusBarNotification.getId()) {
                        g0.a("NotificationHelper", "skip:" + i7 + " because already cancel");
                    } else {
                        arrayList.add(statusBarNotification);
                    }
                }
            }
            if (arrayList.size() == 1 && ((StatusBarNotification) arrayList.get(0)).getId() == i10) {
                g0.a("NotificationHelper", "only the group left, delete it.");
                notificationManager.cancel(i10);
            }
        }
    }

    public final void f() {
        g0.a("NotificationHelper", "cancel notification:20230921");
        this.d.cancel(20230921);
        e(20230921, 20231127);
    }

    public final void g() {
        g0.a("NotificationHelper", "cancel the Notification");
        if (a.u0() && t.b().j) {
            Context context = this.f8547a;
            context.stopService(new Intent(context, (Class<?>) LowBatteryForegroundService.class));
        }
        this.d.cancel(88866);
    }

    public final void h() {
        g0.a("NotificationHelper", "cancelPacWifiAppointment");
        ((x) a.f8516f.get(f8.b.TYPE_PAC)).e(Boolean.FALSE, "pac_wlan_notification");
        this.d.cancel(20230701);
        e(20230701, 20230702);
    }

    public final void i() {
        this.d.cancel(1988923);
        ((x) a.f8516f.get(t.b().f8645m)).e(Boolean.FALSE, "pref.reboot_notify_upgrade");
    }

    public final void k(int i7) {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        Notification.Builder smallIcon = new Notification.Builder(context, "cota_notify_channel_id").setOngoing(true).setAutoCancel(true).setSmallIcon(com.oplus.cota.R.drawable.notice_logo);
        Intent intent = new Intent("oplus.intent.action.COTA_DOWNLOAD");
        if (a.A0()) {
            intent = new Intent("oplus.intent.action.COMPANY_DOWNLOAD");
            a("notify_company_update");
        }
        Intent intentW = a.w(context, intent);
        if (intentW == null) {
            g0.a("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        if (i7 == 5) {
            intentW.putExtra("fromBatteryLowNotificationAction", true);
        }
        PendingIntent activity = PendingIntent.getActivity(context, 4, intentW, 335544320);
        smallIcon.setContentIntent(activity);
        Intent intent2 = new Intent(intentW);
        intent2.putExtra("showHintMsg", false);
        a0.c.w("notifyAction flag = ", i7, "NotificationHelper");
        NotificationManager notificationManager = this.d;
        if (i7 == 41) {
            String str = String.format(context.getString(com.oplus.cota.R.string.data_space_intall_noenough), a.B(context));
            smallIcon.setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_no_enough_space)).setContentText(str).setStyle(new Notification.BigTextStyle().bigText(str));
            intent2.putExtra("fromInsufficientStorageNotificationAction", true);
        } else if (i7 != 42) {
            switch (i7) {
                case 4:
                    if (a.A0()) {
                        String string = context.getString(com.oplus.cota.R.string.company_apps_download_fail_title);
                        String string2 = context.getString(com.oplus.cota.R.string.company_apps_download_string_downloading_error);
                        a("notify_company_update");
                        Notification.Builder style = new Notification.Builder(context, "notify_company_update").setAutoCancel(true).setContentTitle(string).setContentText(string2).setContentIntent(activity).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setGroup("company_group").setStyle(new Notification.BigTextStyle().bigText(string2));
                        w(style);
                        notificationManager.notify(20230920, style.build());
                        return;
                    }
                    smallIcon.setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_download_fail)).setAutoCancel(true);
                    break;
                case 5:
                    smallIcon.setContentTitle(context.getString(com.oplus.cota.R.string.lower_battery_title)).setContentText(String.format(context.getString(com.oplus.cota.R.string.lower_battery), "20%"));
                    intent2.putExtra("fromBatteryLowNotificationAction", true);
                    smallIcon.addAction(new Notification.Action.Builder((Icon) null, context.getString(com.oplus.cota.R.string.OK), PendingIntent.getActivity(context, 5, intent2, 335544320)).build());
                    break;
                case 6:
                    smallIcon.setContentTitle(context.getString(com.oplus.cota.R.string.download_switch_to_cellular_alert_title));
                    int i10 = t.b().f8645m.f5727a;
                    new HashMap();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new HashMap();
                    new ArrayList();
                    smallIcon.setContentText(context.getString(com.oplus.cota.R.string.download_switch_to_cellular_alert));
                    intent2.putExtra("fromSwitchToStorageNotificationAction", true);
                    smallIcon.addAction(new Notification.Action.Builder((Icon) null, context.getString(com.oplus.cota.R.string.download_continue), PendingIntent.getActivity(context, 5, intent2, 335544320)).build());
                    break;
                case 7:
                    smallIcon.setWhen(System.currentTimeMillis());
                    smallIcon.setOngoing(true);
                    smallIcon.setPriority(1);
                    smallIcon.setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320)).setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_downloading)).setContentText("");
                    break;
                case 8:
                    smallIcon.setWhen(System.currentTimeMillis());
                    smallIcon.setPriority(1);
                    smallIcon.setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320)).setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_network_error)).setContentText(context.getString(com.oplus.cota.R.string.notice_string_second_download_pause));
                    break;
                case 9:
                    smallIcon.setWhen(System.currentTimeMillis());
                    smallIcon.setPriority(1);
                    smallIcon.setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320)).setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_download_fail)).setContentText("");
                    break;
                default:
                    throw new IllegalArgumentException(okio.a.f(i7, "Unknown flag "));
            }
        } else {
            smallIcon.setWhen(System.currentTimeMillis());
            smallIcon.setPriority(1);
            smallIcon.setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320)).setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_download_fail)).setContentText("").setStyle(new Notification.BigTextStyle().bigText(""));
        }
        if (a.A0()) {
            smallIcon.setGroup("company_group");
            w(smallIcon);
        }
        if (!a.u0() || 5 != i7) {
            notificationManager.notify(88866, smallIcon.build());
            return;
        }
        Intent intent3 = new Intent(context, (Class<?>) LowBatteryForegroundService.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_notification", smallIcon.build());
        bundle.putInt("extra_notify_id", 88866);
        intent3.putExtra("extra_low_battery", bundle);
        context.startForegroundService(intent3);
    }

    public final void l() {
        Context context = this.f8547a;
        String string = context.getString(com.oplus.cota.R.string.company_apps_title);
        String string2 = context.getString(com.oplus.cota.R.string.company_apps_notify_update_content);
        a("notify_company_update");
        Notification.Builder style = new Notification.Builder(context, "notify_company_update").setOngoing(true).setContentTitle(string).setContentText(string2).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setGroup("company_group").setStyle(new Notification.BigTextStyle().bigText(string2));
        w(style);
        Intent intent = new Intent(context, (Class<?>) CotaService.class);
        intent.setAction("oplus.intent.action.GUIDE_FROM_NOTIFICATION");
        style.setContentIntent(PendingIntent.getService(context, 0, intent, 335544320));
        this.d.notify(20230921, style.build());
        HashMap map = a.f8516f;
        f8.b bVar = f8.b.TYPE_COMPANY;
        ((x) a.f8516f.get(bVar)).e(Integer.valueOf(((Integer) ((x) map.get(bVar)).a(0, "pref.prompt_update_times")).intValue() + 1), "pref.prompt_update_times");
    }

    public final void m() {
        g0.a("NotificationHelper", "notify pac has update");
        Context context = this.f8547a;
        if (!a.D1(context)) {
            g0.a("NotificationHelper", "already showed recommend app activity.");
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("notify_pac_update", "notify_pac_update", 4);
        NotificationManager notificationManager = this.d;
        notificationManager.createNotificationChannel(notificationChannel);
        String string = context.getString(com.oplus.cota.R.string.recommended_apps_title);
        String string2 = context.getString(com.oplus.cota.R.string.notify_recommended_app_text);
        b();
        Notification.Builder group = new Notification.Builder(context, "notify_pac_update").setOngoing(true).setAutoCancel(true).setContentTitle(string).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setContentText(string2).setStyle(new Notification.BigTextStyle().bigText(string2)).setGroup("pac_install_success_group");
        x(group);
        Intent intent = new Intent();
        Context context2 = this.f8547a;
        intent.setClass(context2, GuideActivity.class);
        intent.setFlags(268468224);
        group.setContentIntent(PendingIntent.getActivity(context2, 1, intent, 335544320));
        notificationManager.notify(20230613, group.build());
    }

    public final void n() {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        Notification.Builder builder = new Notification.Builder(context, "cota_notify_download_finish_channel_id");
        String string = context.getString(com.oplus.cota.R.string.notice_string_download_finish);
        if (a.A0()) {
            string = context.getString(com.oplus.cota.R.string.notice_string_download_finish_enterprise);
        }
        String strI = String.format(string, a.P());
        if ("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) {
            strI = new com.coui.appcompat.progressbar.q(4, context).i(a.P(), com.oplus.cota.R.string.notice_string_download_finish);
        }
        builder.setOngoing(true).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setContentText(strI).setStyle(new Notification.BigTextStyle().bigText(strI));
        builder.setChannelId("cota_notify_download_finish_channel_id");
        Intent intentW = a.w(context, new Intent("oplus.intent.action.COTA_DOWNLOAD"));
        if (intentW == null) {
            g0.a("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent(intentW);
        intent.setPackage("com.oplus.cota");
        intent.setFlags(268468224);
        intent.putExtra("fromDownloadFinishNotification", true);
        builder.setContentIntent(PendingIntent.getActivity(context, 3, intent, 335544320));
        builder.addAction(new Notification.Action.Builder((Icon) null, ("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) ? context.getString(com.oplus.cota.R.string.notice_button_restart_now) : context.getString(com.oplus.cota.R.string.notice_button_reboot), PendingIntent.getActivity(context, 2, intent, 335544320)).build());
        Notification notificationBuild = builder.build();
        notificationBuild.flags |= 16;
        c();
        this.d.notify(1988925, notificationBuild);
    }

    public final void o(String str) {
        g0.a("NotificationHelper", "notifyPacDownloadFail: " + str);
        f8.b bVar = f8.b.TYPE_PAC;
        Context context = this.f8547a;
        if (a.L0()) {
            g0.a("NotificationHelper", "silent download, do not show notification.");
            return;
        }
        f8.e eVarM = z7.e.k().m(2);
        NotificationChannel notificationChannel = new NotificationChannel("notify_pac_update", "notify_pac_update", 4);
        NotificationManager notificationManager = this.d;
        notificationManager.createNotificationChannel(notificationChannel);
        f8.d dVarE = eVarM.e(str);
        String string = context.getString(com.oplus.cota.R.string.pac_download_fail, dVarE.b(context));
        String string2 = context.getString(com.oplus.cota.R.string.check_network_retry);
        Intent intent = new Intent("com.oplus.cota.action.DOWNLOAD_ONE_PAC");
        intent.putExtra("pacName", str);
        g0.a("NotificationHelper", "info=" + dVarE);
        b();
        Notification.Builder group = new Notification.Builder(context, "notify_pac_update").setOngoing(true).setAutoCancel(true).setContentTitle(string).setContentText(string2).setContentIntent(PendingIntent.getService(context, str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND, intent, 335544320)).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setStyle(new Notification.BigTextStyle().bigText(string2)).setGroup("pac_install_success_group");
        x(group);
        g0.a("NotificationHelper", "package notification id:" + (str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND));
        notificationManager.notify(str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND, group.build());
        ((x) a.f8516f.get(bVar)).e(Boolean.TRUE, "pref.appointment_install_".concat(str));
    }

    public final void p(String str) {
        g0.a("NotificationHelper", "notifyPacDownloadFail: " + str);
        f8.b bVar = f8.b.TYPE_PAC;
        Context context = this.f8547a;
        if (a.L0()) {
            g0.a("NotificationHelper", "silent download, do not show notification.");
            return;
        }
        f8.d dVarE = z7.e.k().m(2).e(str);
        String string = context.getString(com.oplus.cota.R.string.download_stop, dVarE.b(context));
        String string2 = context.getString(com.oplus.cota.R.string.appointment_install_pac_content);
        Intent intent = new Intent("com.oplus.cota.action.PAC_FAIL_DIALOG");
        intent.putExtra("pacName", str);
        g0.a("NotificationHelper", "info=" + dVarE);
        b();
        Notification.Builder group = new Notification.Builder(context, "notify_pac_update").setAutoCancel(true).setOngoing(true).setContentTitle(string).setContentText(string2).setContentIntent(PendingIntent.getService(context, str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND, intent, 335544320)).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setStyle(new Notification.BigTextStyle().bigText(string2)).setGroup("pac_install_success_group");
        x(group);
        g0.a("NotificationHelper", "package notification id:" + (str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND));
        this.d.notify(str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND, group.build());
        ((x) a.f8516f.get(bVar)).e(Boolean.TRUE, "pref.appointment_install_".concat(str));
    }

    public final void q(boolean z10) {
        g0.a("NotificationHelper", "notifyPacWifiAppointment, justShow:" + z10);
        if (!z10) {
            ((x) a.f8516f.get(f8.b.TYPE_PAC)).e(Boolean.TRUE, "pac_wlan_notification");
        }
        Context context = this.f8547a;
        String string = context.getString(com.oplus.cota.R.string.appointment_install_pac_title);
        String string2 = context.getString(com.oplus.cota.R.string.auto_install_with_wlan);
        b();
        Notification.Builder group = new Notification.Builder(context, "notify_pac_update").setOngoing(true).setAutoCancel(true).setContentTitle(string).setContentText(string2).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setStyle(new Notification.BigTextStyle().bigText(string2)).setGroup("pac_install_success_group");
        x(group);
        if (!z10) {
            Intent intent = new Intent();
            Context context2 = this.f8547a;
            intent.setClass(context2, GuideActivity.class);
            intent.setFlags(268468224);
            group.setContentIntent(PendingIntent.getActivity(context2, 1, intent, 335544320));
        }
        this.d.notify(20230701, group.build());
    }

    public final void r() {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        Notification.Builder builder = new Notification.Builder(context, "cota_notify_download_finish_channel_id");
        String string = context.getString(com.oplus.cota.R.string.notice_restart_at_night);
        builder.setOngoing(true).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setAutoCancel(true).setContentText(string).setStyle(new Notification.BigTextStyle().bigText(string));
        builder.setChannelId("cota_notify_download_finish_channel_id");
        if (a.w(context, new Intent("oplus.intent.action.COTA_DOWNLOAD")) == null) {
            g0.a("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        Intent intent = new Intent("com.oplus.cota.COTA_SHOW_REBOOT_DIALOG");
        intent.setPackage("com.oplus.cota");
        intent.putExtra("button_click", "update_reboot");
        builder.setContentIntent(PendingIntent.getService(context, 3, intent, 335544320));
        builder.addAction(new Notification.Action.Builder((Icon) null, context.getString(com.oplus.cota.R.string.notice_button_restart_now), PendingIntent.getService(context, 2, intent, 335544320)).build());
        Notification notificationBuild = builder.build();
        notificationBuild.flags |= 16;
        c();
        this.d.notify(1988926, notificationBuild);
        Intent intent2 = new Intent("com.oplus.cota.START_SERVICE");
        intent2.setClass(context, CotaService.class);
        intent2.putExtra("repeatRestartNotification", true);
        PendingIntent service = PendingIntent.getService(context, 0, intent2, 201326592);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        alarmManager.setInexactRepeating(3, SystemClock.elapsedRealtime() + 86400000, 86400000L, service);
    }

    public final void s() {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        g0.a("NotificationHelper", "notifyResumeDownload");
        r rVarC = s.c(t.b().f8645m.f5727a);
        if (a.i(rVarC)) {
            g0.a("NotificationHelper", "cotaInfo is null, don`t notify!");
            return;
        }
        long j = Long.parseLong(rVarC.f8611e);
        int iLongValue = j != 0 ? (int) ((((Long) ((x) a.f8516f.get(t.b().f8645m)).a(0L, "pref.downloaded_size")).longValue() / j) * 100.0f) : 0;
        Notification.Builder builder = new Notification.Builder(context, "cota_notify_channel_id");
        builder.setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setOngoing(true).setAutoCancel(true).setProgress(100, iLongValue, false).setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_downloaded) + iLongValue + "%");
        builder.setChannelId("cota_notify_channel_id");
        Intent intentW = a.w(context, new Intent("oplus.intent.action.COTA_DOWNLOAD"));
        if (intentW == null) {
            g0.a("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        intentW.setFlags(268468224);
        intentW.setPackage("com.oplus.cota");
        builder.setContentIntent(PendingIntent.getActivity(context, 0, intentW, 67108864));
        Intent intent = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
        intent.setPackage("com.oplus.cota");
        intent.putExtra("button_click", "update_right_now");
        builder.addAction(new Notification.Action.Builder((Icon) null, context.getString(com.oplus.cota.R.string.button_resume_download), PendingIntent.getService(context, 1, intent, 335544320)).build());
        this.d.notify(20200610, builder.build());
    }

    public final void t() {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        g0.a("NotificationHelper", "notifyUpgrade");
        String string = String.format(context.getString(com.oplus.cota.R.string.notice_string_update), a.P());
        if (a.A0()) {
            string = String.format(context.getString(com.oplus.cota.R.string.notice_string_update_enterprise), a.P());
        }
        if ("Vodafone".equals(a.P())) {
            string = context.getString(com.oplus.cota.R.string.dialog_discovery_new_version_content_vodafong);
            if (a.J0() && !a.p0(context)) {
                string = string.replace("Vodafone", "Carrier");
            }
        } else if ("Vodacom".equals(a.P())) {
            string = context.getString(com.oplus.cota.R.string.dialog_discovery_new_version_content_vodacom);
        }
        Notification.Builder builder = new Notification.Builder(context, "cota_notify_channel_id");
        builder.setOngoing(true).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setContentText(string).setStyle(new Notification.BigTextStyle().bigText(string));
        builder.setChannelId("cota_notify_channel_id");
        Intent intentW = a.w(context, new Intent("oplus.intent.action.COTA_DOWNLOAD"));
        if (intentW == null) {
            g0.a("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        intentW.setFlags(268468224);
        builder.setContentIntent(PendingIntent.getActivity(context, 0, intentW, 67108864));
        Intent intent = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
        intent.setPackage("com.oplus.cota");
        intent.putExtra("button_click", "update_right_now");
        builder.addAction(new Notification.Action.Builder((Icon) null, ("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) ? context.getString(com.oplus.cota.R.string.button_update_vodafong) : context.getString(com.oplus.cota.R.string.notice_button_update), PendingIntent.getService(context, 2, intent, 335544320)).build());
        Notification notificationBuild = builder.build();
        c();
        this.d.notify(1988923, notificationBuild);
        ((x) a.f8516f.get(t.b().f8645m)).e(Boolean.TRUE, "pref.reboot_notify_upgrade");
    }

    public final void u() {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        g0.a("NotificationHelper", "notifyWifiAppoitment");
        String string = context.getString(com.oplus.cota.R.string.wifi_appointment_download_notification);
        if (a.A0()) {
            string = context.getString(com.oplus.cota.R.string.wifi_appointment_download_notification_enterprise);
        }
        String str = String.format(string, a.P());
        if ("Vodafone".equals(a.P())) {
            String string2 = context.getString(com.oplus.cota.R.string.download_in_nowifi_alert_vodafong);
            if (a.J0() && !a.p0(context)) {
                string2 = string2.replace("Vodafone", "Carrier");
            }
            str = String.format(string2, a.B(context));
        } else if ("Vodacom".equals(a.P())) {
            str = String.format(context.getString(com.oplus.cota.R.string.download_in_nowifi_alert_vodacom), a.B(context));
        }
        Notification.Builder builder = new Notification.Builder(context, "cota_notify_channel_id");
        builder.setOngoing(true).setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setContentText(str).setStyle(new Notification.BigTextStyle().bigText(str));
        builder.setChannelId("cota_notify_channel_id");
        Intent intentW = a.w(context, new Intent("oplus.intent.action.COTA_DOWNLOAD"));
        if (intentW == null) {
            g0.a("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        intentW.setPackage("com.oplus.cota");
        intentW.putExtra("resultWaitWifiDialog", true);
        intentW.setFlags(268468224);
        builder.setContentIntent(PendingIntent.getActivity(context, 0, intentW, 335544320));
        Intent intent = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
        intent.setPackage("com.oplus.cota");
        intent.putExtra("wifiappointmentnotification", true);
        builder.addAction(new Notification.Action.Builder((Icon) null, context.getString(com.oplus.cota.R.string.download_use_data), PendingIntent.getService(context, 1, intent, 335544320)).build());
        c();
        this.d.notify(20200512, builder.build());
    }

    public final void w(Notification.Builder builder) {
        v(builder, this.f8547a.getString(com.oplus.cota.R.string.company_apps_title));
    }

    public final void x(Notification.Builder builder) {
        v(builder, this.f8547a.getString(com.oplus.cota.R.string.recommended_apps_title));
    }

    public final void y() {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        g0.a("NotificationHelper", "showDownloadingNotification");
        Intent intent = new Intent("oplus.intent.action.COTA_DOWNLOAD");
        Notification.Builder builder = this.f8548b;
        NotificationManager notificationManager = this.d;
        if (builder != null) {
            notificationManager.cancel(2019924);
        } else if (a.A0()) {
            this.f8548b = new Notification.Builder(context, "notify_company_downloading");
            intent = new Intent("oplus.intent.action.COMPANY_DOWNLOAD");
            this.f8548b.setGroup("company_group");
            this.f8548b.setChannelId("notify_company_downloading");
            w(this.f8548b);
            a("notify_company_downloading");
        } else {
            Notification.Builder builder2 = new Notification.Builder(context, "notify_downloading");
            this.f8548b = builder2;
            builder2.setChannelId("notify_downloading");
        }
        r rVarC = s.c(t.b().f8645m.f5727a);
        if (a.i(rVarC)) {
            g0.a("NotificationHelper", "cotaInfo is null, don`t notify!");
            return;
        }
        long j = Long.parseLong(rVarC.f8611e);
        int iLongValue = j != 0 ? (int) ((((Long) ((x) a.f8516f.get(t.b().f8645m)).a(0L, "pref.downloaded_size")).longValue() / j) * 100.0f) : 0;
        this.f8548b.setSmallIcon(com.oplus.cota.R.drawable.notice_logo).setOngoing(true).setAutoCancel(true).setProgress(100, iLongValue, false).setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_downloading) + iLongValue + "%");
        Intent intentW = a.w(context, intent);
        if (intentW == null) {
            g0.a("NotificationHelper", "entry ui is not exist!!");
            return;
        }
        intentW.setPackage("com.oplus.cota");
        intentW.putExtra("fromDownloadingNotification", true);
        intentW.setFlags(67108864);
        this.f8548b.setContentIntent(PendingIntent.getActivity(context, 0, intentW, 335544320));
        this.f8549c = this.f8548b.build();
        c();
        notificationManager.notify(2019924, this.f8549c);
    }

    public final void z(int i7) {
        Context context = this.f8547a;
        n0.f(context).getClass();
        if (a.K0()) {
            g0.a("NotificationHelper", "we in the work profile, don`t notify!");
            return;
        }
        g0.a("NotificationHelper", "updateDownloadingNotification");
        if (this.f8548b == null || this.f8549c == null) {
            y();
        }
        Notification.Builder builder = this.f8548b;
        if (builder == null) {
            g0.a("NotificationHelper", "updateDownloadingNotification, null == mDownloadingNotificationBuilder!");
            return;
        }
        builder.setProgress(100, i7, false);
        this.f8548b.setContentTitle(context.getString(com.oplus.cota.R.string.notice_string_downloading) + i7 + "%");
        Notification notificationBuild = this.f8548b.build();
        this.f8549c = notificationBuild;
        this.d.notify(2019924, notificationBuild);
    }
}
