package com.oplus.systemui.plugins.seedling.capsule.strategy;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.systemui.livealert.classic.origin.m;
import com.oplus.systemui.livealert.seedling.origin.q;
import com.oplus.systemui.plugins.common.track.k;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C0809b;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.l;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.r;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u;
import com.oplus.systemui.plugins.seedling.data.config.n;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.state.f;
import com.oplus.systemui.plugins.seedling.state.v;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import com.oplus.systemui.plugins.seedling.util.j;
import com.oplus.wrapper.os.SystemProperties;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f {
    public static final long l = SystemProperties.getLong("debug.systemui.bubble", -1);
    public static final /* synthetic */ int m = 0;
    public final com.heytap.log.collect.auto.d a;
    public final l b;
    public String c;
    public final AtomicBoolean d;
    public long e;
    public b f;
    public ContentState g;
    public boolean h;
    public final c i;
    public q j;
    public final a k;

    public d(com.heytap.log.collect.auto.d timerTask, l iStatusChangeListener) {
        Intrinsics.checkNotNullParameter(timerTask, "timerTask");
        Intrinsics.checkNotNullParameter(iStatusChangeListener, "iStatusChangeListener");
        this.a = timerTask;
        this.b = iStatusChangeListener;
        this.c = "";
        this.d = new AtomicBoolean(false);
        this.e = -1L;
        this.g = ContentState.b;
        c iBubbleSwitchListener = new c(this);
        this.i = iBubbleSwitchListener;
        this.k = new a(this, 0);
        Context hostContext = CallHandler.Companion.getInstance().getHostContext();
        if (hostContext != null) {
            com.oplus.systemui.plugins.seedling.data.config.l lVarU = com.oplus.systemui.plugins.seedling.data.config.l.l.u(hostContext);
            Intrinsics.checkNotNullParameter(iBubbleSwitchListener, "iBubbleSwitchListener");
            lVarU.c.a(iBubbleSwitchListener);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void a() {
        q();
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void b(int i) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void c(int i, boolean z) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void d(v windowState) {
        Intrinsics.checkNotNullParameter(windowState, "windowState");
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void e(int i) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void f() {
        q();
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void g(boolean z) {
    }

    public final boolean h() {
        return Intrinsics.areEqual(i.b(), "CAPSULE_STATE") && this.g == ContentState.b && this.h;
    }

    public final boolean i() {
        return this.g == ContentState.c;
    }

    public final long j() {
        Object obj;
        long j = l;
        if (j != -1) {
            return j;
        }
        Object obj2 = n.h;
        com.oplus.systemui.plugins.seedling.data.config.e eVarF = com.heytap.log.strategy.f.z().f(this.c);
        long j2 = eVarF != null ? eVarF.l : -1L;
        String str = this.c;
        ArrayList arrayList = this.b.a.h;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).v, str));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        long j3 = aVar != null ? aVar.H : -1L;
        if (j3 != -1) {
            Object obj3 = n.h;
            com.oplus.systemui.plugins.seedling.data.config.e eVarF2 = com.heytap.log.strategy.f.z().f(this.c);
            long j4 = eVarF2 != null ? eVarF2.m : -1L;
            long j5 = j3 < j4 ? j4 : j3;
            if (j5 <= j2) {
                j2 = j5;
            }
            o.t("Capsule", "CapsuleBubbleEx", "MediaLiveUpdate: customMinDuration=" + j4 + " currentDuration" + j3);
        }
        o.t("Capsule", "CapsuleBubbleEx", "getDuration: customDuration=" + j2 + " serviceId=" + this.c);
        if (j2 <= 0) {
            Object obj4 = n.h;
            return com.heytap.log.strategy.f.z().d().a();
        }
        Object obj5 = n.h;
        long jA = com.heytap.log.strategy.f.z().d().a();
        return jA > j2 ? j2 : jA;
    }

    public final void k() {
        com.oplus.systemui.plugins.seedling.data.config.l lVar;
        if (this.d.get() || (lVar = com.oplus.systemui.plugins.seedling.data.config.l.m) == null || lVar.f != 0) {
            return;
        }
        this.d.set(true);
        com.oplus.systemui.plugins.seedling.state.q.i.D().b(this);
        com.oplus.systemui.plugins.seedling.data.config.l lVar2 = com.oplus.systemui.plugins.seedling.data.config.l.m;
        this.h = lVar2 != null && lVar2.f == 0;
        this.e = j();
        if (this.h) {
            o();
        }
        boolean z = this.h;
        o.t("Capsule", "CapsuleBubbleEx", "init: isBubbleSwitch=" + z + ",duration=" + this.e + ",isBubbleSwitch=" + z);
    }

    public final void l(boolean z) {
        l lVar = this.b;
        lVar.getClass();
        o.t("Capsule", "BaseCapsuleContainerViewModel", "bubble To capsule with animation:" + z);
        u uVar = lVar.a;
        if (z) {
            i.m(new C0809b(uVar, 2), new r(1));
            return;
        }
        o.d("Capsule", "BaseCapsuleContainerViewModel", "bubbleToNormal without anima", null, 8);
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f newUiState = uVar.j(ContentState.b);
        Intrinsics.checkNotNullParameter(newUiState, "newUiState");
        uVar.g = newUiState;
        uVar.A(2);
    }

    public final boolean m(com.heytap.log.core.bean.b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        boolean zI = i();
        com.heytap.log.collect.auto.d dVar = this.a;
        if (!zI) {
            if (!h()) {
                return false;
            }
            dVar.s(this.e, "capsuleToBubble");
            return false;
        }
        if (action instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.a) {
            l lVar = this.b;
            lVar.getClass();
            String key = ((com.oplus.systemui.plugins.seedling.capsule.ui.model.a) action).c;
            Intrinsics.checkNotNullParameter(key, "key");
            lVar.a.J(12, key, null);
        }
        dVar.s(this.e, "capsuleToBubble");
        l(true);
        return true;
    }

    public final void n(ContentState contentState, boolean z, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        ContentState preContentState = this.g;
        l lVar = this.b;
        lVar.getClass();
        Intrinsics.checkNotNullParameter(preContentState, "preContentState");
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        o.t("Track", "BaseCapsuleContainerViewModel", "last=" + preContentState + ", cur=" + contentState);
        ContentState contentState2 = ContentState.b;
        com.heytap.log.core.bean.c cVar = k.g;
        u uVar = lVar.a;
        if (preContentState == contentState2 && contentState == ContentState.c) {
            uVar.w = System.currentTimeMillis();
            uVar.x = L6.g0(uVar.m, ";", null, null, new m(10), 30);
            ArrayList arrayList = uVar.m;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                k kVarR = cVar.r();
                String str = aVar.a;
                int i3 = aVar.z;
                Integer numValueOf = Integer.valueOf(i3);
                String str2 = aVar.C;
                String strC = com.heytap.log.core.bean.b.c(str, str2, numValueOf);
                Context context = lVar.b;
                kVarR.d(2, context, "seeding_statusbar_state", str, strC);
                if (!Intrinsics.areEqual(aVar.G, "")) {
                    k kVarR2 = cVar.r();
                    Integer numValueOf2 = Integer.valueOf(i3);
                    String str3 = aVar.a;
                    kVarR2.d(2, context, "seeding_statusbar_state_milestone", str3, com.heytap.log.core.bean.b.c(str3, str2, numValueOf2));
                }
            }
        }
        if (preContentState == ContentState.c && contentState == ContentState.b) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - uVar.w;
            ArrayList arrayList2 = uVar.m;
            int size2 = arrayList2.size();
            int i4 = 0;
            do {
                if (i4 >= size2) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList2.get(i4);
                    i4++;
                }
            } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, uVar.n));
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            final String strC2 = com.heytap.log.core.bean.b.c(uVar.n, aVar2 != null ? aVar2.C : null, aVar2 != null ? Integer.valueOf(aVar2.z) : null);
            k kVarR3 = cVar.r();
            final String serviceIds = uVar.x;
            final long j = uVar.w;
            final Context context2 = lVar.b;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
            kVarR3.b(new Function0(context2, serviceIds, j, jCurrentTimeMillis, strC2) { // from class: com.oplus.systemui.plugins.common.track.g
                public final /* synthetic */ String b;
                public final /* synthetic */ long c;
                public final /* synthetic */ long d;
                public final /* synthetic */ String e;

                {
                    this.b = serviceIds;
                    this.c = j;
                    this.d = jCurrentTimeMillis;
                    this.e = strC2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    OplusTrack oplusTrack;
                    SimpleDateFormat simpleDateFormat = com.oplus.systemui.plugins.common.util.i.a;
                    String serviceIds2 = this.b;
                    Intrinsics.checkNotNullParameter(serviceIds2, "serviceIds");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("show_time", com.oplus.systemui.plugins.common.util.i.a.format(Long.valueOf(this.c)));
                    linkedHashMap.put("keep_time", String.valueOf(this.d));
                    linkedHashMap.put("serviceIds", serviceIds2);
                    String str4 = this.e;
                    if (str4 == null) {
                        str4 = "";
                    }
                    linkedHashMap.put("extra", str4);
                    o.d("Track", "SeedlingStatisticUtil", "collectBubbleShow: " + linkedHashMap, null, 8);
                    Context context3 = com.oplus.systemui.plugins.common.util.i.b;
                    if (context3 != null && (oplusTrack = com.oplus.systemui.plugins.common.util.i.c) != null) {
                        oplusTrack.onCommon(context3, "20082", "bubble_show", linkedHashMap);
                    }
                    return Unit.a;
                }
            });
        }
        ContentState contentState3 = this.g;
        this.g = contentState;
        if ((z || i == 1 || contentState3 == ContentState.c || contentState3 == ContentState.d) && h()) {
            this.a.s(this.e, "capsuleToBubble");
        }
    }

    public final void o() {
        long j = j();
        if (this.f == null) {
            this.f = new b(this, 1);
        }
        b bVar = this.f;
        if (bVar != null) {
            if (this.e == j) {
                com.heytap.log.collect.auto.d dVar = this.a;
                dVar.getClass();
                Intrinsics.checkNotNullParameter("capsuleToBubble", "key");
                if (((ConcurrentHashMap) dVar.c).contains("capsuleToBubble")) {
                    return;
                }
            }
            this.e = j;
            this.a.L("capsuleToBubble", j, 1, bVar);
            o.t("Capsule", "CapsuleBubbleEx", "register bubble task:time=" + this.e + ",isBubbleSwitch:" + this.h);
        }
    }

    public final void onSuperPowerModeChanged(boolean z) {
        q();
    }

    public final void p() {
        if (this.d.get()) {
            Context hostContext = CallHandler.Companion.getInstance().getHostContext();
            if (hostContext != null) {
                synchronized (this) {
                    q qVar = this.j;
                    if (qVar != null) {
                        hostContext.unregisterReceiver(qVar);
                        this.j = null;
                    }
                }
            }
            com.oplus.systemui.plugins.seedling.state.q.i.D().e(this);
            this.a.i("capsuleToBubble");
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = i.a;
            i.k(this.k);
            this.d.set(false);
        }
    }

    public final void q() {
        long j = j();
        this.e = j;
        com.heytap.log.collect.auto.d dVar = this.a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter("capsuleToBubble", "key");
        j jVar = (j) ((ConcurrentHashMap) dVar.c).get("capsuleToBubble");
        if (jVar == null) {
            return;
        }
        long jUptimeMillis = jVar.b - (SystemClock.uptimeMillis() - jVar.c);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jVar.c;
        o.d("Base", "TimerTaskSet", "updateIfExist task set:capsuleToBubble, " + jUptimeMillis2 + ", " + jUptimeMillis + ", " + jVar.b + " -> " + j, null, 8);
        Handler handler = (Handler) dVar.d;
        com.oplus.systemui.livealert.classic.source.d dVar2 = jVar.d;
        if (handler.hasCallbacks(dVar2) && jUptimeMillis2 > j) {
            jVar.b = j;
            handler.removeCallbacksAndMessages("capsuleToBubble");
            jVar.c = SystemClock.uptimeMillis();
            handler.postDelayed(dVar2, "capsuleToBubble", 0L);
            return;
        }
        if (jVar.b == j || !handler.hasCallbacks(dVar2) || jUptimeMillis <= j) {
            jVar.b = j;
        } else {
            jVar.b = j;
            dVar.s(-1L, "capsuleToBubble");
        }
    }
}
