package com.oplus.systemui.plugins.r8;

import android.os.Looper;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.ILaunchInterceptorV2;
import pantanal.app.bean.Configuration;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public final class Qk implements InitCallback {
    @Override // com.oplus.seedling.sdk.callback.InitCallback
    public final void onFailed(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Oh oh = Oh.b;
        ILog.DefaultImpls.e$default(oh, "SeedCardClient", "initCallback: onFailed,code = " + i + ",msg = " + errorMsg, false, null, false, 0, false, null, 252, null);
        pantanal.app.seedling.a.b().b = false;
        pantanal.app.seedling.a.b().a = false;
        ILog.DefaultImpls.i$default(oh, "SeedCardClient", "handleSDKInitFailed,to do", false, null, false, 0, false, null, 252, null);
        Iterator it = pantanal.app.seedling.a.f.iterator();
        while (it.hasNext()) {
            C0074bl c0074bl = (C0074bl) ((InterfaceC0046al) it.next());
            c0074bl.a.j = false;
            ILog.DefaultImpls.w$default(Oh.b, "SeedCardEngine", com.heytap.log.a.f(c0074bl.a.e, ",InitSuccessCallback onFailed,resetseedlingDefaultViewLoading to false. "), false, null, false, 0, false, null, 252, null);
        }
        pantanal.app.seedling.a.f.clear();
        pantanal.app.seedling.a.h = false;
    }

    @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
    public final void onPluginCheckUpdateResult(int i, int i2, int i3, long j) {
        Oh oh = Oh.b;
        StringBuilder sbN = com.heytap.log.a.n("initCallback: onPluginCheckUpdateResult,status = ", i, i2, ",newVersion=", ",oldVersion=");
        sbN.append(i3);
        sbN.append(",downloadSize=");
        sbN.append(j);
        ILog.DefaultImpls.i$default(oh, "SeedCardClient", sbN.toString(), false, null, false, 0, false, null, 252, null);
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // com.oplus.seedling.sdk.callback.InitCallback
    public final void onSuccess() {
        Map<Entrance, ILaunchInterceptorV2> launchInterceptorMap;
        List listS = H6.S(Oh.f, Oh.e);
        Oh oh = Oh.b;
        ILog.DefaultImpls.w$default(oh, "SeedCardClient", "initCallback: onSuccess,seedling plugin info = " + listS + " ", false, null, false, 0, false, null, 252, null);
        ISeedlingManager iSeedlingManagerGainSeedlingManager = SeedlingSdk.INSTANCE.gainSeedlingManager(pantanal.app.seedling.a.e.getEntranceType());
        if (iSeedlingManagerGainSeedlingManager == null) {
            ILog.DefaultImpls.e$default(oh, "SeedCardClient", "initCallback: onSuccess,seedlingManager is null,entrance = " + pantanal.app.seedling.a.e, false, null, false, 0, false, null, 252, null);
            return;
        }
        Configuration configuration = pantanal.app.seedling.a.i;
        ILaunchInterceptorV2 iLaunchInterceptorV2 = (configuration == null || (launchInterceptorMap = configuration.getLaunchInterceptorMap()) == null) ? null : launchInterceptorMap.get(pantanal.app.seedling.a.e);
        Configuration configuration2 = pantanal.app.seedling.a.i;
        boolean z = false;
        boolean enableV2Callback = configuration2 != null ? configuration2.getEnableV2Callback() : false;
        if (iLaunchInterceptorV2 != null) {
            ILog.DefaultImpls.i$default(oh, "SeedCardClient", "set interceptStartActivity from map.", false, null, false, 0, false, null, 252, null);
            iSeedlingManagerGainSeedlingManager.interceptStartActivity(new C0102cl(iLaunchInterceptorV2, enableV2Callback));
        } else {
            ILog.DefaultImpls.i$default(oh, "SeedCardClient", "set interceptStartActivity  go default.", false, null, false, 0, false, null, 252, null);
            iSeedlingManagerGainSeedlingManager.interceptStartActivity((S9) pantanal.app.seedling.a.k.getValue());
        }
        synchronized (pantanal.app.seedling.a.class) {
            try {
                AbstractC0212gk.a("panta:sdk:SeedlingCardClient.initCallback.onSuccess");
                ConcurrentHashMap concurrentHashMap = pantanal.app.seedling.a.g;
                concurrentHashMap.put(Integer.valueOf(pantanal.app.seedling.a.e.getEntranceType()), iSeedlingManagerGainSeedlingManager);
                if (pantanal.app.seedling.a.b) {
                    InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.utils.a.a;
                    if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                        z = true;
                    }
                }
                CopyOnWriteArrayList copyOnWriteArrayList = pantanal.app.seedling.a.f;
                ILog.DefaultImpls.w$default(oh, "SeedCardClient", "initCallback: onSuccess,save SeedlingManager = " + iSeedlingManagerGainSeedlingManager + " to cache,cache = " + concurrentHashMap + ",engineCallback size = " + copyOnWriteArrayList.size() + ",needSwitchThread = " + z, false, null, false, 0, false, null, 252, null);
                pantanal.app.seedling.a.h = true;
                if (z) {
                    com.pantanal.fundation.internal.utils.a.a(new com.oplus.systemui.livealert.seedling.origin.x(16, iSeedlingManagerGainSeedlingManager));
                } else {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((C0074bl) ((InterfaceC0046al) it.next())).a(iSeedlingManagerGainSeedlingManager);
                    }
                    pantanal.app.seedling.a.f.clear();
                    AbstractC0212gk.b();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
    public final void onPluginCheckUpdateResult(int i, int i2) {
        ILog.DefaultImpls.i$default(Oh.b, "SeedCardClient", AbstractC0517rj.g(i, i2, "initCallback: onPluginCheckUpdateResult,status = ", ",pluginType="), false, null, false, 0, false, null, 252, null);
        Rh rh = pantanal.app.seedling.a.a;
        if (rh != null) {
            rh.onPluginCheckUpdateResult(i, i2);
        }
    }
}
