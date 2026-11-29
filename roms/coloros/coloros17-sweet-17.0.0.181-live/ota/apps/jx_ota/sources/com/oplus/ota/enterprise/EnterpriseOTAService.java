package com.oplus.ota.enterprise;

import android.app.OplusWhiteListManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.j;
import androidx.emoji2.text.n;
import com.oplus.ota.R;
import com.oplus.ota.enterprise.download.EnterpriseDownloadInfo;
import com.oplus.ota.enterprise.download.EnterpriseDownloadService;
import com.oplus.ota.enterprise.download.IEnterpriseDownloadStub;
import ic.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n8.g;
import n8.i;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class EnterpriseOTAService extends Service {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static IObserver f7979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ArrayList f7980u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public aa.e f7982b;
    public c c;
    public ExecutorService d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f7983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f7984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PowerManager f7985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.oplus.ota.enterprise.download.b f7986h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7988j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OplusWhiteListManager f7989p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerThread f7981a = new HandlerThread("EnterpriseOTAService", 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7987i = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f7990r = new a(this, 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f7991s = new b(this);

    static {
        ArrayList arrayList = new ArrayList();
        f7980u = arrayList;
        arrayList.add(2);
        arrayList.add(8);
        arrayList.add(9);
        arrayList.add(18);
        arrayList.add(11);
    }

    public static void a(EnterpriseOTAService enterpriseOTAService) {
        enterpriseOTAService.f7988j = false;
        String strD = ub.a.d(enterpriseOTAService.f7983e, "");
        if (strD.length() != 6) {
            strD = "000000";
        }
        Message messageObtainMessage = enterpriseOTAService.f7982b.obtainMessage();
        messageObtainMessage.what = 101;
        Bundle bundle = new Bundle();
        bundle.putString("verifyCode", strD);
        messageObtainMessage.setData(bundle);
        enterpriseOTAService.f7982b.sendMessage(messageObtainMessage);
    }

    public final void b() {
        this.f7989p.addStageProtectInfo(this.f7983e.getPackageName(), 7200000L);
        Context context = this.f7983e;
        aa.e eVar = this.f7982b;
        a aVar = this.f7990r;
        aa.f fVar = new aa.f(2);
        fVar.f191b = null;
        fVar.f192e = null;
        fVar.c = context;
        fVar.d = eVar;
        fVar.f193f = aVar;
        this.d.execute(fVar);
    }

    public final void c(Message message) {
        if (message == null) {
            l.i("EnterpriseOTAService", "pushEnterpriseVersion msg null !");
            return;
        }
        Bundle data = message.getData();
        boolean z10 = data.getBoolean("isPush", false);
        String string = data.getString("companyName", "");
        l.c("EnterpriseOTAService", "DI start-pushEnterpriseVersion isPush=" + z10 + "---companyName=" + string);
        if (!z10) {
            if (hd.b.f9632j) {
                sc.b.e(this.f7983e).i();
                return;
            }
            return;
        }
        sc.c cVarQ = sc.c.q();
        Context context = this.f7983e;
        cVarQ.getClass();
        w1.e eVar = context != null ? new w1.e(g.P1(R.style.DarkDialogStyle, context), 2131820878) : null;
        if (eVar == null) {
            l.i("EnterpriseOTADialogHelper", "showPushDialog builder is null !");
            return;
        }
        j jVar = (j) cVarQ.f13066a;
        if (jVar != null && jVar.isShowing()) {
            if (l.f11878b) {
                Log.v(l.c, "EnterpriseOTADialogHelper: PushDialog isShow");
                return;
            }
            return;
        }
        if (dd.a.S(context)) {
            return;
        }
        if (!Settings.canDrawOverlays(context)) {
            l.c("EnterpriseOTADialogHelper", "There are no overlays right to showPushDialog, so return");
            sc.b.e(context).i();
            return;
        }
        String str = ((Object) context.getResources().getText(R.string.open_platform_push_custom_name)) + ":" + string;
        eVar.C = 2038;
        eVar.B(R.string.open_platform_push_message);
        eVar.t(str);
        eVar.A(R.string.open_platform_push_see_details, new hd.j(cVarQ, context));
        ((androidx.appcompat.app.e) eVar.f477b).f410n = false;
        j jVarE = eVar.E();
        cVarQ.f13066a = jVarE;
        Window window = jVarE.getWindow();
        if (window == null) {
            l.g("EnterpriseOTADialogHelper", "ignoreMenuHOmeKey: window is null!");
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
            hg.c.Q(attributes);
        } catch (Exception unused) {
            l.c("EnterpriseOTADialogHelper", "Have some exception");
        }
        window.setAttributes(attributes);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (this.c == null) {
            this.c = new c(this);
        }
        return this.c;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        l.g("EnterpriseOTAService", "EnterpriseOTAService onCreate...");
        this.f7983e = getApplicationContext();
        this.f7981a.start();
        this.f7982b = new aa.e(this, this.f7981a.getLooper(), 4);
        this.d = Executors.newCachedThreadPool();
        this.f7984f = new f(this.f7983e);
        if (com.oplus.ota.enterprise.download.b.f8016g == null) {
            synchronized (com.oplus.ota.enterprise.download.b.class) {
                try {
                    if (com.oplus.ota.enterprise.download.b.f8016g == null) {
                        com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b(0);
                        bVar.f8020f = new com.oplus.ota.enterprise.download.a(bVar);
                        com.oplus.ota.enterprise.download.b.f8016g = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.oplus.ota.enterprise.download.b bVar2 = com.oplus.ota.enterprise.download.b.f8016g;
        this.f7986h = bVar2;
        Context context = this.f7983e;
        b bVar3 = this.f7991s;
        bVar2.f8018b = context;
        bVar2.d = bVar3;
        if (((IEnterpriseDownloadStub) bVar2.c) == null) {
            Intent intent = new Intent((Context) bVar2.f8018b, (Class<?>) EnterpriseDownloadService.class);
            ((Context) bVar2.f8018b).startService(intent);
            ((Context) bVar2.f8018b).bindService(intent, (com.oplus.ota.enterprise.download.a) bVar2.f8020f, 0);
        }
        this.f7985g = (PowerManager) this.f7983e.getSystemService("power");
        this.f7989p = new OplusWhiteListManager(this.f7983e);
        int iE = oc.a.e(this.f7983e);
        dc.a.v(iE, "updateLastUnexpectedState ,lastState = ", "EnterpriseOTAService");
        if (iE == -1 || iE == 0) {
            Context context2 = this.f7983e;
            if (ec.g.m()) {
                int i9 = Settings.Global.getInt(context2.getContentResolver(), "vab_update_user_type", 0);
                l.c("EnterpriseUtil", "readLastInstallFlag: " + i9);
                l.i("EnterpriseUtil", "clearInstallRecord updateEngineUser= " + i9 + " ,needCancelAndReset = true");
                List list = ec.a.f8729a;
                if (list.contains(Integer.valueOf(i9))) {
                    ec.g.g(context2, list);
                    new Thread(new n(5)).start();
                }
            }
        } else if (iE == 2) {
            int iB = i.b(this.f7983e);
            if (iB <= 0) {
                oc.a.l(5, this.f7983e);
                oc.a.i(-6, this.f7983e);
            } else if (iB == 2) {
                EnterpriseDownloadInfo enterpriseDownloadInfoB = oc.a.b(this.f7983e);
                enterpriseDownloadInfoB.f8003g = 1;
                if (enterpriseDownloadInfoB.c == enterpriseDownloadInfoB.d) {
                    l.i("EnterpriseOTAService", "updateLastUnexpectedState: info.downloadedSize == info.totalSize");
                    return;
                }
                a.a.J(this.f7983e);
                this.f7986h.h(enterpriseDownloadInfoB);
                oc.a.l(2, this.f7983e);
                oc.a.i(0, this.f7983e);
            } else if (iB == 1) {
                oc.a.l(5, this.f7983e);
                oc.a.i(-6, this.f7983e);
            }
        } else if (iE == 11 || iE == 18 || iE == 8 || iE == 9) {
            oc.a.l(7, this.f7983e);
        }
        Context context3 = this.f7983e;
        int iE2 = oc.a.e(context3);
        if (!ec.g.m() || ec.b.f8733e.contains(Integer.valueOf(iE2))) {
            return;
        }
        ec.g.g(context3, Arrays.asList(100));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ExecutorService executorService = this.d;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        if (intent == null) {
            return 2;
        }
        if (g.h1()) {
            l.c("EnterpriseOTAService", "Maintenance space can't create enterpriseOTAServices");
            stopSelf();
            return 2;
        }
        String action = intent.getAction();
        l.g("EnterpriseOTAService", "onStartCommand action=" + action);
        if (action.equals("oplus.intent.ota.enterprise.DOWNLOAD")) {
            this.f7982b.sendEmptyMessage(105);
        } else if (action.equals("oplus.intent.ota.enterprise.REPORT_INSTALL_RESULT")) {
            Message messageObtainMessage = this.f7982b.obtainMessage();
            Bundle bundle = new Bundle();
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(intent.getBooleanExtra("RESULT", false));
            } catch (Exception unused) {
                l.c("EnterpriseOTAService", "get Result error!");
            }
            bundle.putBoolean("RESULT", boolValueOf.booleanValue());
            messageObtainMessage.what = 118;
            messageObtainMessage.setData(bundle);
            this.f7982b.sendMessage(messageObtainMessage);
        } else if (action.equals("oplus.intent.ota.enterprise.CHECK_UPDATE_DI")) {
            this.f7988j = true;
            String strD = ub.a.d(this.f7983e, "");
            if (strD.length() != 6) {
                strD = "000000";
            }
            Message messageObtainMessage2 = this.f7982b.obtainMessage();
            messageObtainMessage2.what = 101;
            Bundle bundle2 = new Bundle();
            bundle2.putString("verifyCode", strD);
            messageObtainMessage2.setData(bundle2);
            this.f7982b.sendMessage(messageObtainMessage2);
        } else if (action.equals("oplus.intent.ota.enterprise.CLEAR_DATA_QUERY_AGAIN")) {
            this.f7982b.sendEmptyMessage(121);
        }
        return super.onStartCommand(intent, i9, i10);
    }
}
