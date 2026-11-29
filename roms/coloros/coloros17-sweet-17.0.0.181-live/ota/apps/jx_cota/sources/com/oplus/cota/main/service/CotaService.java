package com.oplus.cota.main.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.UserManager;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.f0;
import b8.b;
import bb.c;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.wrapper.app.StatusBarManager;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import r8.a;
import r8.g0;
import r8.n0;
import r8.q;
import r8.t;
import z7.e;

/* JADX INFO: loaded from: classes.dex */
public class CotaService extends Service {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static long f5273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f5274g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Looper f5275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f5276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f5277c;
    public String d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f5278e = new f0(1, this);

    public final void a() {
        try {
            new StatusBarManager((android.app.StatusBarManager) this.f5277c.getSystemService("statusbar")).collapsePanels();
        } catch (Exception e10) {
            g0.d("CotaService", "collapseNotificaitonPanels " + e10.getMessage());
        }
    }

    public final void b() {
        if (this.f5276b.hasMessages(400)) {
            this.f5276b.removeMessages(400);
        }
        this.f5276b.sendMessage(this.f5276b.obtainMessage(400));
    }

    public final void c(Context context) {
        if (q.b().f8599a || !t.b().f8643k) {
            return;
        }
        q.b().c(context, 9, true, new e8.c(this, context, 0), new e8.c(this, context, 1));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f5277c = getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("CotaService");
        handlerThread.start();
        this.f5275a = handlerThread.getLooper();
        this.f5276b = new c(this, this.f5275a != null ? this.f5275a : getMainLooper(), 1);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.f5277c.registerReceiver(this.f5278e, intentFilter, 2);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        g0.c("CotaService", "----------------- onDestroy");
        e.k().f11091b = true;
        this.f5275a.quit();
        this.f5277c.unregisterReceiver(this.f5278e);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        if (intent != null) {
            String action = intent.getAction();
            try {
                g0.c("CotaService", "onStartCommand action=" + action + ",restart at night:" + intent.getBooleanExtra("restartAtNightAlarm", false));
            } catch (Exception e10) {
                g0.d("CotaService", e10.getMessage());
            }
            this.d = intent.getExtras() == null ? null : intent.getExtras().getString("from");
            g0.c("CotaService", "isUserUnlocked:" + ((UserManager) n0.f(this.f5277c).f8585a).isUserUnlocked() + "mQueryFrom: " + this.d);
            if (!action.equals("com.oplus.cota.COTA_SIM_STATE_CHANGED")) {
                if (action.equals("com.oplus.cota.COTA_START_DOWNLOAD")) {
                    boolean booleanExtra = intent.getBooleanExtra("downloadWithCellular", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("wifiappointmentnotification", false);
                    if (booleanExtra || booleanExtra2) {
                        e.k().t(true);
                    } else {
                        e.k().t(false);
                    }
                    if (this.f5276b.hasMessages(100)) {
                        this.f5276b.removeMessages(100);
                    }
                    if ("update_right_now".equals(intent.getStringExtra("button_click"))) {
                        if (a.v0(this.f5277c)) {
                            e.k().q();
                        }
                        if (a.F0(this.f5277c) || a.A(this.f5277c) < 20 || a.z() <= a.C()) {
                            a();
                            Intent intent2 = new Intent();
                            intent2.putExtra("showHintMsg", true);
                            intent2.putExtra("fromWifiAppointmentNotificationAction", booleanExtra2);
                            intent2.setFlags(335544320);
                            intent2.setClass(this.f5277c, DownloadActivity.class);
                            this.f5277c.startActivity(intent2);
                        } else {
                            r8.f0.j(this.f5277c).c();
                            b();
                        }
                        a.v1(this.f5277c, "click_from_notification");
                    } else {
                        b();
                    }
                    try {
                        if (!intent.getBooleanExtra("wifiappointmentdownload", false)) {
                            return 2;
                        }
                        this.f5276b.sendMessage(this.f5276b.obtainMessage(700));
                        return 2;
                    } catch (Exception e11) {
                        g0.d("CotaService", e11.getMessage());
                        return 2;
                    }
                }
                if (action.equals("com.oplus.cota.COTA_DOWNLOAD_BACKGROUND")) {
                    if (intent.getBooleanExtra("showDownloadErrorToast", false)) {
                        this.f5276b.sendEmptyMessage(TarArchiveEntry.MILLIS_PER_SECOND);
                        return 2;
                    }
                    this.f5276b.sendMessage(this.f5276b.obtainMessage(700));
                    return 2;
                }
                if (action.equals("com.oplus.cota.COTA_SHOW_UPDATE_DIALOG")) {
                    if (this.f5276b.hasMessages(800)) {
                        this.f5276b.removeMessages(800);
                    }
                    if (!TextUtils.isEmpty(intent.getStringExtra("show_update_resume"))) {
                        r8.f0.j(this.f5277c).c();
                        c(this.f5277c);
                        return 2;
                    }
                    if (a.x0(this.f5277c)) {
                        this.f5276b.sendMessage(this.f5276b.obtainMessage(500));
                        return 2;
                    }
                    this.f5276b.sendEmptyMessageDelayed(800, com.heytap.mcssdk.constant.a.f5015r);
                    return 2;
                }
                if (action.equals("com.oplus.cota.COTA_SHOW_REBOOT_DIALOG")) {
                    a();
                    this.f5276b.sendMessage(this.f5276b.obtainMessage(600));
                    return 2;
                }
                if (action.equals("com.oplus.cota.START_SERVICE")) {
                    if (intent.getBooleanExtra("removeProvisionedMsg", false) && this.f5276b.hasMessages(800)) {
                        g0.a("CotaService", "remove MSG_CHECK_DEVICE_PROVISIONED");
                        this.f5276b.removeMessages(800);
                    }
                    if (intent.getBooleanExtra("queryUpdate", false)) {
                        StringBuilder sbT = a0.c.t("onStartCommand action=", action, ",from:");
                        sbT.append(intent.getStringExtra("from"));
                        g0.c("CotaService", sbT.toString());
                        if (this.f5276b.hasMessages(900)) {
                            this.f5276b.removeMessages(900);
                        }
                        if (((UserManager) n0.f(this.f5277c).f8585a).isUserUnlocked()) {
                            if (this.f5276b.hasMessages(100)) {
                                this.f5276b.removeMessages(100);
                            }
                            this.f5276b.sendMessageDelayed(this.f5276b.obtainMessage(100), com.heytap.mcssdk.constant.a.f5015r);
                        } else {
                            this.f5276b.sendEmptyMessageDelayed(900, 2000L);
                        }
                    }
                    if (intent.getBooleanExtra("restartAtNightAlarm", false)) {
                        if (this.f5276b.hasMessages(1001)) {
                            this.f5276b.removeMessages(1001);
                        }
                        this.f5276b.sendEmptyMessage(1001);
                    }
                    if (!intent.getBooleanExtra("repeatRestartNotification", false)) {
                        return 2;
                    }
                    if (this.f5276b.hasMessages(1002)) {
                        this.f5276b.removeMessages(1002);
                    }
                    this.f5276b.sendEmptyMessage(1002);
                    return 2;
                }
                if ("com.oplus.cota.action.PAC_FAIL_DIALOG".equals(action)) {
                    Message messageObtainMessage = this.f5276b.obtainMessage(1003);
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        return 2;
                    }
                    g0.a("CotaService", "show download dialog, extras: " + extras);
                    messageObtainMessage.obj = new Bundle(extras);
                    this.f5276b.sendMessage(messageObtainMessage);
                    return 2;
                }
                if ("com.oplus.cota.action.DOWNLOAD_ONE_PAC".equals(action)) {
                    Bundle extras2 = intent.getExtras();
                    g0.a("CotaService", "download one pac: " + extras2);
                    if (extras2 == null) {
                        return 2;
                    }
                    g0.a("CotaService", "extras: " + extras2.getString("pacName"));
                    Message messageObtainMessage2 = this.f5276b.obtainMessage(1004);
                    messageObtainMessage2.obj = new Bundle(extras2);
                    this.f5276b.sendMessage(messageObtainMessage2);
                    return 2;
                }
                if ("com.oplus.cota.COMPANY_CLEAR_DIALOG".equals(action)) {
                    if (this.f5276b.hasMessages(WebSocketProtocol.CLOSE_NO_STATUS_CODE)) {
                        this.f5276b.removeMessages(WebSocketProtocol.CLOSE_NO_STATUS_CODE);
                    }
                    this.f5276b.sendMessage(this.f5276b.obtainMessage(WebSocketProtocol.CLOSE_NO_STATUS_CODE));
                    return 2;
                }
                if ("oplus.intent.action.COTA_FROM_CODE".equals(action)) {
                    if (this.f5276b.hasMessages(100)) {
                        this.f5276b.removeMessages(100);
                    }
                    t.b().f8638e = true;
                    Message messageObtainMessage3 = this.f5276b.obtainMessage(100);
                    messageObtainMessage3.arg1 = 1;
                    this.f5276b.sendMessage(messageObtainMessage3);
                    return 2;
                }
                if ("com.oplus.cota.COMPANY_STATUS_CALLBACK".equals(action)) {
                    Message messageObtainMessage4 = this.f5276b.obtainMessage(1006);
                    Bundle extras3 = intent.getExtras();
                    if (extras3 == null) {
                        return 2;
                    }
                    messageObtainMessage4.obj = new Bundle(extras3);
                    this.f5276b.sendMessage(messageObtainMessage4);
                    return 2;
                }
                if ("oplus.intent.action.GUIDE_FROM_NOTIFICATION".equals(action)) {
                    if (!a.H0(this.f5277c)) {
                        Toast.makeText(this.f5277c, R.string.company_apps_network_error, 0).show();
                        return 2;
                    }
                    r8.f0.j(this.f5277c).f();
                    Intent intent3 = new Intent();
                    intent3.setClass(this.f5277c, GuideActivity.class);
                    intent3.putExtra("fromCompany", true);
                    intent3.setFlags(268468224);
                    this.f5277c.startActivity(intent3);
                    return 2;
                }
                if (!action.equals("com.oplus.cota.COTA_SHOW_COMPANY_FORCE_REBOOT_DIALOG")) {
                    if (!"oplus.intent.action.COTA_FROM_NETWORKING_TIPS".equals(action)) {
                        return 2;
                    }
                    if (this.f5276b.hasMessages(100)) {
                        this.f5276b.removeMessages(100);
                    }
                    t.b().f8639f = true;
                    this.f5276b.sendEmptyMessage(100);
                    return 2;
                }
                if (!TextUtils.isEmpty(intent.getStringExtra("button_click"))) {
                    a.W0(this.f5277c);
                    return 2;
                }
                if (this.f5276b.hasMessages(1008)) {
                    this.f5276b.removeMessages(1008);
                }
                if (a.x0(this.f5277c)) {
                    this.f5276b.sendMessageDelayed(this.f5276b.obtainMessage(1007), 2000L);
                    return 2;
                }
                this.f5276b.sendEmptyMessageDelayed(1008, com.heytap.mcssdk.constant.a.f5015r);
                return 2;
            }
            if (this.f5276b.hasMessages(900)) {
                this.f5276b.removeMessages(900);
            }
            if (((UserManager) n0.f(this.f5277c).f8585a).isUserUnlocked()) {
                String string = intent.getExtras() != null ? intent.getExtras().getString("from") : "simChanged";
                Context applicationContext = getApplicationContext();
                c cVar = this.f5276b;
                b bVar = (b) new n1.c(applicationContext, cVar, string).f7222b;
                if (bVar != null) {
                    Message messageObtainMessage5 = cVar.obtainMessage(100);
                    messageObtainMessage5.obj = bVar;
                    bVar.b(cVar, messageObtainMessage5);
                }
            } else {
                this.f5276b.sendEmptyMessageDelayed(900, 2000L);
            }
        }
        return 2;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        g0.c("CotaService", "----------------- onTaskRemoved");
    }
}
