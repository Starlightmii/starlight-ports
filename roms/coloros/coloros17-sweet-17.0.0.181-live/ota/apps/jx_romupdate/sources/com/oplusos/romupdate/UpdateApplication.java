package com.oplusos.romupdate;

import android.app.Application;
import android.app.OplusWhiteListManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import com.heytap.msp.push.HeytapPushManager;
import com.oplusos.romupdate.service.UpdateService;
import defpackage.ad;
import defpackage.bg;
import defpackage.dd;
import defpackage.eg;
import defpackage.f3;
import defpackage.g0;
import defpackage.g8;
import defpackage.j3;
import defpackage.j5;
import defpackage.mb;
import defpackage.n2;
import defpackage.nb;
import defpackage.o1;
import defpackage.u1;
import defpackage.ub;
import defpackage.v5;
import defpackage.ye;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class UpdateApplication extends Application {
    public static OplusWhiteListManager c;
    public Context a;
    public static final OkHttpClient b = new OkHttpClient();
    public static final bg d = new bg();

    public static void a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - g8.q(context, "last_add_protect_time") < 600000 || c == null) {
            return;
        }
        nb.a("UpdateApplication", "addStageProtectInfo, reason : ".concat(str));
        c.addStageProtectInfo(context.getPackageName(), "protect pkg", 600000L, d);
        g8.I(context, "last_add_protect_time", jCurrentTimeMillis);
    }

    public static void b(UpdateService updateService) {
        nb.a("UpdateApplication", "removeStageProtectInfo");
        OplusWhiteListManager oplusWhiteListManager = c;
        if (oplusWhiteListManager != null) {
            oplusWhiteListManager.removeStageProtectInfo(updateService.getPackageName());
        }
        g8.I(updateService, "last_add_protect_time", 0L);
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        Log.d("UpdateApplication", "log switch:" + j5.b);
        nb.c("UpdateApplication", "RomUpdateServiceApplication onCreate");
        this.a = getApplicationContext();
        f3 f3VarC = f3.c(this);
        f3VarC.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        nb.a("AppFeature", "getFeatureFromProvider currentTimeMillis start: " + jCurrentTimeMillis);
        try {
            j3.a(f3VarC.a.getContentResolver(), f3.c);
        } catch (Exception e) {
            nb.b("AppFeature", "enableAppFeatureCache:" + e.getMessage());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        nb.c("AppFeature", "getFeatureFromProvider currentTimeMillis end: " + jCurrentTimeMillis2 + " ,cost time(ms) :" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
        HandlerThread handlerThread = new HandlerThread("rus-service-handler");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        if (looper != null) {
            new o1(looper).b = this.a;
            VarHandle.storeStoreFence();
        }
        c = new OplusWhiteListManager(this.a);
        a(this.a, "proc start");
        eg.a(this.a);
        Context context = this.a;
        Log.i("RUSApplication", "log switch=" + nb.a);
        Uri uriFor = Settings.System.getUriFor("log_switch_type");
        if (uriFor != null) {
            context.getContentResolver().registerContentObserver(uriFor, true, new mb(context));
        }
        Context context2 = this.a;
        ArrayList arrayList = new ArrayList();
        ad adVar = new ad();
        String strD = f3.c(context2).d("com.oplus.romupdate.pubkey");
        String strD2 = f3.c(context2).d("com.oplus.romupdate.pubkey_ver");
        adVar.a = strD;
        adVar.b = strD2;
        arrayList.add(adVar);
        if (!v5.c.getAndSet(true)) {
            v5 v5VarA = v5.a();
            v5VarA.getClass();
            u1 u1Var = new u1();
            ub ubVar = new ub();
            ubVar.a = new Object[5];
            ubVar.c = new Object();
            VarHandle.storeStoreFence();
            u1Var.b = ubVar;
            u1Var.c = new Object();
            int i = dd.a;
            HashMap map = new HashMap();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ad adVar2 = (ad) obj;
                if (adVar2 != null) {
                    map.put("TEST_SCENE_1", adVar2);
                }
            }
            u1Var.d = map;
            n2 n2Var = new n2();
            n2Var.a = new n2();
            n2Var.b = new Handler(Looper.getMainLooper());
            VarHandle.storeStoreFence();
            u1Var.e = n2Var;
            u1Var.a = 60;
            VarHandle.storeStoreFence();
            v5VarA.a = u1Var;
        }
        Context context3 = this.a;
        if (context3 != null) {
            Context applicationContext = context3.getApplicationContext();
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) applicationContext.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && g8.A(applicationContext).getString("pref.register_id", "UNKNOWN").equals("UNKNOWN")) {
                g0 g0Var = new g0(5);
                g0Var.b = applicationContext;
                VarHandle.storeStoreFence();
                try {
                    if (HeytapPushManager.isSupportPush(applicationContext)) {
                        HeytapPushManager.init(applicationContext, j5.b);
                        nb.a("PushUtils", "register the push service");
                        HeytapPushManager.register(applicationContext, "1ed7c12916d64c98a95a3b2878c34f05", "d0144965544142c182528118364f5ea8", g0Var);
                    } else {
                        nb.a("PushUtils", "don't support push");
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    nb.b("PushUtils", "register error: " + e2.getMessage());
                }
            }
        }
        ye.j(this.a);
        ye.k(this.a);
    }
}
