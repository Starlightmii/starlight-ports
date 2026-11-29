package com.oplus.systemui.plugins.seedling.plugin;

import android.app.Service;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.OplusPluginDependency;
import com.android.systemui.plugins.annotations.Requirements;
import com.android.systemui.plugins.annotations.Requires;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.plugins.statusbar.SysUiStateController;
import com.android.systemui.plugins.statusbar.TaskStackChangeController;
import com.heytap.log.collect.auto.d;
import com.heytap.log.strategy.f;
import com.oplus.dispatch.OCDHandler;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.OsenseConfig;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.baseservice.common.b;
import com.oplus.systemui.plugins.common.track.k;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Mi;
import com.oplus.systemui.plugins.seedling.aod.c;
import com.oplus.systemui.plugins.seedling.capsule.i;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainerRoot;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.FakePluginFrame;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import com.oplus.systemui.plugins.seedling.card.data.repo.e;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s;
import com.oplus.systemui.plugins.seedling.common.transition.r;
import com.oplus.systemui.plugins.seedling.data.config.g;
import com.oplus.systemui.plugins.seedling.data.config.n;
import com.oplus.systemui.plugins.seedling.data.interactor.p;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.A;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.D;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.EventResult;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.y;
import com.oplus.systemui.plugins.seedling.notification.j;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase;
import com.oplus.systemui.plugins.seedling.plugin.process.RequestHandler;
import com.oplus.systemui.plugins.seedling.plugin.process.StateChangeHandler;
import com.oplus.systemui.plugins.seedling.state.l;
import com.oplus.systemui.plugins.seedling.state.m;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.systemui.plugins.seedling.state.u;
import com.oplus.util.OplusPlatformLevelUtils;
import com.oplus.util.OplusTypeCastingHelper;
import com.oplus.wrapper.os.SystemProperties;
import com.oplus.wrapper.os.UserHandle;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oplus.content.res.OplusExtraConfiguration;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
@Requirements({@Requires(target = SeedlingPlugin.class, version = 1), @Requires(target = SysUiStateController.class, version = 1), @Requires(target = SysUiStateController.ISysUiStateListener.class, version = 1), @Requires(target = TaskStackChangeController.class, version = 1), @Requires(target = TaskStackChangeController.ITaskChangedListener.class, version = 1)})
public final class SeedlingPluginService extends Service implements SeedlingPlugin {
    public static final Companion Companion = new Companion(null);
    private static final String PROXY_CLASS_TEMPLATE_FACTORY = "TemplateFactory";
    private static final String TAG = "SeedlingPluginService";
    private c aodViewModel;
    private Handler backgroundHandler;
    private b lifecycleOwnerImpl;
    private Context pluginContext;
    private PluginDependencyManager pluginDependencyManager;
    private HandlerBase requestHandler;
    private HandlerBase stateChangeHandler;
    private Context systemUIContext;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SeedlingPluginService() {
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        this.backgroundHandler = com.heytap.log.core.bean.b.q().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initServiceConfig() {
        m mVarC = m.f.C();
        EventConfig eventConfig = new EventConfig(mVarC.d);
        Bundle bundle = new Bundle();
        bundle.putInt("psiMemControlLevel", 3);
        bundle.putBoolean("firstNotifyFlag", true);
        eventConfig.addOsenseConfig(new OsenseConfig(111, bundle));
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("firstNotifyFlag", true);
        eventConfig.addOsenseConfig(new OsenseConfig(EntranceTypeKt.ENTRANCE_HOST_ID_CALENDAR, bundle2));
        int iRegisterEventCallback = mVarC.c.registerEventCallback(mVarC.e, eventConfig);
        Set eventSet = eventConfig.getEventSet();
        Intrinsics.checkNotNullExpressionValue(eventSet, "getEventSet(...)");
        String string = Arrays.toString(eventSet.toArray(new Integer[0]));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        o.t("Origin", "OSenseManager", "resgisterEventCallback ret: " + iRegisterEventCallback + " eventConfig: " + eventConfig + " mEventSet: " + string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(Context context) {
        com.oplus.systemui.plugins.common.util.m mVarS = com.oplus.systemui.plugins.common.util.m.e.s(context);
        o.t("CapsuleCard", "SystemBroadcastReceiver", "registerReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        intentFilter.setPriority(1000);
        mVarS.a.registerReceiver(mVarS.c, intentFilter, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDestroy$lambda$6(SeedlingPluginService seedlingPluginService) {
        Context context = seedlingPluginService.systemUIContext;
        if (context != null) {
            com.oplus.systemui.plugins.common.util.m mVarS = com.oplus.systemui.plugins.common.util.m.e.s(context);
            mVarS.a.unregisterReceiver(mVarS.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDestroy$lambda$8(SeedlingPluginService seedlingPluginService) {
        seedlingPluginService.backgroundHandler.post(new a(seedlingPluginService, 0));
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDestroy$lambda$8$lambda$7(SeedlingPluginService seedlingPluginService) {
        seedlingPluginService.resetServiceConfig();
        o.t("Base", TAG, "BackgroundThread quit " + seedlingPluginService.hashCode());
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        com.heytap.log.core.bean.b.q().quit();
    }

    private final void resetServiceConfig() {
        m mVarC = m.f.C();
        l lVar = mVarC.e;
        if (lVar != null) {
            o.t("Origin", "OSenseManager", "unregisterEventCallback ret: " + mVarC.c.unregisterEventCallback(lVar));
            mVarC.e = null;
        }
        m.l.removeCallbacks(m.m);
    }

    public void addChangeListener(SeedlingPlugin.ChangeListener changeListener) {
        Intrinsics.checkNotNullParameter(changeListener, "changeListener");
        ChangeListenerManager.Companion.getInstance().addCallback(changeListener);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public void bindStub(SeedlingPlugin.IStub iStub) {
        HandlerBase handlerBase = this.requestHandler;
        if (handlerBase != null) {
            handlerBase.bindStub(iStub);
        }
        HandlerBase handlerBase2 = this.stateChangeHandler;
        if (handlerBase2 != null) {
            handlerBase2.bindStub(iStub);
        }
        CallHandler.Companion.getInstance().bindStub(iStub);
        Context context = this.pluginContext;
        if (context != null) {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVarQ = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(context);
            oVarQ.f = iStub;
            oVarQ.d.k = iStub;
            c cVarT = c.g.t(context);
            this.aodViewModel = cVarT;
            cVarT.d = iStub;
            o.t("Aod", "AodViewModel", "initAodViewModel, pluginStub:" + iStub);
            i.e.u(context).b = iStub;
            com.oplus.systemui.plugins.seedling.capsule.l lVar = (com.oplus.systemui.plugins.seedling.capsule.l) com.oplus.systemui.plugins.seedling.capsule.l.e.getValue();
            if (!lVar.b.isEmpty()) {
                com.oplus.systemui.plugins.seedling.capsule.l.a(lVar);
            }
            r.j.t().b = iStub;
            j jVarY = j.w.y(context);
            jVarY.c = iStub;
            if (iStub != null) {
                iStub.addChangeListener(jVarY);
            }
            com.oplus.systemui.plugins.seedling.notification.c.g.w(context).e = iStub;
        }
        b bVar = this.lifecycleOwnerImpl;
        if (bVar != null) {
            synchronized (bVar.b) {
                try {
                    bVar.c = 2;
                    Iterator it = L6.r0(bVar.b).iterator();
                    while (it.hasNext()) {
                        ((PluginDependencyManager) it.next()).onBindStub(bVar);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public Bundle call(Bundle request) {
        Intrinsics.checkNotNullParameter(request, "request");
        HandlerBase handlerBase = this.requestHandler;
        Object objProcess = handlerBase != null ? handlerBase.process(request) : null;
        return objProcess != null ? (Bundle) objProcess : HandlerBase.Companion.invalidStateResponse();
    }

    /* JADX WARN: Type inference failed for: r10v72, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Iterable, java.lang.Object] */
    public void dump(PrintWriter pw, String[] args) {
        List listR0;
        int size;
        Intrinsics.checkNotNullParameter(pw, "pw");
        Intrinsics.checkNotNullParameter(args, "args");
        Context context = this.pluginContext;
        if (context != null) {
            dump(pw);
            Object obj = n.h;
            n nVarZ = f.z();
            nVarZ.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("WhiteListDataManager  state: ");
            pw.println("\thas registered: " + nVarZ.c);
            g gVar = (g) nVarZ.g();
            pw.println("\tversion: " + new Pair(Long.valueOf(((Number) gVar.g.getValue()).longValue()), Long.valueOf(gVar.f)));
            pw.println("\twhite map: " + nVarZ.e);
            com.oplus.systemui.plugins.seedling.state.c cVarZ = com.oplus.systemui.plugins.seedling.state.c.g.z();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("AppFrontManager state: ");
            synchronized (cVarZ) {
                pw.println("\tfront app package : " + cVarZ.c);
                pw.println("\tfront taskInfo : " + cVarZ.e);
                Unit unit = Unit.a;
            }
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVarQ = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(context);
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("CardRootViewModel  state: ");
            pw.println("\tcard list: " + oVarQ.g);
            pw.println("\tinstant list: " + oVarQ.h);
            com.heytap.log.a.v("\tneedStroke: ", oVarQ.m, pw);
            com.heytap.log.a.v("\tisNotificationShow: ", oVarQ.p, pw);
            com.heytap.log.a.v("\tforceCardPending: ", oVarQ.i, pw);
            boolean z = oVarQ.j;
            boolean z2 = oVarQ.k;
            boolean z3 = oVarQ.y;
            StringBuilder sbN = AbstractC0517rj.n("\tisPendingCard:", z, ",isPendingInstant:", z2, ",dataPendingUntilStable:");
            sbN.append(z3);
            pw.println(sbN.toString());
            e eVar = oVarQ.b;
            eVar.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("CardsRepository  state: ");
            com.heytap.log.a.t("\tcard info list size: ", eVar.c.size(), pw);
            com.heytap.log.a.t("\tinstant list size: ", eVar.d.size(), pw);
            h hVar = oVarQ.c;
            hVar.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("CardContainerViewModel  state: " + hVar.g);
            pw.println("\tcard container state: " + hVar.f.a);
            pw.print("\tmodel list:");
            Iterator it = hVar.e.iterator();
            while (it.hasNext()) {
                pw.print(" " + ((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).a);
            }
            pw.println("\t");
            d dVar = hVar.i;
            dVar.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            Intrinsics.checkNotNullParameter("CardContainerViewModel", "tag");
            pw.println("CardContainerViewModel-TimerTaskSet  state: ");
            pw.println("\ttaskSet: " + ((ConcurrentHashMap) dVar.c));
            s sVar = oVarQ.d;
            sVar.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("InstantViewModel  state: ");
            pw.println("\tmodel list: " + sVar.d);
            pw.println("\tui state: " + sVar.e);
            pw.println("\tcur card model: " + sVar.f);
            pw.println("\tis small model: " + sVar.g + " is immersive: " + s.j());
            com.heytap.log.a.v("\tinstant need stroke: ", sVar.i, pw);
            d dVar2 = sVar.c;
            dVar2.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            Intrinsics.checkNotNullParameter("InstantViewModel", "parentTag");
            pw.println("InstantViewModel-TimeManager  state: ");
            pw.println("\tregistered map: " + ((LinkedHashMap) dVar2.c));
            pw.println("\tobserve map: " + ((LinkedHashMap) dVar2.d));
            com.oplus.systemui.plugins.seedling.card.window.i iVar = (com.oplus.systemui.plugins.seedling.card.window.i) oVarQ.e.getValue();
            iVar.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("SeedlingCardWindowController  state: ");
            com.heytap.log.a.v("\tis attached: ", iVar.f, pw);
            pw.println("\troot view: " + iVar.g);
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = iVar.g;
            if (eVar2 != null) {
                Intrinsics.checkNotNullParameter(pw, "pw");
                pw.println("CardContainerRoot  state: ");
                com.heytap.log.a.t("\torientation: ", eVar2.e, pw);
                pw.println("\tcardContainer: " + eVar2.c);
                pw.println("\tinstantContainer: " + eVar2.d);
                CardContainer cardContainer = eVar2.c;
                if (cardContainer != null) {
                    cardContainer.h(pw);
                }
                InstantContainer instantContainer = eVar2.d;
                if (instantContainer != null) {
                    Intrinsics.checkNotNullParameter(pw, "pw");
                    pw.println("InstantContainer  state: ");
                    pw.println("\tvisible: " + instantContainer.getVisibility());
                    pw.println("\talpha: " + instantContainer.getAlpha());
                    int width = instantContainer.getWidth();
                    int height = instantContainer.getHeight();
                    int i = instantContainer.d;
                    StringBuilder sbN2 = com.heytap.log.a.n("\twidth: ", width, height, ", height: ", " maxHeight=");
                    sbN2.append(i);
                    pw.println(sbN2.toString());
                    pw.println("\tview: " + instantContainer.g + ", oldView: " + instantContainer.f);
                    pw.println("\tuiState: " + instantContainer.n + ", olduistate:" + instantContainer.m);
                    StringBuilder sb = new StringBuilder("\tholeRect: ");
                    sb.append(instantContainer.b);
                    pw.println(sb.toString());
                    com.heytap.log.a.v("\tisBlockedUpdate: ", instantContainer.h, pw);
                    com.heytap.log.a.v("\tisBlockedAnimation: ", instantContainer.i, pw);
                    instantContainer.w.a(pw);
                }
            }
            com.oplus.systemui.plugins.seedling.card.window.d dVar3 = iVar.l;
            if (dVar3 != null) {
                Intrinsics.checkNotNullParameter(pw, "pw");
                pw.println("CardContainerViewController  state: ");
                pw.println("\tisAnimationRequesting  " + dVar3.t);
                pw.println("\tcardContainer  " + dVar3.s);
            }
            com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
            if (fVar != null) {
                Intrinsics.checkNotNullParameter(pw, "pw");
                pw.println("InstantContainerViewController  state: ");
                pw.println("\tisAnimationRequesting  " + fVar.s);
                pw.println("\tinstantContainer  " + fVar.r);
            }
            q qVarD = q.i.D();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("SysUiStateHelper  state: ");
            pw.println("\tspecial state: " + qVarD.b);
            pw.println("\tsys ui state: " + qVarD.c);
            pw.println("\tsys ui listeners: " + qVarD.e);
            pw.println("\tstatus bar listeners: " + qVarD.f);
            com.heytap.log.a.v("\tkeyguard compatible: ", qVarD.a, pw);
            Object obj2 = com.oplus.systemui.plugins.seedling.state.h.j;
            com.oplus.systemui.plugins.seedling.state.h hVarP = com.heytap.log.core.bean.b.p();
            hVarP.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("LoadSourceWithContext  state: ");
            pw.print("\tdeep brick white list:");
            String[] strArr = hVarP.a;
            if (strArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deepBrickWhiteList");
                strArr = null;
            }
            for (String str : strArr) {
                pw.print(" " + str);
            }
            pw.print("\n\tfront black list:");
            String[] strArr2 = hVarP.b;
            if (strArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frontBlackList");
                strArr2 = null;
            }
            for (String str2 : strArr2) {
                pw.print(" " + str2);
            }
            pw.print("\n\tmedia immersive Default:");
            String[] strArr3 = hVarP.i;
            if (strArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("immersiveDefaultAppList");
                strArr3 = null;
            }
            for (String str3 : strArr3) {
                pw.print(" " + str3);
            }
            pw.println("\t");
            i iVarU = i.e.u(context);
            Intrinsics.checkNotNullParameter(pw, "pw");
            com.oplus.systemui.plugins.seedling.capsule.n nVar = iVarU.c;
            if (nVar != null) {
                nVar.k(pw);
            }
            com.oplus.systemui.plugins.seedling.capsule.o oVar = iVarU.d;
            if (oVar != null) {
                oVar.k(pw);
            }
            z.O.w(context).l(pw);
            C.H.x(context).l(pw);
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("SeedlingStateMachine state:");
            pw.println("\tRecentEventName " + com.oplus.systemui.plugins.seedling.statemachine.i.d);
            pw.println("\tRecentEventData " + com.oplus.systemui.plugins.seedling.statemachine.i.e);
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = qVar2.a;
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("SeedlingContext state:");
            pw.println("\tcurrentScene: " + bVar.j + ", animatorStatus: " + bVar.n + ", manualExpand: " + bVar.h);
            C0822a c0822a = bVar.g;
            pw.println("\tinterruptEvent: " + (c0822a != null ? c0822a.d : null) + ", canSceneInterruptByUser: " + bVar.l);
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("StateMachine state:");
            pw.println("\tisStable: " + qVar2.h.get() + ", current state: " + qVar2.f().i);
            C0822a c0822a2 = (C0822a) qVar2.g.get();
            String str4 = c0822a2 != null ? c0822a2.d : null;
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.n nVar2 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.n) qVar2.e.get();
            D d = nVar2 != null ? nVar2.c : null;
            pw.println("\tcurrent event: " + str4 + ", current transition: " + (d != null ? d.e : null));
            B b = com.oplus.systemui.plugins.seedling.statemachine.i.b;
            b.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("StateMachineHandler state:");
            com.oplus.systemui.plugins.seedling.engine.queueengine.e eVar3 = b.d;
            synchronized (eVar3) {
                size = eVar3.c.size() + eVar3.d.size();
            }
            com.heytap.log.a.t("\tqueue size: ", size, pw);
            com.oplus.systemui.plugins.seedling.engine.utils.d dVar4 = b.f;
            Integer numValueOf = dVar4 != null ? Integer.valueOf(dVar4.e()) : null;
            com.oplus.systemui.plugins.seedling.engine.utils.d dVar5 = b.g;
            pw.println("\tstart listener size: " + numValueOf + ", finish listener size: " + (dVar5 != null ? Integer.valueOf(dVar5.e()) : null));
            com.oplus.systemui.plugins.seedling.engine.utils.d dVar6 = b.h;
            pw.println("\tempty listener size: " + (dVar6 != null ? Integer.valueOf(dVar6.e()) : null) + ", not empty listener size: null");
            c cVarT = c.g.t(context);
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("AodViewModel  state: ");
            pw.println("\taodPlugin: " + cVarT.c);
            pw.println("\tpluginStub: " + cVarT.d);
            pw.println("\tinfoList: " + cVarT.f);
            com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
            mVar.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("LiveAlertInteractorImpl:");
            for (Map.Entry entry : mVar.f.entrySet()) {
                pw.println(String.valueOf(entry.getKey()));
                for (com.oplus.systemui.plugins.seedling.data.interactor.n nVar3 : (Iterable) entry.getValue()) {
                    pw.println(nVar3.toString());
                    List listJ = nVar3.a.j();
                    if (listJ != null) {
                        Iterator it2 = listJ.iterator();
                        while (it2.hasNext()) {
                            ((com.oplus.systemui.plugins.livealert.lib.h) it2.next()).c(pw);
                        }
                    }
                }
            }
            j jVarY = j.w.y(context);
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("NotificationController  state: ");
            pw.println("\tonKeyguard: " + jVarY.l);
            pw.println("\tnotificationinfoList: " + jVarY.d);
            com.oplus.systemui.plugins.seedling.notification.rule.d dVar7 = (com.oplus.systemui.plugins.seedling.notification.rule.d) com.oplus.systemui.plugins.seedling.notification.rule.d.c.getValue();
            dVar7.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("NotificationLARuleManager  state: ");
            com.oplus.systemui.plugins.seedling.notification.rule.b bVar2 = dVar7.a;
            bVar2.getClass();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("NotificationLAConfigRepository  state: ");
            pw.println("  _configsFlow: " + bVar2.a.getValue());
            pw.println("  _stylesForPromoteRule: " + bVar2.c.getValue());
            pw.println("  _ignorePromotedPermissions: " + bVar2.e.getValue());
            m.f.C();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("OSenseManager  state: ");
            com.heytap.log.a.v("\tisSenseState: ", m.h, pw);
            com.heytap.log.a.v("\tisHighThermal: ", m.i, pw);
            com.heytap.log.a.v("\tisMEMHighPressure: ", m.j, pw);
            pw.println("\tisCpuPressure: " + m.k);
            com.heytap.log.a.v("\tisInHighPressure: ", m.h(), pw);
            k kVarR = k.g.r();
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("TrackManager  state: ");
            pw.println("\tseedlingInfoMap: " + kVarR.b.size());
            pw.println("\tcostTimeInfoMap: " + kVarR.c.size());
        }
        com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
        if (lVar != null) {
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("SettingsSwitchManager  state: ");
            com.heytap.log.a.t("\tfluid card expansion settings: ", lVar.e, pw);
        }
        Object objR = f.r(com.oplus.systemui.plugins.baseservice.f.class);
        com.oplus.systemui.plugins.baseservice.f fVar2 = objR instanceof com.oplus.systemui.plugins.baseservice.f ? (com.oplus.systemui.plugins.baseservice.f) objR : null;
        if (fVar2 != null) {
            synchronized (fVar2) {
                listR0 = L6.r0(fVar2.a.values());
            }
            if (listR0 != null) {
                Iterator it3 = listR0.iterator();
                while (it3.hasNext()) {
                    ((com.oplus.systemui.plugins.baseservice.c) it3.next()).dump(pw, args);
                }
            }
        }
    }

    public Object getProxy(String clzName) {
        Intrinsics.checkNotNullParameter(clzName, "clzName");
        return Intrinsics.areEqual(clzName, PROXY_CLASS_TEMPLATE_FACTORY) ? PluginProxyManager.Companion.getInstance().getProxy(clzName) : super.getProxy(clzName);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146  */
    /* JADX WARN: Code duplicated, block: B:70:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0144 A[SYNTHETIC] */
    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfiguration) {
        Locale locale;
        int size;
        com.oplus.systemui.plugins.baseservice.a aVar;
        OplusExtraConfiguration oplusExtraConfiguration;
        Intrinsics.checkNotNullParameter(newConfiguration, "newConfig");
        o.t("Base", TAG, "onConfigurationChanged: " + newConfiguration);
        if (this.systemUIContext != null) {
            com.oplus.systemui.plugins.seedling.data.interactor.q qVarV = com.oplus.systemui.plugins.seedling.data.interactor.q.c.v();
            Intrinsics.checkNotNullParameter(newConfiguration, "newConfig");
            Iterator it = qVarV.a.entrySet().iterator();
            while (it.hasNext()) {
                ((com.oplus.systemui.plugins.livealert.lib.e) ((Pair) ((Map.Entry) it.next()).getValue()).c()).notifyConfigurationChanged(newConfiguration);
            }
            com.oplus.systemui.plugins.baseservice.b bVar = (com.oplus.systemui.plugins.baseservice.b) f.r(com.oplus.systemui.plugins.baseservice.b.class);
            bVar.getClass();
            Intrinsics.checkNotNullParameter(newConfiguration, "newConfiguration");
            ArrayList arrayList = bVar.a;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size2 = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList2.get(i2);
                i2++;
                com.oplus.systemui.plugins.baseservice.a aVar2 = (com.oplus.systemui.plugins.baseservice.a) obj;
                if (arrayList.contains(aVar2)) {
                    aVar2.a(newConfiguration);
                }
            }
            float f = newConfiguration.fontScale;
            int i3 = newConfiguration.densityDpi;
            boolean z = (newConfiguration.uiMode & 48) != bVar.d;
            if (i3 != bVar.b || f != bVar.c || (bVar.e && z)) {
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    com.oplus.systemui.plugins.baseservice.a aVar3 = (com.oplus.systemui.plugins.baseservice.a) obj2;
                    if (arrayList.contains(aVar3)) {
                        aVar3.c();
                    }
                }
                bVar.b = i3;
                bVar.c = f;
            }
            OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, newConfiguration);
            int i5 = (oplusBaseConfiguration == null || (oplusExtraConfiguration = oplusBaseConfiguration.getOplusExtraConfiguration()) == null) ? -1 : oplusExtraConfiguration.mFlipFont;
            int i6 = bVar.f;
            if (i5 != i6) {
                o.t("Base", "ConfigurationControllerImpl", AbstractC0517rj.g(i5, i6, "applyFlipFontConfig newFlipFont=", " mLastFlipFont="));
                bVar.f = i5;
            } else {
                int i7 = ((OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, newConfiguration)).mOplusExtraConfiguration.mFontVariationSettings;
                int i8 = i7 & 4095;
                int i9 = (i7 & 61440) >> 12;
                int i10 = bVar.h;
                if (i8 == i10 && bVar.g == i9) {
                    locale = newConfiguration.getLocales().get(0);
                    if (!Intrinsics.areEqual(locale, bVar.i)) {
                        bVar.i = locale;
                        size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            aVar = (com.oplus.systemui.plugins.baseservice.a) obj3;
                            if (arrayList.contains(aVar)) {
                                aVar.getClass();
                            }
                        }
                    }
                } else {
                    o.t("Base", "ConfigurationControllerImpl", AbstractC0517rj.k(com.heytap.log.a.n("applyDynamicFontVariationConfig variation=", i8, i10, " mLastFontVariation=", " newStatus="), i9, bVar.g, " mLastFontStatus="));
                    bVar.h = i8;
                    bVar.g = i9;
                }
            }
            int size4 = arrayList2.size();
            int i11 = 0;
            while (i11 < size4) {
                Object obj4 = arrayList2.get(i11);
                i11++;
                com.oplus.systemui.plugins.baseservice.a aVar4 = (com.oplus.systemui.plugins.baseservice.a) obj4;
                if (arrayList.contains(aVar4)) {
                    aVar4.b();
                }
            }
            locale = newConfiguration.getLocales().get(0);
            if (!Intrinsics.areEqual(locale, bVar.i)) {
                bVar.i = locale;
                size = arrayList2.size();
                while (i < size) {
                    Object obj5 = arrayList2.get(i);
                    i++;
                    aVar = (com.oplus.systemui.plugins.baseservice.a) obj5;
                    if (arrayList.contains(aVar)) {
                        aVar.getClass();
                    }
                }
            }
        }
        super.onConfigurationChanged(newConfiguration);
    }

    public void onCreate(Context context, Context pluginContext) {
        Object objA;
        PowerManager powerManager;
        ContentResolver contentResolver;
        int i = 0;
        int i2 = 1;
        Intrinsics.checkNotNullParameter(context, "sysuiContext");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        super.onCreate(context, pluginContext);
        this.systemUIContext = context;
        this.pluginContext = pluginContext;
        ContextHandler.Companion.getInstance().init(context, pluginContext);
        b bVar = new b(this, context, pluginContext);
        this.pluginDependencyManager = new PluginDependencyManager(bVar);
        synchronized (bVar.b) {
            try {
                bVar.c = 1;
                Iterator it = L6.r0(bVar.b).iterator();
                while (it.hasNext()) {
                    ((PluginDependencyManager) it.next()).onCreate(bVar);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.lifecycleOwnerImpl = bVar;
        com.oplus.systemui.plugins.common.config.b bVarQ = com.oplus.systemui.plugins.common.config.b.d.q();
        ArrayList arrayList = new ArrayList();
        if (arrayList.size() < 4) {
            String str = SystemProperties.get("ro.oplus.display.screenhole.positon", "");
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            List listE = StringsKt.E(str, new char[]{':', ','});
            if (listE.size() >= 4) {
                try {
                    arrayList.clear();
                    Iterator it2 = listE.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                    }
                } catch (NumberFormatException unused) {
                    Log.e("GlobalConfig", "getScreenHoleParam, error");
                }
            }
        }
        int iIntValue = arrayList.size() >= 4 ? ((Number) arrayList.get(0)).intValue() : -1;
        boolean z = 1 <= iIntValue && iIntValue < 300;
        bVarQ.b = z;
        Log.d("GlobalConfig", "isLeftCornerCutout:" + z);
        int i3 = com.oplus.systemui.plugins.common.util.a.a;
        Intrinsics.checkNotNullParameter(context, "hostContext");
        if (com.oplus.systemui.plugins.common.util.a.b == -1) {
            com.oplus.systemui.plugins.common.util.a.c = OplusPlatformLevelUtils.getInstance(context).getPlatformGaussianLevel();
        }
        Intrinsics.checkNotNullParameter(context, "sysuiContext");
        o.A();
        com.oplus.systemui.plugins.common.util.e eVar = new com.oplus.systemui.plugins.common.util.e(com.oplus.systemui.plugins.common.util.n.a);
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver2 = context.getContentResolver();
        contentResolver2.registerContentObserver(eVar.a, false, eVar);
        contentResolver2.registerContentObserver(eVar.b, false, eVar);
        o.t("Base", TAG, "onCreate " + hashCode() + "  17000002  26/10/09 12:31:55");
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = q.i;
        q qVarD = eVar2.D();
        Intrinsics.checkNotNullParameter(this, "plugin");
        o.d("Base", "SysUiStateHelper", "init plugin: " + this, null, 8);
        SysUiStateController sysUiStateController = (SysUiStateController) OplusPluginDependency.get(this, SysUiStateController.class);
        qVarD.d = sysUiStateController;
        if (sysUiStateController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController = null;
        }
        sysUiStateController.addListener(qVarD.g);
        ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).a(qVarD.h);
        ContextHandler.Companion companion = ContextHandler.Companion;
        Context sysUiCtx = companion.getInstance().getSysUiCtx();
        com.oplus.systemui.plugins.seedling.state.n nVar = qVarD.b;
        if (sysUiCtx != null && (contentResolver = sysUiCtx.getContentResolver()) != null) {
            nVar.a = Settings.System.getInt(contentResolver, "super_powersave_mode_state", 0) == 1;
        }
        Context sysUiCtx2 = companion.getInstance().getSysUiCtx();
        nVar.b = (sysUiCtx2 == null || (powerManager = (PowerManager) sysUiCtx2.getSystemService(PowerManager.class)) == null) ? false : powerManager.isPowerSaveMode();
        SysUiStateController sysUiStateController2 = qVarD.d;
        if (sysUiStateController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController2 = null;
        }
        nVar.c = sysUiStateController2.isChildrenMode();
        SysUiStateController sysUiStateController3 = qVarD.d;
        if (sysUiStateController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController3 = null;
        }
        nVar.h = sysUiStateController3.isGameMode();
        SysUiStateController sysUiStateController4 = qVarD.d;
        if (sysUiStateController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController4 = null;
        }
        nVar.i = sysUiStateController4.isOneHandedMode();
        SysUiStateController sysUiStateController5 = qVarD.d;
        if (sysUiStateController5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController5 = null;
        }
        nVar.d = sysUiStateController5.isBrickMode();
        SysUiStateController sysUiStateController6 = qVarD.d;
        if (sysUiStateController6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController6 = null;
        }
        nVar.e = sysUiStateController6.isLightBrickMode();
        SysUiStateController sysUiStateController7 = qVarD.d;
        if (sysUiStateController7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController7 = null;
        }
        nVar.f = sysUiStateController7.isDeepBrickMode();
        SysUiStateController sysUiStateController8 = qVarD.d;
        if (sysUiStateController8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController8 = null;
        }
        nVar.g = sysUiStateController8.isSimpleMode();
        SysUiStateController sysUiStateController9 = qVarD.d;
        if (sysUiStateController9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController9 = null;
        }
        boolean z2 = sysUiStateController9.getStatusBarState() > 0;
        com.oplus.systemui.plugins.baseservice.g gVar = qVarD.c;
        gVar.b = z2;
        SysUiStateController sysUiStateController10 = qVarD.d;
        if (sysUiStateController10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController10 = null;
        }
        gVar.c = sysUiStateController10.getQsExpanded();
        SysUiStateController sysUiStateController11 = qVarD.d;
        if (sysUiStateController11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sysUiStateController");
            sysUiStateController11 = null;
        }
        gVar.e = sysUiStateController11.isFullscreen();
        com.oplus.systemui.plugins.seedling.data.interactor.q qVarV = com.oplus.systemui.plugins.seedling.data.interactor.q.c.v();
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        String[] stringArray = pluginContext.getResources().getStringArray(R.array.live_alert_source_provider_class_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        eVar2.D().a(qVarV.b);
        for (String str2 : stringArray) {
            com.oplus.systemui.plugins.livealert.lib.e eVar3 = (com.oplus.systemui.plugins.livealert.lib.e) o.y(str2, null, new Object[0]);
            eVar3.create();
            qVarV.a.put(eVar3.getSourceType(), new Pair(eVar3, Boolean.FALSE));
        }
        this.requestHandler = new RequestHandler().init(context, pluginContext);
        this.stateChangeHandler = new StateChangeHandler().init(context, pluginContext);
        CallHandler.Companion.getInstance().init(context, pluginContext);
        com.oplus.systemui.plugins.seedling.card.window.i iVarS = com.oplus.systemui.plugins.seedling.card.window.i.o.s(pluginContext, context);
        Handler handler = this.backgroundHandler;
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (iVarS.g == null) {
            iVarS.g();
        }
        ((com.oplus.systemui.plugins.baseservice.b) f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(iVarS.j);
        iVarS.m = handler;
        if (handler != null) {
            handler.post(new com.oplus.systemui.plugins.seedling.card.window.g(iVarS, i));
        }
        Object obj = com.oplus.systemui.plugins.seedling.state.h.j;
        com.heytap.log.core.bean.b.p().a(pluginContext);
        Object obj2 = n.h;
        n callback = f.z();
        Handler bgHandler = this.backgroundHandler;
        callback.getClass();
        Intrinsics.checkNotNullParameter(bgHandler, "bgHandler");
        Intrinsics.checkNotNullParameter(context, "context");
        o.d("EntryData", "WhiteListDataManager", "initWhiteListData", null, 8);
        callback.b = bgHandler;
        callback.d = context;
        if (bgHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
            bgHandler = null;
        }
        bgHandler.post(new com.oplus.systemui.plugins.seedling.data.config.m(callback, i2));
        g gVar2 = (g) callback.g();
        gVar2.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        o.d("EntryData", "RusDataManager", "register callback", null, 8);
        gVar2.a = callback;
        g gVar3 = (g) callback.g();
        gVar3.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        OCDHandler oCDHandler = gVar3.d;
        if (oCDHandler != null) {
            oCDHandler.post(new com.oplus.systemui.livealert.classic.source.d(18, context, gVar3));
        }
        this.backgroundHandler.post(new Mi(context, 3));
        com.oplus.systemui.plugins.seedling.data.config.l lVarU = com.oplus.systemui.plugins.seedling.data.config.l.l.u(context);
        lVarU.e = lVarU.a();
        lVarU.f = Settings.Global.getInt(lVarU.a.getContentResolver(), "seedling_bubble_switch", 0);
        ((com.oplus.systemui.plugins.baseservice.i) f.r(com.oplus.systemui.plugins.baseservice.i.class)).a(lVarU.k);
        com.oplus.wrapper.content.ContentResolver contentResolver3 = (com.oplus.wrapper.content.ContentResolver) lVarU.b.getValue();
        Uri uriFor = Settings.Secure.getUriFor("fluid_settings_capsule_to_card");
        int i4 = UserHandle.USER_ALL;
        contentResolver3.registerContentObserver(uriFor, true, lVarU.h, i4);
        lVarU.a.getContentResolver().registerContentObserver(Settings.Global.getUriFor("seedling_bubble_switch"), true, lVarU.i);
        ((com.oplus.wrapper.content.ContentResolver) lVarU.b.getValue()).registerContentObserver(Settings.Secure.getUriFor("hide_navigationbar_enable"), true, lVarU.j, i4);
        u uVarE = u.f.E();
        uVarE.d(-1);
        uVarE.e(1);
        uVarE.c(-1);
        uVarE.f();
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
        com.oplus.systemui.plugins.seedling.statemachine.i.i(uVarE.d);
        com.oplus.systemui.plugins.seedling.statemachine.i.g(uVarE.e);
        j jVarY = j.w.y(pluginContext);
        Intrinsics.checkNotNullParameter(context, "sysuiContext");
        Context sysUiCtx3 = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (sysUiCtx3 != null) {
            jVarY.m.b(sysUiCtx3.getResources());
        }
        jVarY.f.addCallback(jVarY);
        Context context2 = jVarY.a;
        com.oplus.systemui.plugins.seedling.notification.m mVar = new com.oplus.systemui.plugins.seedling.notification.m(context2);
        jVarY.i = mVar;
        Intrinsics.checkNotNullParameter(context, "context");
        mVar.b = context;
        Object obj3 = com.oplus.systemui.plugins.seedling.util.b.c;
        com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.notification.e(jVarY, i2));
        com.oplus.systemui.plugins.seedling.notification.c cVarW = com.oplus.systemui.plugins.seedling.notification.c.g.w(context2);
        jVarY.j = cVarW;
        ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).a(cVarW.f);
        ((com.oplus.systemui.plugins.baseservice.b) f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(jVarY.q);
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar4 = q.i;
        q qVarD2 = eVar4.D();
        p pVar = jVarY.r;
        qVarD2.a(pVar);
        pVar.h(eVar4.D().c.b);
        eVar4.D().b(jVarY.s);
        ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).a(jVarY.v);
        o.t("Base", TAG, "onCreate after " + hashCode() + "  17000002  26/10/09 12:31:55");
        this.backgroundHandler.post(new a(this, 2));
        k.g.r();
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.common.util.i.b = context;
        try {
            OplusTrack oplusTrack = com.oplus.systemui.plugins.common.util.i.c;
            if (oplusTrack == null) {
                oplusTrack = OplusTrack.getInstance("20082");
                com.oplus.systemui.plugins.common.util.i.c = oplusTrack;
            }
            oplusTrack.init(context, true);
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = kotlin.b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.heytap.log.a.q(8, "initDcsSdk failed: ", thA.getMessage(), "Track", "SeedlingStatisticUtil");
        }
    }

    public void onCreateView(int i, ViewGroup parent) {
        Context context;
        Context sysuiContext;
        FakePluginFrame fakePluginFrame;
        o.t("Base", TAG, "onCreateView: type=" + i + " parent=" + parent);
        if (parent == null || (context = this.pluginContext) == null || (sysuiContext = this.systemUIContext) == null) {
            return;
        }
        i iVarU = i.e.u(context);
        Intrinsics.checkNotNullParameter(sysuiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        o.t("Capsule", "CapsuleController", "onCreatePluginView type=" + i + " parent=" + parent);
        Context context2 = iVarU.a;
        if (i == 0) {
            com.oplus.systemui.plugins.seedling.capsule.n nVar = iVarU.c;
            if (nVar == null || !Intrinsics.areEqual(nVar.a.getParent(), parent)) {
                View viewInflate = LayoutInflater.from(context2).inflate(R.layout.seedling_capsule_container, parent, false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainerRoot");
                CapsuleContainerRoot capsuleContainerRoot = (CapsuleContainerRoot) viewInflate;
                parent.addView(capsuleContainerRoot);
                com.oplus.systemui.plugins.seedling.capsule.n nVar2 = new com.oplus.systemui.plugins.seedling.capsule.n(context2, sysuiContext, capsuleContainerRoot);
                iVarU.c = nVar2;
                nVar2.d();
                com.oplus.systemui.plugins.baseservice.g gVar = q.i.D().c;
                if (gVar.b || gVar.c) {
                    com.oplus.systemui.plugins.seedling.capsule.n nVar3 = iVarU.c;
                    if (nVar3 != null) {
                        nVar3.C = false;
                        nVar3.A();
                    }
                } else {
                    com.oplus.systemui.plugins.seedling.capsule.n nVar4 = iVarU.c;
                    if (nVar4 != null) {
                        nVar4.C = true;
                        nVar4.D();
                    }
                }
                Object obj = com.oplus.systemui.plugins.seedling.capsule.m.c;
                com.oplus.systemui.plugins.seedling.capsule.m mVarY = f.y();
                if (mVarY != null && (fakePluginFrame = mVarY.b) != null) {
                    fakePluginFrame.setCapsuleContainerRoot(capsuleContainerRoot);
                }
            }
        } else if (i == 1) {
            com.oplus.systemui.plugins.seedling.capsule.o oVar = iVarU.d;
            if (oVar == null || !Intrinsics.areEqual(oVar.a.getParent(), parent)) {
                View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.seedling_capsule_container, parent, false);
                Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainerRoot");
                CapsuleContainerRoot capsuleContainerRoot2 = (CapsuleContainerRoot) viewInflate2;
                parent.addView(capsuleContainerRoot2);
                com.oplus.systemui.plugins.seedling.capsule.o oVar2 = new com.oplus.systemui.plugins.seedling.capsule.o(context2, sysuiContext, capsuleContainerRoot2);
                iVarU.d = oVar2;
                oVar2.d();
            }
        } else if (i == 4) {
            Object obj2 = com.oplus.systemui.plugins.seedling.capsule.m.c;
            com.oplus.systemui.plugins.seedling.capsule.m mVarY2 = f.y();
            if (mVarY2 != null) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                FakePluginFrame fakePluginFrame2 = mVarY2.b;
                if (!Intrinsics.areEqual(fakePluginFrame2 != null ? fakePluginFrame2.getParent() : null, parent)) {
                    View viewInflate3 = LayoutInflater.from(context2).inflate(R.layout.seedling_capsule_fake_plugin_frame, parent, false);
                    Intrinsics.checkNotNull(viewInflate3, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.capsule.ui.view.FakePluginFrame");
                    FakePluginFrame fakePluginFrame3 = (FakePluginFrame) viewInflate3;
                    com.oplus.systemui.plugins.seedling.capsule.n nVar5 = iVarU.c;
                    fakePluginFrame3.setCapsuleContainerRoot(nVar5 != null ? nVar5.L : null);
                    parent.addView(fakePluginFrame3);
                    com.oplus.systemui.plugins.seedling.capsule.m mVarY3 = f.y();
                    if (mVarY3 != null) {
                        Intrinsics.checkNotNullParameter(fakePluginFrame3, "fakePluginFrame");
                        mVarY3.b = fakePluginFrame3;
                        mVarY3.a = true;
                    }
                }
            }
        }
        j.w.y(context);
        Intrinsics.checkNotNullParameter(sysuiContext, "sysuiContext");
    }

    @Override // android.app.Service
    public void onDestroy() {
        CardContainer cardContainer;
        int i = 1;
        int i2 = 0;
        o.t("Base", TAG, "onDestroy " + hashCode());
        b bVar = this.lifecycleOwnerImpl;
        if (bVar != null) {
            synchronized (bVar.b) {
                try {
                    bVar.c = 0;
                    Iterator it = L6.r0(bVar.b).iterator();
                    while (it.hasNext()) {
                        ((PluginDependencyManager) it.next()).onDestroy(bVar);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Context context = this.pluginContext;
        if (context != null) {
            i iVarU = i.e.u(context);
            iVarU.b = null;
            z.O.w(iVarU.a).E();
            C.H.x(iVarU.a).E();
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = q.i;
            eVar.D().d(iVarU);
            eVar.D().e(iVarU);
            i.f = null;
            com.oplus.systemui.plugins.seedling.card.window.i iVarS = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
            iVarS.e();
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVarQ = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(iVarS.a);
            oVarQ.b.removeCallback(oVarQ);
            e eVar2 = oVarQ.b;
            eVar2.getClass();
            com.oplus.systemui.plugins.seedling.data.interactor.m.o.g(EntryType.ENTRY_STATUS_BAR, eVar2.e);
            eVar2.b.clear();
            eVar2.c.clear();
            eVar2.d.clear();
            e.g = null;
            eVar.D().e(oVarQ);
            eVar.D().d(oVarQ);
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
            com.oplus.systemui.plugins.seedling.statemachine.i.k(oVarQ.s);
            com.oplus.systemui.plugins.seedling.statemachine.i.k(oVarQ.t);
            com.oplus.systemui.plugins.seedling.statemachine.i.l(oVarQ.v);
            com.oplus.systemui.plugins.seedling.statemachine.i.j(oVarQ.w);
            h hVar = oVarQ.c;
            hVar.getClass();
            EmptyList emptyList = EmptyList.b;
            hVar.d = emptyList;
            hVar.e = emptyList;
            hVar.j.clear();
            com.oplus.systemui.plugins.seedling.statemachine.i.l(hVar.o);
            com.oplus.systemui.plugins.seedling.statemachine.i.j(hVar.p);
            h.s = null;
            s sVar = oVarQ.d;
            sVar.d.clear();
            sVar.e = null;
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar = sVar.f;
            if (aVar != null) {
                sVar.f = null;
                sVar.c.M(aVar.a);
                aVar.k.c();
            }
            s.p = null;
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.A = null;
            com.oplus.systemui.plugins.common.util.m mVarS = com.oplus.systemui.plugins.common.util.m.e.s(oVarQ.a);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.m listener = oVarQ.x;
            Intrinsics.checkNotNullParameter(listener, "listener");
            mVarS.b.remove(listener);
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar3 = iVarS.g;
            if (eVar3 != null && (cardContainer = eVar3.c) != null) {
                cardContainer.f = null;
            }
            iVarS.g = null;
            com.oplus.systemui.plugins.seedling.card.window.i.p = null;
            iVarS.e = null;
            ((com.oplus.systemui.plugins.baseservice.b) f.r(com.oplus.systemui.plugins.baseservice.b.class)).b(iVarS.j);
            Handler handler = iVarS.m;
            if (handler != null) {
                handler.post(new com.oplus.systemui.plugins.seedling.card.window.g(iVarS, i));
            }
            j jVarY = j.w.y(context);
            Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
            com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.notification.e(jVarY, i2));
            ((com.oplus.systemui.plugins.baseservice.b) f.r(com.oplus.systemui.plugins.baseservice.b.class)).b(jVarY.q);
            eVar.D().d(jVarY.r);
            eVar.D().e(jVarY.s);
            ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).b(jVarY.v);
            com.oplus.systemui.plugins.seedling.notification.c cVar = jVarY.j;
            if (cVar != null) {
                ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).b(cVar.f);
            }
            SeedlingPlugin.IStub iStub = jVarY.c;
            if (iStub != null) {
                iStub.removeChangeListener(jVarY);
            }
            jVarY.c = null;
            jVarY.d.clear();
            jVarY.e = emptyList;
        }
        ChangeListenerManager.Companion.getInstance().onDestroy();
        HandlerBase handlerBase = this.requestHandler;
        if (handlerBase != null) {
            handlerBase.destroy();
        }
        this.requestHandler = null;
        HandlerBase handlerBase2 = this.stateChangeHandler;
        if (handlerBase2 != null) {
            handlerBase2.destroy();
        }
        this.stateChangeHandler = null;
        CallHandler.Companion.getInstance().onDestroy();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar4 = q.i;
        q qVarD = eVar4.D();
        Intrinsics.checkNotNullParameter(this, "plugin");
        o.d("Base", "SysUiStateHelper", "onDestroy plugin: " + this, null, 8);
        SysUiStateController sysUiStateController = qVarD.d;
        if (sysUiStateController != null) {
            sysUiStateController.removeListener(qVarD.g);
        }
        ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).b(qVarD.h);
        Object obj2 = n.h;
        n nVarZ = f.z();
        Handler handler2 = nVarZ.b;
        if (handler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
            handler2 = null;
        }
        handler2.post(new com.oplus.systemui.plugins.seedling.data.config.m(nVarZ, i2));
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar5 = com.oplus.systemui.plugins.seedling.state.c.g;
        synchronized (eVar5) {
            o.d("Base", "AppFrontManager", eVar5.hashCode() + " reset instance", null, 8);
            com.oplus.systemui.plugins.seedling.state.c.h = null;
            Unit unit2 = Unit.a;
        }
        com.oplus.systemui.plugins.seedling.data.interactor.q qVarV = com.oplus.systemui.plugins.seedling.data.interactor.q.c.v();
        eVar4.D().d(qVarV.b);
        LinkedHashMap linkedHashMap = qVarV.a;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((com.oplus.systemui.plugins.livealert.lib.e) ((Pair) entry.getValue()).c()).destroy();
            com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
            com.oplus.systemui.plugins.livealert.lib.g builder = ((com.oplus.systemui.plugins.livealert.lib.e) ((Pair) entry.getValue()).c()).getLiveAlertViewBuilder();
            mVar.getClass();
            Intrinsics.checkNotNullParameter(builder, "builder");
            mVar.c.remove(builder.getSourceType());
            mVar.h(((com.oplus.systemui.plugins.livealert.lib.e) ((Pair) entry.getValue()).c()).getLiveAlertRepository());
        }
        linkedHashMap.clear();
        this.backgroundHandler.post(new a(this, i));
        u uVarE = u.f.E();
        uVarE.d(-1);
        uVarE.e(1);
        uVarE.c(-1);
        uVarE.f();
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
        com.oplus.systemui.plugins.seedling.statemachine.i.l(uVarE.d);
        com.oplus.systemui.plugins.seedling.statemachine.i.j(uVarE.e);
        com.oplus.systemui.plugins.seedling.data.interactor.m mVar2 = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
        mVar2.getClass();
        o.t("Origin", "LiveAlertInteractorImpl", "release instance " + System.identityHashCode(mVar2));
        mVar2.a = true;
        mVar2.f();
        com.heytap.log.config.a aVar2 = mVar2.m;
        Iterator it2 = ((LinkedHashMap) aVar2.d).entrySet().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((Map) ((Map.Entry) it2.next()).getValue()).entrySet().iterator();
            while (it3.hasNext()) {
                aVar2.p((com.oplus.systemui.plugins.seedling.data.interactor.n) ((Map.Entry) it3.next()).getKey());
            }
        }
        ((ThreadPoolExecutor) ((d) aVar2.c).c).shutdown();
        mVar2.f.clear();
        mVar2.h.clear();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar6 = com.oplus.systemui.plugins.seedling.state.g.f;
        eVar6.A().e(mVar2.k);
        com.oplus.systemui.plugins.seedling.state.g gVarA = eVar6.A();
        Context context2 = ContextHandler.Companion.getInstance().getSysUiCtx();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar7 = com.oplus.systemui.plugins.seedling.state.k.f;
        if (context2 != null) {
            com.oplus.systemui.plugins.seedling.state.k kVarB = eVar7.B();
            Intrinsics.checkNotNullParameter(context2, "context");
            Object obj3 = com.oplus.systemui.plugins.seedling.util.b.c;
            com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.state.i(context2, kVarB, i2));
        }
        q.i.D().e(gVarA.d);
        eVar7.B().e(gVarA.e);
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar3 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
        com.oplus.systemui.livealert.classic.origin.a block = new com.oplus.systemui.livealert.classic.origin.a(25, this);
        Intrinsics.checkNotNullParameter(block, "block");
        o.d("StateMachine", "SeedlingStateMachine", "destroy SeedlingStateMachine", null, 8);
        B b = com.oplus.systemui.plugins.seedling.statemachine.i.b;
        b.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (b.c) {
            try {
                b.i.set(true);
                b.f = null;
                b.g = null;
                b.d.a(new C0822a("CLEAN_EVENT"), y.b);
                if (b.a.h.get()) {
                    b.a.b(new A(block, b));
                    com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar4 = b.a;
                    com.oplus.systemui.plugins.seedling.engine.statemachineengine.p pVar = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.p) qVar4.f.get();
                    if (pVar != null) {
                        qVar4.l(pVar.b.b);
                    } else {
                        EventResult eventResult = EventResult.b;
                    }
                } else {
                    block.invoke();
                    Unit unit3 = Unit.a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
        if (lVar != null) {
            Context context3 = lVar.a;
            context3.getContentResolver().unregisterContentObserver(lVar.h);
            context3.getContentResolver().unregisterContentObserver(lVar.i);
            context3.getContentResolver().unregisterContentObserver(lVar.j);
            com.oplus.systemui.plugins.baseservice.i iVar = (com.oplus.systemui.plugins.baseservice.i) f.r(com.oplus.systemui.plugins.baseservice.i.class);
            com.oplus.systemui.plugins.seedling.data.config.k callback = lVar.k;
            iVar.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            synchronized (iVar.g) {
                iVar.g.remove(callback);
            }
            com.oplus.systemui.plugins.seedling.data.config.l.m = null;
        }
        com.oplus.systemui.plugins.baseservice.i.h.y();
        CoroutinesProvider.INSTANCE.onDestroy();
        k.g.r().a.getLooper().quit();
    }

    public void onStateChange(Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        HandlerBase handlerBase = this.stateChangeHandler;
        if (handlerBase != null) {
            handlerBase.process(state);
        }
    }

    public void removeChangeListener(SeedlingPlugin.ChangeListener changeListener) {
        Intrinsics.checkNotNullParameter(changeListener, "changeListener");
        ChangeListenerManager.Companion.getInstance().removeCallback(changeListener);
    }

    public final void dump(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("SeedlingPluginService  state: ");
        pw.println("\tversion:  17000002  26/10/09 12:31:55");
        pw.println("\tsystem ui context: " + this.systemUIContext);
        pw.println("\tplugin context: " + this.pluginContext);
        HandlerBase handlerBase = this.requestHandler;
        if (handlerBase != null) {
            handlerBase.dump(pw);
        }
        HandlerBase handlerBase2 = this.stateChangeHandler;
        if (handlerBase2 != null) {
            handlerBase2.dump(pw);
        }
        com.oplus.systemui.plugins.seedling.data.interactor.q qVarV = com.oplus.systemui.plugins.seedling.data.interactor.q.c.v();
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("LiveAlertSourceResolver  state: ");
        for (Map.Entry entry : qVarV.a.entrySet()) {
            pw.println("\tsource: " + ((com.oplus.systemui.plugins.livealert.lib.e) ((Pair) entry.getValue()).c()).getSourceType() + ", attached: " + ((Pair) entry.getValue()).d());
        }
        ChangeListenerManager.Companion.getInstance().dump(pw);
    }
}
