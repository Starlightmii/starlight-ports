package a5;

import a2.k;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Toast;
import androidx.core.view.e0;
import androidx.core.view.t0;
import androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1;
import androidx.lifecycle.r;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.textfield.m;
import com.google.android.material.textfield.q;
import com.oplus.drs.core.upload.upload.j;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.compatibility.CompatibilityService;
import com.oplus.ota.service.OTAService;
import com.oplus.ota.shelf.s;
import com.oplus.ota.strategy.ConnectivityJobService;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.thirdkit.sdk.ThirdkitSDK;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.platform.usercenter.tools.device.OpenIDHelper;
import g4.n;
import g4.p;
import g4.v;
import hd.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.reflect.w;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.u;
import n8.l;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f145b;
    public Object c;

    public /* synthetic */ e() {
        this.f144a = 17;
    }

    public static void a(PowerManager.WakeLock wakeLock, k0 k0Var) {
        if (k0Var != null) {
            k0Var.close();
        }
        if (wakeLock.isHeld()) {
            wakeLock.release();
        }
    }

    private final void b() {
        k0 k0VarF;
        synchronized (OTAApplication.f7926e) {
            if (((PowerManager.WakeLock) this.f145b) == null) {
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ((Context) this.c).getSystemService("power")).newWakeLock(536870913, "ota:UserTagDataFeedbackRunnable");
                this.f145b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.acquire(20000L);
            }
            try {
                f0 f0VarU = com.oplus.ota.query.i.u((Context) this.c);
                if (f0VarU == null) {
                    l.d("UserTagDataFeedbackRunnable", "UserTagDataFeedbackRunnable request is null");
                    if (((PowerManager.WakeLock) this.f145b).isHeld()) {
                        ((PowerManager.WakeLock) this.f145b).release();
                    }
                    return;
                }
                k0VarF = Settings.Secure.getInt(((Context) this.c).getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarU)).f() : null;
                try {
                    if (k0VarF == null) {
                        l.g("UserTagDataFeedbackRunnable", "UserTagDataFeedbackRunnable HttpResponse Response is null");
                    } else {
                        int iB = k0VarF.b();
                        l.g("UserTagDataFeedbackRunnable", "UserTagDataFeedbackRunnable response state is " + iB);
                        if (iB == 200) {
                            l.g("UserTagDataFeedbackRunnable", "userTag result feedback success!");
                            ic.i.f9941f.m("manual_check_number");
                            ic.i.f9941f.m("taste_check_number");
                            ic.i.f9941f.m("manual_download_number");
                            ic.i.f9941f.m("manual_install_number");
                            ic.i.f9941f.m("enter_recruit_page_number");
                            ic.i.f9941f.m("select_later_button_number");
                            ic.i.f9941f.m("notice_download_dialog_show_number");
                            v6.a.T(k0VarF.f12211g);
                        } else {
                            l.d("UserTagDataFeedbackRunnable", "response return error.");
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    l.d("UserTagDataFeedbackRunnable", "UserTagDataFeedbackRunnable Exception:" + e);
                }
                if (k0VarF != null) {
                    k0VarF.close();
                }
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.f145b;
                if (wakeLock != null && wakeLock.isHeld()) {
                    ((PowerManager.WakeLock) this.f145b).release();
                    this.f145b = null;
                }
            } catch (Exception e10) {
                e = e10;
                k0VarF = null;
            }
        }
    }

    private final void c() {
        Set set;
        zak zakVar = (zak) this.f145b;
        ConnectionResult connectionResult = zakVar.f5249b;
        boolean zK = connectionResult.k();
        v vVar = (v) this.c;
        if (zK) {
            zav zavVar = zakVar.c;
            i4.l.d(zavVar);
            ConnectionResult connectionResult2 = zavVar.c;
            if (!connectionResult2.k()) {
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(connectionResult2)), new Exception());
                vVar.f9141g.f(connectionResult2);
                vVar.f9140f.k();
                return;
            }
            p pVar = vVar.f9141g;
            IBinder iBinder = zavVar.f5133b;
            IAccountAccessor iAccountAccessorAsInterface = iBinder == null ? null : IAccountAccessor.Stub.asInterface(iBinder);
            pVar.getClass();
            if (iAccountAccessorAsInterface == null || (set = vVar.d) == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                pVar.f(new ConnectionResult(4, null, null));
            } else {
                pVar.d = iAccountAccessorAsInterface;
                pVar.f9126e = set;
                if (pVar.f9124a) {
                    ((com.google.android.gms.common.api.c) pVar.f9125b).c(iAccountAccessorAsInterface, set);
                }
            }
        } else {
            vVar.f9141g.f(connectionResult);
        }
        vVar.f9140f.k();
    }

    private final void e() {
        try {
            SimplerRouter simplerRouter = (SimplerRouter) this.c;
            Context context = (Context) this.f145b;
            String str = SimplerRouter.f7766i;
            simplerRouter.getClass();
            boolean zE = SimplerRouter.e(context);
            if (zE != ((SimplerRouter) this.c).c) {
                a.a.o("SimplerRouter", "DRS channel recheck: " + ((SimplerRouter) this.c).c + " -> " + zE);
                ((SimplerRouter) this.c).c = zE;
            }
            if (zE) {
                ((SimplerRouter) this.c).l((Context) this.f145b, false);
            } else {
                ((SimplerRouter) this.c).f7773h = false;
            }
        } catch (Throwable unused) {
        }
        ((SimplerRouter) this.c).f7770e = false;
    }

    private final void f() {
        CompatibilityService compatibilityService = (CompatibilityService) this.f145b;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) compatibilityService.getSystemService("power")).newWakeLock(1, "ota:ota_query_zip");
        wakeLockNewWakeLock.acquire(20000L);
        try {
            if (m(compatibilityService) == 0) {
                Thread.sleep(4000L);
                int iL = l(compatibilityService);
                if (iL == 1) {
                    k(1);
                    l.c("CompatibilitySearchRunnable", "thirdkitsdk execute error!");
                } else if (iL == 0) {
                    k(0);
                    l.c("CompatibilitySearchRunnable", "thirdkitsdk execute success!");
                } else {
                    k(-2);
                    l.c("CompatibilitySearchRunnable", "network error!");
                }
            }
        } catch (Exception e3) {
            l.d("CompatibilitySearchRunnable", "CompabilitySearchRunnable run" + e3.getMessage());
        } finally {
            if (wakeLockNewWakeLock.isHeld()) {
                wakeLockNewWakeLock.release();
            }
        }
    }

    private final void g() {
        int i9 = 0;
        while (true) {
            try {
                ((Runnable) this.f145b).run();
            } catch (Throwable th) {
                a0.m(EmptyCoroutineContext.INSTANCE, th);
            }
            kotlinx.coroutines.internal.f fVar = (kotlinx.coroutines.internal.f) this.c;
            Runnable runnableM = fVar.m();
            if (runnableM == null) {
                return;
            }
            this.f145b = runnableM;
            i9++;
            if (i9 >= 16) {
                u uVar = fVar.d;
                if (uVar.k(fVar)) {
                    uVar.g(fVar, this);
                    return;
                }
            }
        }
    }

    private final void i() {
        n9.b bVar = (n9.b) this.c;
        bVar.getClass();
        String str = "record-" + System.currentTimeMillis();
        n9.a aVar = new n9.a(str, (ArrayList) this.f145b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!bVar.c(aVar, str) && !aVar.d.isEmpty()) {
            bVar.b(aVar, str);
        }
        v8.d.j("IngestPipeline", "[" + str + "] recordBatch done in " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, rt=" + aVar.f11882e.size() + ", nr=" + aVar.f11883f.size());
    }

    private final void j() {
        androidx.customview.widget.g gVar = ((SwipeDismissBehavior) this.c).f5313a;
        if (gVar == null || !gVar.g()) {
            return;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        e0.m((View) this.f145b, this);
    }

    public static int l(CompatibilityService compatibilityService) {
        gc.f fVar = new gc.f();
        Bundle bundle = new Bundle();
        bundle.putString("osVersion", gc.f.f9220b);
        bundle.putString("androidVersion", gc.f.c);
        bundle.putBinder("callback", fVar.f9221a);
        int iExecuteWithSort = ThirdkitSDK.executeWithSort(compatibilityService, "getCompabilityData", bundle);
        dc.a.m(iExecuteWithSort, "getCompabilityData execute ", "CompatibilitySearch");
        return iExecuteWithSort;
    }

    public static int m(CompatibilityService compatibilityService) {
        new gc.f();
        Bundle bundle = new Bundle();
        bundle.putString("osVersion", gc.f.f9220b);
        bundle.putString("androidVersion", gc.f.c);
        int iExecute = ThirdkitSDK.execute(compatibilityService, "updateCompabilityData", bundle);
        dc.a.m(iExecute, "updateCompatibilityData execute ", "CompatibilitySearch");
        return iExecute;
    }

    public void k(int i9) {
        aa.e eVar = (aa.e) this.c;
        Message messageObtainMessage = eVar.obtainMessage(102);
        Bundle bundle = new Bundle();
        if (i9 != 0) {
            bundle.putInt("compability_search_result", i9);
            messageObtainMessage.setData(bundle);
        }
        eVar.sendMessage(messageObtainMessage);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intentU0;
        IAccountAccessor iAccountAccessor;
        long j2 = 0;
        k0 k0VarF = null;
        boolean z10 = true;
        boolean z11 = false;
        switch (this.f144a) {
            case 0:
                synchronized (((f) this.c).f147b) {
                    try {
                        a aVar = ((f) this.c).c;
                        if (aVar != null) {
                            aVar.c((b) this.f145b);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 1:
                synchronized (OTAApplication.f7926e) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ((Context) this.f145b).getSystemService("power")).newWakeLock(1, "ota:PushResultFeedbackRunnable");
                    wakeLockNewWakeLock.acquire(20000L);
                    try {
                        f0 f0VarW = com.oplus.ota.query.i.w((JSONObject) this.c, (Context) this.f145b);
                        if (f0VarW == null) {
                            l.g("PushResultFeedbackRunnable", "PushResultFeedbackRunnablebuildPushResultFeedbackRq request is null");
                            if (wakeLockNewWakeLock.isHeld()) {
                                wakeLockNewWakeLock.release();
                            }
                            return;
                        }
                        k0 k0VarF2 = Settings.Secure.getInt(((Context) this.f145b).getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarW)).f() : null;
                        if (k0VarF2 != null) {
                            int iB = k0VarF2.b();
                            l.c("PushResultFeedbackRunnable", "buildPushResultFeedbackRq response state is " + iB);
                            if (iB == 200) {
                                try {
                                    l.g("PushResultFeedbackRunnable", "push push feedback success!");
                                    ic.i.f9941f.m("push_result_feedback");
                                } catch (Exception unused) {
                                    l.c("PushResultFeedbackRunnable", "error occur while parsing push result response");
                                }
                            } else {
                                l.d("PushResultFeedbackRunnable", "buildPushResultFeedbackRq response return error.");
                            }
                            break;
                        } else {
                            l.d("PushResultFeedbackRunnable", "buildPushResultFeedbackRq HttpResponse responseBody is null");
                        }
                        if (k0VarF2 != null) {
                            k0VarF2.close();
                        }
                        if (wakeLockNewWakeLock.isHeld()) {
                            wakeLockNewWakeLock.release();
                        }
                        return;
                    } catch (Exception e3) {
                        l.d("PushResultFeedbackRunnable", "" + e3);
                    }
                }
                break;
            case 2:
                ((r) this.f145b).b((WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1) this.c);
                return;
            case 3:
                try {
                    ((b9.e) this.c).e((AreaConfig) this.f145b);
                    return;
                } catch (Throwable th2) {
                    v8.d.d(5, "ConfigService", "setConfig(async on net) failed", th2);
                    return;
                }
            case 4:
                ContentProviderClient contentProviderClient = (ContentProviderClient) this.f145b;
                cb.a aVar2 = (cb.a) this.c;
                aVar2.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    Bundle bundleCall = contentProviderClient.call("support", null, null);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (bundleCall == null) {
                        z10 = false;
                    }
                    a.a.o("DRS_SDK_COMM_CPClientPool", "evict ping: authority=com.oplus.framework.network.drs.sdk.track, alive=" + z10 + ", costMs=" + jCurrentTimeMillis2);
                    z11 = z10;
                } catch (Throwable th3) {
                    a.a.o("DRS_SDK_COMM_CPClientPool", "evict ping: authority=com.oplus.framework.network.drs.sdk.track, dead (" + th3.getMessage() + "), costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                if (z11) {
                    ((Set) aVar2.c).remove("com.oplus.framework.network.drs.sdk.track");
                    a.a.C("DRS_SDK_COMM_CPClientPool", "evict cancelled: ping ok, client retained for authority=com.oplus.framework.network.drs.sdk.track");
                    return;
                } else {
                    ((ConcurrentHashMap) aVar2.f2887b).remove("com.oplus.framework.network.drs.sdk.track", contentProviderClient);
                    a.a.T("DRS_SDK_COMM_CPClientPool", "evict confirmed: ping failed, removed from pool, close in 30000ms, authority=com.oplus.framework.network.drs.sdk.track");
                    ((Handler) aVar2.d).postDelayed(new k(this, 13), 30000L);
                    return;
                }
            case 5:
                com.google.android.material.textfield.b bVar = (com.google.android.material.textfield.b) this.c;
                ((EditText) this.f145b).removeTextChangedListener(((com.google.android.material.textfield.e) bVar.f5813b).f5818e);
                ((com.google.android.material.textfield.e) bVar.f5813b).e(true);
                return;
            case 6:
                boolean zIsPopupShowing = ((AutoCompleteTextView) this.f145b).isPopupShowing();
                com.google.android.material.textfield.h hVar = (com.google.android.material.textfield.h) this.c;
                ((m) hVar.f5826b).h(zIsPopupShowing);
                ((m) hVar.f5826b).f5837j = zIsPopupShowing;
                return;
            case 7:
                ((AutoCompleteTextView) this.f145b).removeTextChangedListener(((m) ((com.google.android.material.textfield.b) this.c).f5813b).f5832e);
                return;
            case 8:
                ((EditText) this.f145b).removeTextChangedListener(((q) ((com.google.android.material.textfield.b) this.c).f5813b).f5869e);
                return;
            case 9:
                String str = (String) this.f145b;
                try {
                    o9.e.w(str, (ArrayList) this.c);
                    return;
                } catch (Throwable th4) {
                    v8.d.k("DRS-Upload", "handleReconciliationDataDeletion failed (ignored), appId=" + str + ", err=" + th4);
                    return;
                }
            case 10:
                j jVar = (j) this.c;
                try {
                    ((Runnable) this.f145b).run();
                    return;
                } finally {
                    jVar.b();
                }
            case 11:
                try {
                    ((Boolean[]) this.f145b)[0] = ta.c.e(com.oplus.drs.rom.sdk.comm.d.f7698a).g((String) this.c);
                    break;
                } catch (Throwable unused2) {
                }
                com.oplus.drs.rom.sdk.comm.d.d.set(false);
                return;
            case 12:
                OTAService oTAService = (OTAService) this.c;
                ed.a.u(oTAService.f8096i);
                oTAService.f8106z = System.currentTimeMillis();
                oTAService.x.m((String) this.f145b, oTAService.J, new String[0]);
                return;
            case 13:
                sd.d dVar = (sd.d) this.f145b;
                if (dVar != null) {
                    dVar.a((String) this.c);
                    return;
                }
                return;
            case 14:
                ConnectivityJobService connectivityJobService = (ConnectivityJobService) this.c;
                int i9 = ConnectivityJobService.d;
                connectivityJobService.getClass();
                Intent intent = new Intent();
                if (ic.f.f9938f.c("clear_data_query_again", false)) {
                    intent.setAction("oplus.intent.action.OTA_CLEAR_DATA_QUERY_AGAIN");
                } else {
                    intent.setAction("oplus.intent.ota.CHECK_NEW_VERSION_UPDATE");
                    intent.putExtra("query_update_mode", "auto");
                }
                intent.setPackage(connectivityJobService.f8191b.getPackageName());
                connectivityJobService.f8191b.startService(intent);
                ConnectivityJobService connectivityJobService2 = (ConnectivityJobService) this.c;
                connectivityJobService2.getClass();
                Intent intent2 = new Intent("oplus.intent.action.OTA_CHECK_QUESTIONNAIRE_ENABLED");
                intent2.setPackage(connectivityJobService2.f8191b.getPackageName());
                connectivityJobService2.f8191b.startService(intent2);
                ConnectivityJobService connectivityJobService3 = (ConnectivityJobService) this.c;
                ConnectivityJobService connectivityJobService4 = (ConnectivityJobService) this.f145b;
                connectivityJobService3.getClass();
                String strI = ic.i.f9941f.i("install_result_feedback");
                if (!TextUtils.isEmpty(strI)) {
                    l.c("ConnectivityJobService", "Report install result now!");
                    Intent intent3 = new Intent("oplus.intent.action.OTA_REPORT_INSTALL_RESULT");
                    Bundle bundle = new Bundle();
                    bundle.putString(ClientDataEntity.COL_DATA, strI);
                    intent3.putExtras(bundle);
                    intent3.setPackage("com.oplus.ota");
                    connectivityJobService4.startService(intent3);
                }
                String strI2 = ic.i.f9941f.i("download_result_feedback");
                if (!TextUtils.isEmpty(strI2)) {
                    l.c("ConnectivityJobService", "Report report download result now!");
                    Intent intent4 = new Intent("oplus.intent.action.OTA_REPORT_DOWNLOAD_RESULT");
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(ClientDataEntity.COL_DATA, strI2);
                    intent4.putExtras(bundle2);
                    intent4.setPackage("com.oplus.ota");
                    connectivityJobService4.startService(intent4);
                }
                String strI3 = ic.i.f9941f.i("push_result_feedback");
                if (!TextUtils.isEmpty(strI3)) {
                    a8.d.z(connectivityJobService4, strI3);
                }
                ExecutorService executor = Executors.newCachedThreadPool();
                ConnectivityJobService context = connectivityJobService3.f8191b;
                kotlin.jvm.internal.j.g(context, "context");
                kotlin.jvm.internal.j.g(executor, "executor");
                String strI4 = ic.i.f9941f.i("opex_download_result_feedback");
                if (!TextUtils.isEmpty(strI4)) {
                    l.c("ConnectivityJobService", "Report report opex download result now!");
                    kotlin.jvm.internal.j.d(strI4);
                    executor.execute(new com.oplus.ota.query.c(new ArrayList(), 0, strI4, context));
                }
                ConnectivityJobService context2 = connectivityJobService3.f8191b;
                kotlin.jvm.internal.j.g(context2, "context");
                String strI5 = ic.i.f9941f.i("opex_mount_result_feedback");
                if (!TextUtils.isEmpty(strI5)) {
                    l.c("OpexPackageHelper", "Report report opex mount result now!");
                    kotlin.jvm.internal.j.d(strI5);
                    executor.execute(new ab.f(new ArrayList(), strI5, context2));
                }
                String strI6 = ic.i.f9941f.i("shelf_result_feedback");
                if (!TextUtils.isEmpty(strI6) && (intentU0 = n8.g.u0(connectivityJobService4, new Intent("oplus.intent.action.OTA_REPORT_SHELF_RESULT"))) != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(ClientDataEntity.COL_DATA, strI6);
                    intentU0.putExtras(bundle3);
                    intentU0.setPackage("com.oplus.ota");
                    intentU0.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
                    connectivityJobService4.startService(intentU0);
                }
                String strI7 = ic.i.f9941f.i("enterprise_update_check_result_feedback");
                if (!TextUtils.isEmpty(strI7)) {
                    executor.execute(new e(connectivityJobService4, 16, strI7, z11));
                }
                ConnectivityJobService connectivityJobService5 = (ConnectivityJobService) this.c;
                connectivityJobService5.getClass();
                int iE = ic.f.f9938f.e(-1, "update_state");
                if (iE == 1 || iE == 4 || iE == 5 || iE == 3 || iE == 7 || iE == 30) {
                    Intent intent5 = new Intent("oplus.intent.action.OTA_AUTO_DOWNLOAD");
                    intent5.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
                    connectivityJobService5.f8191b.startService(intent5);
                }
                ConnectivityJobService connectivityJobService6 = (ConnectivityJobService) this.c;
                ConnectivityJobService connectivityJobService7 = (ConnectivityJobService) this.f145b;
                connectivityJobService6.getClass();
                if (ic.f.f9938f.e(0, "compability_search_result") == -2) {
                    w.G(connectivityJobService7, 0L);
                }
                ConnectivityJobService connectivityJobService8 = (ConnectivityJobService) this.c;
                ConnectivityJobService connectivityJobService9 = (ConnectivityJobService) this.f145b;
                connectivityJobService8.getClass();
                int iE2 = ic.f.f9938f.e(-1, "update_state");
                if (iE2 >= 1 && iE2 <= 13) {
                    n8.g.g(connectivityJobService9);
                }
                ConnectivityJobService connectivityJobService10 = (ConnectivityJobService) this.c;
                connectivityJobService10.getClass();
                long jG = ic.g.f9939f.g("last_check_recruit_promote_time", 0L);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (!hd.b.f9630h || Math.abs(jCurrentTimeMillis3 - jG) < 86400000) {
                    l.c("ConnectivityJobService", "No need to checkRecruitPromote, for the time interval less than 24 hours. Or sShowAppointmentEntry feature is hide.");
                } else {
                    n8.g.o(connectivityJobService10.f8191b);
                }
                ConnectivityJobService connectivityJobService11 = (ConnectivityJobService) this.c;
                connectivityJobService11.getClass();
                boolean zC = ic.i.f9941f.c("report_log_to_eap", false);
                boolean zM = ec.g.m();
                l.c("ConnectivityJobService", "needUpdate:" + zC + "  support ab:" + zM);
                if (zM && zC) {
                    l.c("ConnectivityJobService", "update to dcs for update_log");
                    new Thread(new z(connectivityJobService11.f8191b)).start();
                }
                ConnectivityJobService connectivityJobService12 = (ConnectivityJobService) this.f145b;
                if (hg.c.F()) {
                    ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                    k kVar = new k(26);
                    kVar.f76b = connectivityJobService12;
                    executorServiceNewCachedThreadPool.execute(kVar);
                } else {
                    l.c("ConnectivityJobService", "The conditions for triggering Upgrade Card are not met.");
                }
                ConnectivityJobService connectivityJobService13 = (ConnectivityJobService) this.f145b;
                ExecutorService executorServiceNewCachedThreadPool2 = Executors.newCachedThreadPool();
                ab.f fVar = new ab.f(3);
                fVar.d = null;
                fVar.f212b = connectivityJobService13;
                fVar.c = "auto";
                executorServiceNewCachedThreadPool2.execute(fVar);
                ConnectivityJobService connectivityJobService14 = (ConnectivityJobService) this.c;
                connectivityJobService14.jobFinished(connectivityJobService14.f8190a, false);
                return;
            case 15:
                ArrayList arrayList = (ArrayList) this.f145b;
                try {
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    int size = arrayList.size();
                    String string = "";
                    try {
                        string = arrayList.subList(0, Math.min(3, size)).toString();
                        break;
                    } catch (Exception unused3) {
                    }
                    v8.d.j("DataReconciliationManager", "removeUploadedReconciliationData begin, count=" + size + ", sample=" + string);
                    s sVar = ((fa.e) this.c).f8897b;
                    sVar.getClass();
                    if (!arrayList.isEmpty()) {
                        s.w(new com.oplus.drs.core.db.service.a(6, sVar, arrayList));
                    }
                    long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis4;
                    if (jCurrentTimeMillis5 >= 0) {
                        j2 = jCurrentTimeMillis5;
                    }
                    v8.d.j("DataReconciliationManager", "removeUploadedReconciliationData done, count=" + size + ", costMs=" + j2 + " (see dao log for deleted rows)");
                    return;
                } catch (Exception e10) {
                    v8.d.d(5, "DataReconciliationManager", "Failed to remove uploaded reconciliation data", e10);
                    return;
                }
            case 16:
                PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) ((Context) this.f145b).getSystemService("power")).newWakeLock(1, "ota:ota_enterprise_check_feedback");
                wakeLockNewWakeLock2.acquire(20000L);
                try {
                    try {
                        f0 f0VarH = TextUtils.isEmpty((String) this.c) ? com.oplus.ota.query.i.h((Context) this.f145b) : com.oplus.ota.query.i.i(new JSONObject((String) this.c), (Context) this.f145b);
                        if (Settings.Secure.getInt(((Context) this.f145b).getContentResolver(), "user_setup_complete", 0) == 1) {
                            OkHttpClient okHttpClientD = OTAApplication.d();
                            synchronized (OTAApplication.f7926e) {
                                k0VarF = ((okhttp3.internal.connection.i) okHttpClientD.newCall(f0VarH)).f();
                                break;
                            }
                            m0 m0Var = k0VarF.f12211g;
                            int iB2 = k0VarF.b();
                            l.g("EnterpriseCheckResultFeedbackRunnable", "QueryOTAHttpTask response state is " + iB2);
                            if (iB2 == 200) {
                                l.g("EnterpriseCheckResultFeedbackRunnable", "check result feedback success!");
                                ic.i.f9941f.m("enterprise_update_check_result_feedback");
                                v6.a.L(m0Var);
                            } else {
                                l.d("EnterpriseCheckResultFeedbackRunnable", "response return error.");
                            }
                        } else {
                            l.g("EnterpriseCheckResultFeedbackRunnable", "No permission to access the network");
                            a(wakeLockNewWakeLock2, null);
                        }
                    } catch (IOException | JSONException e11) {
                        l.d("EnterpriseCheckResultFeedbackRunnable", "" + e11);
                    }
                    a(wakeLockNewWakeLock2, k0VarF);
                    return;
                } catch (Throwable th5) {
                    a(wakeLockNewWakeLock2, null);
                    throw th5;
                }
            case 17:
                b();
                return;
            case 18:
                p pVar = (p) this.c;
                n nVar = (n) ((g4.e) pVar.f9127f).f9100j.get((g4.a) pVar.c);
                if (nVar == null) {
                    return;
                }
                ConnectionResult connectionResult = (ConnectionResult) this.f145b;
                if (!connectionResult.k()) {
                    nVar.o(connectionResult, null);
                    return;
                }
                pVar.f9124a = true;
                com.google.android.gms.common.api.c cVar = (com.google.android.gms.common.api.c) pVar.f9125b;
                if (cVar.l()) {
                    if (!pVar.f9124a || (iAccountAccessor = (IAccountAccessor) pVar.d) == null) {
                        return;
                    }
                    cVar.c(iAccountAccessor, (Set) pVar.f9126e);
                    return;
                }
                try {
                    cVar.c(null, cVar.b());
                    return;
                } catch (SecurityException e12) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e12);
                    cVar.d("Failed to get service from broker.");
                    nVar.o(new ConnectionResult(10, null, null), null);
                    return;
                }
            case 19:
                c();
                return;
            case 20:
                e();
                return;
            case 21:
                f();
                return;
            case 22:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(OpenIDHelper.OUID);
                Context context3 = (Context) this.f145b;
                gh.c cVar2 = (gh.c) this.c;
                cVar2.j(context3, arrayList2, true);
                ((ConcurrentHashMap) cVar2.f376a).remove(OpenIDHelper.OUID);
                return;
            case 23:
                ((androidx.appcompat.widget.a) this.c).d((Context) this.f145b);
                return;
            case 24:
                Toast.makeText(((EntryActivity) this.c).I, (String) this.f145b, 0).show();
                return;
            case 25:
                g();
                return;
            case 26:
                ((kotlinx.coroutines.selects.f) this.f145b).c((kotlinx.coroutines.selects.a) this.c, kotlin.n.f10928a);
                return;
            case 27:
                i();
                return;
            case 28:
                j();
                return;
            default:
                v6.a.A((kotlin.coroutines.c) this.f145b).resumeWith(Result.m48constructorimpl(kotlin.d.a((Exception) this.c)));
                return;
        }
    }

    public /* synthetic */ e(int i9, Object obj, Object obj2) {
        this.f144a = i9;
        this.c = obj;
        this.f145b = obj2;
    }

    public /* synthetic */ e(Object obj, int i9, Object obj2, boolean z10) {
        this.f144a = i9;
        this.f145b = obj;
        this.c = obj2;
    }

    public e(Context context) {
        this.f144a = 16;
        this.f145b = context;
    }

    public e(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z10) {
        this.f144a = 28;
        this.c = swipeDismissBehavior;
        this.f145b = view;
    }
}
