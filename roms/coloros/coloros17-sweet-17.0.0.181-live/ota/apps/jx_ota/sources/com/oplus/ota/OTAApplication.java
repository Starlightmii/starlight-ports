package com.oplus.ota;

import a8.e;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.j;
import androidx.appcompat.app.n;
import androidx.appcompat.app.z;
import androidx.lifecycle.r0;
import androidx.lifecycle.y;
import com.allawn.cryptography.Crypto;
import com.allawn.cryptography.entity.CryptoInitParameters;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.entity.SceneConfig;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClient;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateClientFactory;
import com.heytap.mcssdk.PushManager;
import com.oplus.coreapp.appfeature.AppFeatureCache$CACHE_MODE;
import com.oplus.drs.statistics.OTrackConfig;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.amapi.OtaAmapiNotificationReceiverService;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.enterprise.IOTAAction;
import com.oplus.ota.service.OTAService;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.AcAccountManager;
import hd.c;
import hd.q;
import hd.t;
import hd.w;
import ic.f;
import ic.g;
import ic.i;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import n8.l;
import o8.d;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OTAApplication extends Application {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f7926e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f7927f = "OTAApplication";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f7928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static OkHttpClient f7929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static OTAApplication f7930i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Configuration f7932b;
    public IOTAAction c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7931a = 0;
    public final b d = new b(this);

    public static OTAApplication b() {
        return f7930i;
    }

    public static String c(OTAApplication oTAApplication) {
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) oTAApplication.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    public static OkHttpClient d() {
        if (f7929h == null) {
            f7929h = new OkHttpClient();
        }
        return f7929h;
    }

    public final IOTAAction a() {
        IOTAAction iOTAAction = this.c;
        if (iOTAAction != null) {
            return iOTAAction;
        }
        l.c("OTAApplication", "bindOtaService-Again");
        ComponentName componentName = new ComponentName("com.oplus.ota", "com.oplus.ota.enterprise.EnterpriseOTAService");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        bindService(intent, this.d, 1);
        return null;
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        f7930i = this;
        String strC = c(this);
        if (strC != null) {
            if ("com.oplus.ota".equals(strC)) {
                f7928g = false;
            } else if ("com.oplus.ota:ui".equals(strC)) {
                f7928g = true;
                f7927f = "OTAApplication_UI";
            }
            l.g("OTAApplication", "process init = ".concat(strC));
        }
        OTAApplication oTAApplication = f7930i;
        if (ic.b.f9933g == null) {
            synchronized (ic.b.class) {
                try {
                    if (ic.b.f9933g == null) {
                        ic.b bVar = new ic.b();
                        bVar.f9934a = oTAApplication;
                        ic.b.f9933g = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f.w(f7930i);
        OTAApplication oTAApplication2 = f7930i;
        if (i.f9941f == null) {
            synchronized (i.class) {
                try {
                    if (i.f9941f == null) {
                        i.f9941f = new i(oTAApplication2, "SP_TYPE_PREF_PERSISTENT", 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        OTAApplication oTAApplication3 = f7930i;
        if (g.f9939f == null) {
            synchronized (g.class) {
                try {
                    if (g.f9939f == null) {
                        g.f9939f = new g(oTAApplication3, "SP_TYPE_RECRUIT ", 0);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        OTAApplication oTAApplication4 = f7930i;
        String str = hd.f.f9661a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread(new n(oTAApplication4, 6)).start();
        } else {
            hd.f.b(oTAApplication4);
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        j jVar;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ComponentName componentName;
        super.onConfigurationChanged(configuration);
        l.c("OTAApplication", "onConfigurationChanged");
        boolean z10 = true;
        if (configuration != null) {
            int iY = e.y(configuration);
            dc.a.m(iY, "newFlipFont : ", "OTAApplication");
            String strC = c(f7930i);
            if (strC != null) {
                OTAApplication oTAApplication = f7930i;
                ActivityManager activityManager = (ActivityManager) oTAApplication.getSystemService("activity");
                if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (componentName = runningTasks.get(0).topActivity) != null) {
                    l.c("OTAApplication", "topActivity packageName : " + componentName.getPackageName() + ",packageName: " + oTAApplication.getPackageName());
                    if (!componentName.getPackageName().equals(oTAApplication.getPackageName()) && iY != this.f7931a && "com.oplus.ota:ui".equals(strC)) {
                        Process.killProcess(Process.myPid());
                    }
                }
            }
        }
        Configuration configuration2 = this.f7932b;
        if (configuration2 != null) {
            z10 = (configuration2.diff(configuration) & 1073746436) != 0;
        }
        this.f7932b = new Configuration(configuration);
        if (z10) {
            q qVarL = q.l();
            OTAApplication oTAApplication2 = f7930i;
            j jVar2 = (j) qVarL.f9685b;
            if (jVar2 != null && jVar2.isShowing()) {
                ((j) qVarL.f9685b).dismiss();
                qVarL.E(oTAApplication2);
            }
            j jVar3 = (j) qVarL.c;
            if (jVar3 != null && jVar3.isShowing()) {
                ((j) qVarL.c).dismiss();
                qVarL.I(oTAApplication2);
            }
            j jVar4 = (j) qVarL.f9686e;
            if (jVar4 != null && jVar4.isShowing()) {
                ((j) qVarL.f9686e).dismiss();
                qVarL.G(oTAApplication2);
            }
            j jVar5 = (j) qVarL.f9687f;
            if (jVar5 != null && jVar5.isShowing()) {
                ((j) qVarL.f9687f).dismiss();
                qVarL.H(oTAApplication2);
            }
            j jVar6 = (j) qVarL.f9688g;
            if (jVar6 != null && jVar6.isShowing()) {
                ((j) qVarL.f9688g).dismiss();
                qVarL.C(oTAApplication2);
            }
            j jVar7 = (j) qVarL.f9689h;
            if (jVar7 != null && jVar7.isShowing()) {
                ((j) qVarL.f9689h).dismiss();
                qVarL.F(oTAApplication2);
            }
            j jVar8 = (j) qVarL.d;
            if (jVar8 != null && jVar8.isShowing()) {
                ((j) qVarL.d).dismiss();
                qVarL.d = qVarL.D(oTAApplication2, qVarL.f9684a, (List) qVarL.f9690i);
            }
            qd.f fVarD = qd.f.d();
            OTAApplication oTAApplication3 = f7930i;
            j jVar9 = (j) fVarD.f12672h;
            if (jVar9 != null && jVar9.isShowing()) {
                ((j) fVarD.f12672h).dismiss();
                fVarD.m((JSONObject) fVarD.f12674j, oTAApplication3);
            }
            j jVar10 = (j) fVarD.f12673i;
            if (jVar10 != null && jVar10.isShowing()) {
                ((j) fVarD.f12673i).dismiss();
                if (Settings.canDrawOverlays(oTAApplication3)) {
                    fVarD.n(oTAApplication3);
                }
            }
            j jVar11 = (j) fVarD.f12668b;
            if (jVar11 != null && jVar11.isShowing()) {
                ((j) fVarD.f12668b).dismiss();
            }
            if (fVarD.f12667a && (jVar = (j) fVarD.d) != null && jVar.isShowing()) {
                ((j) fVarD.d).dismiss();
            }
            j jVar12 = (j) fVarD.f12671g;
            if (jVar12 == null || !jVar12.isShowing()) {
                return;
            }
            ((j) fVarD.f12671g).dismiss();
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        String string;
        Resources resources;
        int i9 = 2;
        int i10 = 3;
        final int i11 = 1;
        final int iY = 0;
        super.onCreate();
        OTAApplication oTAApplication = f7930i;
        String str = hd.b.f9625a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        l.g("AppFeature", "init currentTimeMillis : " + jCurrentTimeMillis);
        d.a(oTAApplication.getContentResolver(), hd.b.E, AppFeatureCache$CACHE_MODE.CACHE_AND_DB);
        hd.b.f9625a = d.d(oTAApplication.getContentResolver(), "com.oplus.ota.component_update_url");
        hd.b.f9626b = d.d(oTAApplication.getContentResolver(), "com.oplus.ota.contributors_url");
        hd.b.d = hd.b.f9625a;
        hd.b.c = hd.b.f9625a;
        hd.b.f9627e = hd.b.f9625a;
        hd.b.f9628f = d.d(oTAApplication.getContentResolver(), "com.oplus.ota.feedback_h5_url");
        hd.b.f9629g = d.d(oTAApplication.getContentResolver(), "com.oplus.ota.feedback_server_url");
        hd.b.f9630h = true;
        hd.b.f9631i = d.c(oTAApplication.getContentResolver(), "com.oplus.ota.cellular_download_choice_type", 1);
        hd.b.f9632j = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.show_enterprise_update_entry", false);
        hd.b.f9633k = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.allow_auto_download_under_wifi", true);
        hd.b.f9634l = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.later_button_exist", false);
        hd.b.f9635m = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.notify_low_memory", true);
        hd.b.f9636n = d.c(oTAApplication.getContentResolver(), "com.oplus.ota.show_version_type", 1);
        hd.b.f9637o = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.allow_download_under_2g", true);
        hd.b.f9638p = d.d(oTAApplication.getContentResolver(), "com.oplus.ota.enterprise_url");
        hd.b.f9639q = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.show_confidential_version", false);
        hd.b.f9640r = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.questionnaire_support", false);
        hd.b.f9641s = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.print_log", false);
        hd.b.f9642t = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.ab_streaming_enabled", false);
        hd.b.f9643u = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.hide_subversion", false);
        hd.b.f9644v = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.use_gota", false);
        String strE = d.e(oTAApplication.getContentResolver(), "com.oplus.ota.skin_thermal_threshold", "float");
        float f3 = 0.0f;
        if (strE != null) {
            try {
                f3 = Float.parseFloat(strE);
            } catch (Exception e3) {
                Log.i("AppFeatureProviderUtils", "getFloat error:" + e3.toString());
            }
        }
        hd.b.f9645w = f3;
        String string2 = Settings.Global.getString(oTAApplication.getContentResolver(), "com.oplus.ota.component_update_url");
        if (!TextUtils.isEmpty(string2)) {
            hd.b.f9625a = string2;
        }
        hd.b.x = d.c(oTAApplication.getContentResolver(), "com.oplus.ota.customized_auto_download_type", -1);
        hd.b.f9646y = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.compability_support", false);
        hd.b.f9647z = d.c(oTAApplication.getContentResolver(), "com.oplus.ota.cellular_download_notice_string", 0);
        hd.b.A = d.d(oTAApplication.getContentResolver(), "com.oplus.ota.brand");
        hd.b.B = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.install_check_support", false);
        hd.b.C = d.b(oTAApplication.getContentResolver(), "com.oplus.ota.allow_download_under_roaming", true);
        hd.b.D = d.d(oTAApplication.getContentResolver(), "com.oplus.ota.feedback_activity_region_mark");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sbK = dc.a.k("init currentTimeMillis : ", jCurrentTimeMillis2, " ,cost time(ms) :");
        sbK.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        l.g("AppFeature", sbK.toString());
        new Thread(new com.coloros.operationmanual.sdk.b(5)).start();
        hd.b.a(oTAApplication);
        try {
            ContentResolver contentResolver = oTAApplication.getContentResolver();
            hd.a aVar = new hd.a(oTAApplication, iY);
            if (contentResolver != null) {
                contentResolver.registerContentObserver(d.f12022a, true, aVar);
            }
        } catch (Exception e10) {
            l.d("AppFeature", "appFeatureProvider register failed:" + e10.toString());
        }
        AcAccountManager.init(f7930i, new AcAccountConfig.Builder().setAppId("30477429").setAppKey("402141a0c71b4e10bf6f289afbc51b17").create());
        dc.a.p("processName=", Application.getProcessName(), "OTAApplication");
        if (t.a(f7930i).c() || n8.g.b1()) {
            if (!n8.g.h1() || hd.b.f9632j) {
                l.c("OTAApplication", "we are not system user or in the work profile or gota exist, disable self");
                f7930i.getPackageManager().setApplicationEnabledSetting(f7930i.getPackageName(), 2, 0);
                Process.killProcess(Process.myPid());
                return;
            }
            l.c("OTAApplication", "In maintenance space and this is not a BusinessVersion");
        }
        new Thread(new Runnable(this) { // from class: com.oplus.ota.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ OTAApplication f7935b;

            {
                this.f7935b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Uri uriFor;
                int i12 = 1;
                int i13 = iY;
                OTAApplication oTAApplication2 = this.f7935b;
                switch (i13) {
                    case 0:
                        Object obj = OTAApplication.f7926e;
                        oTAApplication2.getClass();
                        ic.b.f9933g.g();
                        OTAApplication oTAApplication3 = OTAApplication.f7930i;
                        int i14 = l.f11877a;
                        String str2 = "log switch=" + l.f11878b;
                        String str3 = l.c;
                        Log.i(str3, str2);
                        if (l.f11878b) {
                            l.c("DcsUtil", "report Debug open");
                            OplusTrack.setDebug(true);
                        }
                        s4.a.d = l.f11878b;
                        try {
                            uriFor = Settings.System.getUriFor("log_switch_type");
                            break;
                        } catch (Exception e11) {
                            dc.a.o(e11, new StringBuilder("can not get uri log_switch_type "), str3);
                            uriFor = null;
                        }
                        if (uriFor != null) {
                            oTAApplication3.getContentResolver().registerContentObserver(uriFor, true, new hd.a(oTAApplication3, i12));
                        }
                        OplusTrack.getInstance("2002").init(oTAApplication2, new OTrackConfig.Builder().setEnv(0).build(), true);
                        return;
                    default:
                        Context applicationContext = oTAApplication2.getApplicationContext();
                        if (applicationContext != null) {
                            try {
                                boolean zB = fc.a.b(applicationContext);
                                applicationContext.getPackageManager().setComponentEnabledSetting(new ComponentName(applicationContext, (Class<?>) OtaAmapiNotificationReceiverService.class), zB ? 1 : 2, 1);
                                l.c("OemSysUpdate/AMAPI", "UUC NRS: ".concat(zB ? "ENABLED" : "DISABLED"));
                            } catch (Exception e12) {
                                l.i("OemSysUpdate/AMAPI", "applyUucNotificationServiceState: " + e12);
                            }
                            break;
                        }
                        if (fc.a.b(applicationContext)) {
                            Object obj2 = fc.a.f8913a;
                            synchronized (obj2) {
                                try {
                                    if (fc.a.f8914b == null) {
                                        try {
                                            OemSystemUpdateClient oemSystemUpdateClientCreate = OemSystemUpdateClientFactory.create(applicationContext);
                                            synchronized (obj2) {
                                                fc.a.f8914b = oemSystemUpdateClientCreate;
                                                break;
                                            }
                                            l.g("OemSysUpdate/AMAPI", "AMAPI: OemSystemUpdateClient ready");
                                            if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(applicationContext)) {
                                                OtaAmapiOemClientHooks.reportCurrentUpdateControlStateToAmapi(applicationContext, oemSystemUpdateClientCreate);
                                                OtaAmapiOemClientHooks.refreshUucInstructionFromGetSystemUpdate(applicationContext);
                                            }
                                        } catch (Exception e13) {
                                            l.i("OemSysUpdate/AMAPI", "init: OemSystemUpdateClient failed: " + e13);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return;
                        }
                        return;
                }
            }
        }).start();
        ArrayList arrayList = new ArrayList();
        SceneConfig sceneConfig = new SceneConfig();
        sceneConfig.setEncryptAlgorithm(EncryptAlgorithmEnum.AES_CTR_NOPADDING_256);
        sceneConfig.setNegotiationAlgorithm(NegotiationAlgorithmEnum.RSA);
        sceneConfig.setExpireTime(86400);
        sceneConfig.setNeedLongTermReuse(true);
        sceneConfig.setScene("ota");
        arrayList.add(sceneConfig);
        CryptoInitParameters.Builder builder = new CryptoInitParameters.Builder(this);
        builder.setSceneConfigList(arrayList);
        builder.setDeviceId(n8.g.v0(hd.f.a(this)));
        String str2 = hd.b.f9625a;
        String str3 = "";
        if (!TextUtils.isEmpty(str2)) {
            try {
                String host = URI.create(str2).getHost();
                str3 = !TextUtils.isEmpty(host) ? host : str2.replaceFirst("^https?://", "").split("/")[0];
            } catch (Exception e11) {
                dc.a.o(e11, new StringBuilder("parse biz hostname failed: "), "CryptoSDKUtil");
            }
        }
        l.c("CryptoSDKUtil", "crypto bizHostname: " + str3);
        if (!TextUtils.isEmpty(str3)) {
            HashMap map = new HashMap();
            map.put("ota", str3);
            builder.setBizHostnameMap(map);
        }
        Crypto.init(builder.build());
        l.c("OTAApplication", "initCryptoSDK");
        if (!f7928g) {
            l.c("OTAApplication", "init service");
            ec.f.i().f8738a = f7930i;
            if (ec.g.o()) {
                ec.g.x(false);
            }
            hd.d dVarB = hd.d.b(f7930i);
            dVarB.getClass();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS");
            if (dVarB.f9658i == null) {
                dVarB.f9658i = new z(dVarB, i10);
            }
            dVarB.f9653b.registerReceiver(dVarB.f9658i, intentFilter, "oplus.permission.OPLUS_COMPONENT_SAFE", null, 2);
            hd.d dVarB2 = hd.d.b(f7930i);
            dVarB2.getClass();
            new Thread(new c(dVarB2, i11)).start();
            hd.d dVarB3 = hd.d.b(f7930i);
            dVarB3.getClass();
            new Thread(new c(dVarB3, iY)).start();
            hd.d dVarB4 = hd.d.b(f7930i);
            dVarB4.getClass();
            new Thread(new c(dVarB4, i9)).start();
            w wVarD = w.d(f7930i);
            wVarD.getClass();
            new Thread(new db.d(wVarD, 12)).start();
            if (TextUtils.isEmpty((String) i.f9941f.l("", "ota_register_trigger_id"))) {
                OTAApplication oTAApplication2 = f7930i;
                a8.d dVar = new a8.d(oTAApplication2, i11);
                if (PushManager.isSupportPush(oTAApplication2)) {
                    l.c("OtaPushHelper", "the system support the push feature!");
                    PushManager pushManager = PushManager.getInstance();
                    dVar.c = pushManager;
                    pushManager.unRegister();
                    ((PushManager) dVar.c).register(oTAApplication2, "402141a0c71b4e10bf6f289afbc51b17", "ad2f314427474145965525e87083bf3c", dVar);
                } else {
                    l.c("OtaPushHelper", "the system don`t support the push feature!");
                }
            }
            new Thread(new com.coloros.operationmanual.sdk.b(i10)).start();
            l.c("OTAApplication", "printAppVersion: versionName = 17.0.3, versionCode = 17000003");
            startService(new Intent(this, (Class<?>) OTAService.class));
            final OTAApplication oTAApplication3 = f7930i;
            if (oTAApplication3 != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable(oTAApplication3) { // from class: com.oplus.ota.a

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ OTAApplication f7935b;

                    {
                        this.f7935b = oTAApplication3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Uri uriFor;
                        int i12 = 1;
                        int i13 = i11;
                        OTAApplication oTAApplication4 = this.f7935b;
                        switch (i13) {
                            case 0:
                                Object obj = OTAApplication.f7926e;
                                oTAApplication4.getClass();
                                ic.b.f9933g.g();
                                OTAApplication oTAApplication5 = OTAApplication.f7930i;
                                int i14 = l.f11877a;
                                String str4 = "log switch=" + l.f11878b;
                                String str5 = l.c;
                                Log.i(str5, str4);
                                if (l.f11878b) {
                                    l.c("DcsUtil", "report Debug open");
                                    OplusTrack.setDebug(true);
                                }
                                s4.a.d = l.f11878b;
                                try {
                                    uriFor = Settings.System.getUriFor("log_switch_type");
                                    break;
                                } catch (Exception e12) {
                                    dc.a.o(e12, new StringBuilder("can not get uri log_switch_type "), str5);
                                    uriFor = null;
                                }
                                if (uriFor != null) {
                                    oTAApplication5.getContentResolver().registerContentObserver(uriFor, true, new hd.a(oTAApplication5, i12));
                                }
                                OplusTrack.getInstance("2002").init(oTAApplication4, new OTrackConfig.Builder().setEnv(0).build(), true);
                                return;
                            default:
                                Context applicationContext = oTAApplication4.getApplicationContext();
                                if (applicationContext != null) {
                                    try {
                                        boolean zB = fc.a.b(applicationContext);
                                        applicationContext.getPackageManager().setComponentEnabledSetting(new ComponentName(applicationContext, (Class<?>) OtaAmapiNotificationReceiverService.class), zB ? 1 : 2, 1);
                                        l.c("OemSysUpdate/AMAPI", "UUC NRS: ".concat(zB ? "ENABLED" : "DISABLED"));
                                    } catch (Exception e13) {
                                        l.i("OemSysUpdate/AMAPI", "applyUucNotificationServiceState: " + e13);
                                    }
                                    break;
                                }
                                if (fc.a.b(applicationContext)) {
                                    Object obj2 = fc.a.f8913a;
                                    synchronized (obj2) {
                                        try {
                                            if (fc.a.f8914b == null) {
                                                try {
                                                    OemSystemUpdateClient oemSystemUpdateClientCreate = OemSystemUpdateClientFactory.create(applicationContext);
                                                    synchronized (obj2) {
                                                        fc.a.f8914b = oemSystemUpdateClientCreate;
                                                        break;
                                                    }
                                                    l.g("OemSysUpdate/AMAPI", "AMAPI: OemSystemUpdateClient ready");
                                                    if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(applicationContext)) {
                                                        OtaAmapiOemClientHooks.reportCurrentUpdateControlStateToAmapi(applicationContext, oemSystemUpdateClientCreate);
                                                        OtaAmapiOemClientHooks.refreshUucInstructionFromGetSystemUpdate(applicationContext);
                                                    }
                                                } catch (Exception e14) {
                                                    l.i("OemSysUpdate/AMAPI", "init: OemSystemUpdateClient failed: " + e14);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            l.c("CommonUtil", "initStmapAndVersionType");
            String strI = f.f9938f.i("new_timestamp_h5");
            String strI2 = f.f9938f.i("new_version_type");
            if (strI.isEmpty() || strI2.isEmpty()) {
                n8.g.L2(this);
            }
            l.c("CommonUtil", "initSettingInfo");
            try {
                string = Settings.System.getString(getContentResolver(), "oplus_custom_ota_version_info");
            } catch (Exception e12) {
                dc.a.o(e12, new StringBuilder("can not get oplus_custom_ota_version_info "), "CommonUtil");
                string = null;
            }
            if (string == null || string.isEmpty()) {
                n8.g.u2(this, false);
            }
            int iE = f.f9938f.e(-1, "update_state");
            if (iE == 13 || iE == 17) {
                new Thread(new n8.c(this, iY)).start();
            }
            OTAApplication oTAApplication4 = f7930i;
            if (gd.b.c == null) {
                synchronized (gd.b.class) {
                    try {
                        if (gd.b.c == null) {
                            gd.b bVar = new gd.b();
                            bVar.f9227b = null;
                            bVar.f9226a = oTAApplication4;
                            gd.b.c = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            gd.b.c.d();
        } else if (n8.g.h1()) {
            l.c("OTAApplication", "Maintenance space can not init UI ");
            Process.killProcess(Process.myPid());
        } else {
            l.c("OTAApplication", "init ui");
            if (f7930i.getPackageManager().hasSystemFeature("customize.version.my_company")) {
                ComponentName componentName = new ComponentName("com.oplus.ota", "com.oplus.ota.enterprise.EnterpriseOTAService");
                Intent intent = new Intent();
                intent.setComponent(componentName);
                bindService(intent, this.d, 1);
            }
            if (com.coui.appcompat.g.f()) {
                com.coui.appcompat.g.g(3, this);
                r0.f1845h.f1849f.a(new androidx.lifecycle.g() { // from class: com.oplus.ota.OTAApplication.1
                    @Override // androidx.lifecycle.g
                    public final void onStart(y yVar) {
                        boolean z10 = com.coui.appcompat.g.f3601a;
                        com.coui.appcompat.g.g(3, OTAApplication.this);
                    }

                    @Override // androidx.lifecycle.g
                    public final void onStop(y yVar) {
                        com.coui.appcompat.g.i();
                    }
                });
            }
        }
        OTAApplication oTAApplication5 = f7930i;
        if (oTAApplication5 != null && (resources = oTAApplication5.getResources()) != null) {
            try {
                iY = e.y(resources.getConfiguration());
            } catch (Exception e13) {
                dc.a.o(e13, new StringBuilder("onConfigChanged: "), "OTAApplication");
            }
        }
        this.f7931a = iY;
        this.f7932b = new Configuration(getResources().getConfiguration());
    }
}
