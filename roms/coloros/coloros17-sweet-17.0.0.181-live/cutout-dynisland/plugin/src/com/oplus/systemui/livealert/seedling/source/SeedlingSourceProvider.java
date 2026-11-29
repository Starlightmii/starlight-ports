package com.oplus.systemui.livealert.seedling.source;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.pid.PidInfo;
import com.oplus.seedling.sdk.pid.PidObserver;
import com.oplus.systemui.livealert.seedling.origin.A;
import com.oplus.systemui.livealert.seedling.origin.C;
import com.oplus.systemui.livealert.seedling.origin.InterfaceC0022h;
import com.oplus.systemui.livealert.seedling.origin.m;
import com.oplus.systemui.livealert.seedling.origin.r;
import com.oplus.systemui.livealert.seedling.origin.w;
import com.oplus.systemui.livealert.seedling.origin.y;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.l;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0024a;
import com.oplus.systemui.plugins.r8.C0227h7;
import com.oplus.systemui.plugins.r8.C0451p8;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Rh;
import com.oplus.systemui.plugins.r8.Ul;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.lib.PackageNames;
import com.oplus.utrace.sdk.UTraceApp;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingSourceProvider implements com.oplus.systemui.plugins.livealert.lib.e, com.oplus.systemui.plugins.baseservice.c {
    public static final h Companion = new h();
    private static final String TAG = "SeedlingSourceProvider";
    private com.oplus.systemui.plugins.livealert.lib.d seedlingRepository;
    private com.oplus.systemui.plugins.livealert.lib.g seedlingViewBuilder;
    private PidInfo currentPidInfo = new PidInfo(null, null, null, 7, null);
    private PidInfo diedPidInfo = new PidInfo(null, null, null, 7, null);
    private final PidObserver pidObserver = new e(this);
    private final SourceType sourceType = SourceType.SOURCE_SEEDLING;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attach$lambda$9$lambda$8(SeedlingSourceProvider seedlingSourceProvider, Function1 function1, boolean z) {
        if (z) {
            seedlingSourceProvider.seedlingRepository = seedlingSourceProvider.getLiveAlertRepository();
            seedlingSourceProvider.seedlingViewBuilder = seedlingSourceProvider.getLiveAlertViewBuilder();
        }
        function1.invoke(Boolean.valueOf(z));
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyProcessDied$lambda$10(SeedlingSourceProvider seedlingSourceProvider, int i, String str) {
        Unit unit;
        HashSet<Integer> hashSet;
        if (seedlingSourceProvider.currentPidInfo.getUmsPidSet().contains(Integer.valueOf(i))) {
            seedlingSourceProvider.diedPidInfo.getUmsPidSet().add(Integer.valueOf(i));
        }
        if (str != null && (hashSet = seedlingSourceProvider.currentPidInfo.getHostPidMap().get(str)) != null && hashSet.contains(Integer.valueOf(i))) {
            if (seedlingSourceProvider.diedPidInfo.getHostPidMap().get(str) == null) {
                seedlingSourceProvider.diedPidInfo.getHostPidMap().put(str, new HashSet<>());
            }
            HashSet<Integer> hashSet2 = seedlingSourceProvider.diedPidInfo.getHostPidMap().get(str);
            if (hashSet2 != null) {
                hashSet2.add(Integer.valueOf(i));
            }
            HashSet<Integer> hashSet3 = seedlingSourceProvider.currentPidInfo.getHostPidMap().get(str);
            if (hashSet3 != null) {
                hashSet3.remove(Integer.valueOf(i));
            }
        }
        if ((!seedlingSourceProvider.diedPidInfo.getHostPidMap().isEmpty()) || (!seedlingSourceProvider.diedPidInfo.getUmsPidSet().isEmpty())) {
            o.t("Origin", TAG, "diedPidInfo host: " + seedlingSourceProvider.diedPidInfo.getHostPidMap() + ", ums: " + seedlingSourceProvider.diedPidInfo.getUmsPidSet());
            Object obj = C.k;
            pantanal.client.a aVarA = ((C) com.heytap.log.core.bean.b.o()).a();
            PidInfo pidInfo = seedlingSourceProvider.diedPidInfo;
            aVarA.getClass();
            Intrinsics.checkNotNullParameter(pidInfo, "pidInfo");
            Oh oh = Oh.b;
            ILog.DefaultImpls.i$default(oh, "PantanalClient", "sendKilledPid, pidInfo = " + pidInfo, false, null, false, 0, false, null, 252, null);
            ISeedlingManager iSeedlingManagerE = aVarA.e();
            if (iSeedlingManagerE != null) {
                iSeedlingManagerE.sendKilledPid(pidInfo);
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                ILog.DefaultImpls.i$default(oh, "PantanalClient", "sendKilledPid failed, cause seedlingmanger is null.", false, null, false, 0, false, null, 252, null);
            }
            seedlingSourceProvider.diedPidInfo.getHostPidMap().clear();
            seedlingSourceProvider.diedPidInfo.getUmsPidSet().clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pidObserver$lambda$7(SeedlingSourceProvider seedlingSourceProvider, PidInfo pidInfo) {
        Intrinsics.checkNotNullParameter(pidInfo, "pidInfo");
        Object obj = com.oplus.systemui.livealert.seedling.common.a.c;
        com.heytap.log.strategy.f.x().a().post(new com.oplus.systemui.livealert.classic.source.d(7, pidInfo, seedlingSourceProvider));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pidObserver$lambda$7$lambda$6(PidInfo pidInfo, SeedlingSourceProvider seedlingSourceProvider) {
        o.t("Origin", TAG, "PidObserver host: " + pidInfo.getHostPidMap() + ", ums: " + pidInfo.getUmsPidSet());
        seedlingSourceProvider.currentPidInfo = pidInfo;
        seedlingSourceProvider.diedPidInfo.getUmsPidSet().removeIf(new com.oplus.systemui.livealert.notification.source.e(3, new g(0, seedlingSourceProvider)));
        HashMap<String, HashSet<Integer>> hostPidMap = seedlingSourceProvider.diedPidInfo.getHostPidMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, HashSet<Integer>> entry : hostPidMap.entrySet()) {
            if (seedlingSourceProvider.currentPidInfo.getHostPidMap().get(entry.getKey()) == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, HashSet<Integer>> entry2 : seedlingSourceProvider.diedPidInfo.getHostPidMap().entrySet()) {
            entry2.getValue().removeIf(new com.oplus.systemui.livealert.notification.source.e(4, new z(2, seedlingSourceProvider, entry2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pidObserver$lambda$7$lambda$6$lambda$0(SeedlingSourceProvider seedlingSourceProvider, Integer num) {
        return !seedlingSourceProvider.currentPidInfo.getUmsPidSet().contains(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pidObserver$lambda$7$lambda$6$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pidObserver$lambda$7$lambda$6$lambda$5$lambda$3(SeedlingSourceProvider seedlingSourceProvider, Map.Entry entry, Integer num) {
        HashSet<Integer> hashSet = seedlingSourceProvider.currentPidInfo.getHostPidMap().get(entry.getKey());
        boolean z = false;
        if (hashSet != null && hashSet.contains(num)) {
            z = true;
        }
        return !z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pidObserver$lambda$7$lambda$6$lambda$5$lambda$4(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void attach(l context, Function1<? super Boolean, Unit> callback) {
        int i = 1;
        Intrinsics.checkNotNullParameter(context, "liveAlertContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.livealert.seedling.common.b.b;
        com.oplus.systemui.livealert.seedling.common.b bVarM = cVar.m();
        Intrinsics.checkNotNullParameter(context, "context");
        bVarM.a = context;
        Object obj = com.oplus.systemui.livealert.seedling.common.a.c;
        com.oplus.systemui.livealert.seedling.common.a aVarX = com.heytap.log.strategy.f.x();
        aVarX.getClass();
        Looper bgLooper = context.d;
        Intrinsics.checkNotNullParameter(bgLooper, "bgLooper");
        aVarX.b = bgLooper;
        l lVar = cVar.m().a;
        if (lVar != null) {
            Object obj2 = C.k;
            InterfaceC0022h interfaceC0022hO = com.heytap.log.core.bean.b.o();
            z callback2 = new z(i, this, callback);
            C c = (C) interfaceC0022hO;
            c.getClass();
            Context hostContext = lVar.a;
            Intrinsics.checkNotNullParameter(hostContext, "hostContext");
            Intrinsics.checkNotNullParameter(callback2, "callback");
            StringBuilder sb = new StringBuilder("initAsync, userId: ");
            int i2 = lVar.c;
            sb.append(i2);
            o.t("Base", "SeedlingSdkController", sb.toString());
            c.c = lVar.b;
            A a = c.g;
            if (a != null) {
                com.heytap.log.strategy.f.x().a().removeCallbacks(a);
                a.f = true;
                a.d.removeMessages(1);
                a.e = null;
            }
            A a2 = new A(hostContext, i2, c.e, new w(0, c, callback2));
            c.g = a2;
            com.heytap.log.strategy.f.x().a().post(a2);
            r rVarN = r.f.n();
            if (rVarN.a) {
                return;
            }
            o.d("Base", "SeedlingConfigHelper", "init", null, 8);
            rVarN.a = true;
            Handler handlerA = com.heytap.log.strategy.f.x().a();
            rVarN.b = handlerA;
            handlerA.post(new m(rVarN, i));
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void create() {
        Object obj = C.k;
        C c = (C) com.heytap.log.core.bean.b.o();
        c.getClass();
        o.t("Base", "SeedlingSdkController", "create " + c);
        c.j = true;
        ((C) com.heytap.log.core.bean.b.o()).c(new i(this));
        ((com.oplus.systemui.plugins.baseservice.f) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.f.class)).a(this);
    }

    /* JADX WARN: Type inference failed for: r11v27, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void destroy() {
        Object objA;
        com.oplus.systemui.plugins.baseservice.f fVar = (com.oplus.systemui.plugins.baseservice.f) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.f.class);
        synchronized (fVar) {
            Intrinsics.checkNotNullParameter(this, "module");
            fVar.a.remove(SeedlingSourceProvider.class.getName());
        }
        Object obj = C.k;
        C c = (C) com.heytap.log.core.bean.b.o();
        c.getClass();
        o.t("Base", "SeedlingSdkController", "destroy " + c);
        c.d();
        c.j = false;
        pantanal.client.a aVar = c.i;
        if (aVar != null) {
            aVar.c();
        }
        pantanal.client.a aVar2 = c.i;
        if (aVar2 != null) {
            ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "quit() begin entrance = " + aVar2.d.getEntrance(), false, null, false, 0, false, null, 252, null);
            UTraceApp.uninit();
            C0730z8 c0730z8 = com.pantanal.server.content.sdk.a.c;
            c0730z8.j();
            try {
                Ze.e("StaticSdk", "call release resource");
                AbstractC0594uc.y(com.pantanal.server.content.sdk.a.h);
                if (Intrinsics.areEqual(c0730z8.h().getPackageName(), PackageNames.LAUNCHER)) {
                    AbstractC0594uc.y(com.pantanal.server.content.sdk.a.j);
                }
                com.pantanal.server.content.dot.a aVar3 = (com.pantanal.server.content.dot.a) com.pantanal.server.content.dot.a.c.getValue();
                aVar3.getClass();
                Ze.e("StatisticsManager", "call removeReportStatistics..");
                AbstractC0594uc.y(aVar3.a);
                AbstractC0594uc.x(Ze.a);
                com.pantanal.server.content.upkmanage.protocol.a aVarA = com.pantanal.server.content.upkmanage.protocol.a.d.a();
                AbstractC0594uc.y(aVarA.c);
                AbstractC0594uc.x(aVarA.b);
                com.pantanal.server.content.exception.b.c.getClass();
                AbstractC0594uc.y(com.pantanal.server.content.exception.b.d);
                ((C0024a) com.pantanal.server.content.exception.b.e.getValue()).getClass();
                com.pantanal.server.content.decision.cardsupport.shelf.b.c.getClass();
                AbstractC0594uc.y(com.pantanal.server.content.decision.cardsupport.shelf.b.e);
                ((Ul) com.pantanal.server.content.decision.cardsupport.shelf.b.f.getValue()).getClass();
                AbstractC0594uc.y(Ul.b);
                AbstractC0594uc.y(com.pantanal.server.content.decision.a.e);
                com.pantanal.server.content.decision.a.c.getClass();
                C0451p8 c0451p8C = com.pantanal.server.content.decision.a.c();
                c0451p8C.getClass();
                AbstractC0594uc.y(C0451p8.d);
                AbstractC0594uc.x(c0451p8C.a);
                AbstractC0594uc.x(com.pantanal.server.content.decision.a.d);
                AbstractC0594uc.y(com.pantanal.server.content.decision.b.c);
                AbstractC0594uc.x(com.pantanal.server.content.decision.b.b);
                com.pantanal.server.content.decision.b bVar = com.pantanal.server.content.decision.b.a;
                com.pantanal.server.content.decision.c cVarF = com.pantanal.server.content.decision.b.f();
                cVarF.getClass();
                AbstractC0594uc.y(com.pantanal.server.content.decision.c.e);
                AbstractC0594uc.x(cVarF.a);
                AbstractC0594uc.y(C0227h7.e.d);
                AbstractC0594uc.x(com.pantanal.server.content.sdk.a.e);
                AbstractC0594uc.x(com.pantanal.server.content.utils.c.a());
                objA = Unit.a;
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Ze.e("StaticSdk", Intrinsics.stringPlus("release resource error:", thA.getMessage()));
            }
            Rh rh = pantanal.app.seedling.a.a;
            SeedlingSdk.INSTANCE.quit();
            com.pantanal.fundation.internal.thread.a.a((kotlinx.coroutines.f) com.pantanal.fundation.internal.thread.a.a.getValue());
            com.pantanal.fundation.internal.thread.a.a((kotlinx.coroutines.f) com.pantanal.fundation.internal.thread.a.c.getValue());
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void detach() {
        int i = 0;
        Object obj = C.k;
        ((C) com.heytap.log.core.bean.b.o()).d();
        r rVarN = r.f.n();
        if (rVarN.a) {
            rVarN.a = false;
            Handler handler = rVarN.b;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                handler = null;
            }
            handler.post(new m(rVarN, i));
            o.d("Base", "SeedlingConfigHelper", "release", null, 8);
        }
    }

    @Override // com.oplus.systemui.plugins.baseservice.c
    public void dump(PrintWriter pw, String[] args) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        Intrinsics.checkNotNullParameter(args, "args");
        Object obj = C.k;
        C c = (C) com.heytap.log.core.bean.b.o();
        c.getClass();
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("SeedlingSdkController state:");
        com.heytap.log.a.v("\tis alive: ", c.j, pw);
        com.heytap.log.a.v("\tpre Init: ", c.d, pw);
        com.heytap.log.a.t("\tretry time: ", c.b, pw);
        pantanal.client.a aVar = c.i;
        if (aVar != null) {
            pw.println("\tpantanal client: " + aVar + " " + aVar.g.get());
        }
        A a = c.g;
        if (a != null) {
            pw.println("\tsupport fluid: " + a.g + " " + a.f);
        }
        y yVar = c.h;
        if (yVar != null) {
            pw.println("\tinit state: " + yVar.c + " " + yVar.b + " " + yVar.d);
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public com.oplus.systemui.plugins.livealert.lib.d getLiveAlertRepository() {
        com.oplus.systemui.plugins.livealert.lib.d dVar = this.seedlingRepository;
        return dVar == null ? new c() : dVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public com.oplus.systemui.plugins.livealert.lib.g getLiveAlertViewBuilder() {
        com.oplus.systemui.plugins.livealert.lib.g gVar = this.seedlingViewBuilder;
        return gVar == null ? new j() : gVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public SourceType getSourceType() {
        return this.sourceType;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void notifyConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Object obj = C.k;
        ((C) com.heytap.log.core.bean.b.o()).a().getClass();
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        SeedlingSdk.INSTANCE.notifyConfigurationChanged(newConfig);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void notifyProcessDied(int i, int i2, String str) {
        Object obj = com.oplus.systemui.livealert.seedling.common.a.c;
        com.heytap.log.strategy.f.x().a().post(new f(this, i, str));
    }
}
