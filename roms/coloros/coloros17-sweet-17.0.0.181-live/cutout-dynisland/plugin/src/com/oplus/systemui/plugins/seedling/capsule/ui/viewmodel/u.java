package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0807p;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.FakePluginFrame;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.utrace.lib.PackageNames;
import com.oplus.wrapper.app.StatusBarManager;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends com.oplus.systemui.plugins.seedling.base.b implements com.oplus.systemui.plugins.seedling.capsule.data.repo.a {
    public int A;
    public final C0809b B;
    public final l C;
    public final t D;
    public final l E;
    public final i F;
    public final m G;
    public final InterfaceC0206ge c;
    public com.oplus.systemui.plugins.baseservice.common.d d;
    public final boolean e;
    public com.oplus.systemui.plugins.seedling.capsule.ui.model.f f;
    public com.oplus.systemui.plugins.seedling.capsule.ui.model.f g;
    public ArrayList h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public ArrayList m;
    public String n;
    public boolean o;
    public float p;
    public boolean q;
    public LinkedHashMap r;
    public final com.heytap.log.collect.auto.d s;
    public com.oplus.systemui.plugins.seedling.capsule.strategy.d t;
    public C0108d u;
    public final String v;
    public long w;
    public String x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context pluginContext) {
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.c = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(24));
        this.e = com.oplus.systemui.plugins.common.config.b.d.q().a;
        EmptyList emptyList = EmptyList.b;
        ContentState contentState = ContentState.b;
        this.f = new com.oplus.systemui.plugins.seedling.capsule.ui.model.f(emptyList, "", contentState);
        this.g = new com.oplus.systemui.plugins.seedling.capsule.ui.model.f(emptyList, "", contentState);
        this.h = new ArrayList();
        this.m = new ArrayList();
        this.n = "";
        this.r = new LinkedHashMap();
        this.s = new com.heytap.log.collect.auto.d();
        this.v = "hideKey";
        this.x = "";
        this.A = 1;
        this.B = new C0809b(this, 0);
        this.C = new l(this, pluginContext);
        this.D = new t(this, pluginContext);
        this.E = new l(this, pluginContext);
        this.F = new i(this);
        this.G = new m(0, this);
        this.b = new i(this);
    }

    public static final void e(u uVar, boolean z, String str) {
        if (uVar.k != z) {
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "BaseCapsuleContainerViewModel", "block data update " + z + ", reason: " + str);
            uVar.k = z;
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(uVar.a).y = z;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.lang.Object] */
    public static final int f(u uVar, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar) {
        Object next;
        uVar.getClass();
        Iterator it = fVar.a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.ui.model.g) next).a, fVar.b));
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) next;
        if (gVar != null) {
            return gVar.d;
        }
        return 0;
    }

    public static o m(u uVar, Boolean bool, boolean z, boolean z2, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2, int i) {
        boolean z3 = (i & 1) == 0;
        boolean z4 = (i & 2) == 0;
        Boolean bool2 = (i & 4) != 0 ? null : bool;
        boolean z5 = (i & 8) != 0 ? false : z;
        boolean z6 = (i & 16) != 0 ? false : z2;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar3 = (i & 32) != 0 ? null : fVar;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar4 = (i & 64) != 0 ? null : fVar2;
        boolean z7 = (i & 128) == 0;
        uVar.getClass();
        return new o(z3, z4, z5, uVar, z6, fVar4, bool2, fVar3, z7);
    }

    public static boolean r() {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.state.q.i;
        com.oplus.systemui.plugins.baseservice.g gVar = eVar.D().c;
        if ((!gVar.e && gVar.g == StatusBarManager.WINDOW_STATE_SHOWING) || s()) {
            return false;
        }
        com.oplus.systemui.plugins.seedling.state.n nVar = eVar.D().b;
        return (nVar.f || nVar.e) ? false : true;
    }

    public static boolean s() {
        return com.oplus.systemui.plugins.seedling.state.q.i.D().c.b;
    }

    public static void v(u uVar, String str) {
        Object obj;
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar;
        Boolean boolA;
        if (!Intrinsics.areEqual(str, uVar.n) || com.oplus.systemui.plugins.seedling.common.transition.r.j.t().a) {
            return;
        }
        ArrayList arrayList = uVar.m;
        int size = arrayList.size();
        boolean zBooleanValue = false;
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, str));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        if (aVar != null && (cVar = aVar.o) != null && (boolA = cVar.a(kotlin.collections.a.E())) != null) {
            zBooleanValue = boolA.booleanValue();
        }
        com.heytap.log.a.u("clickNormalAction: supApp:", "Capsule", "BaseCapsuleContainerViewModel", zBooleanValue);
        if (zBooleanValue) {
            return;
        }
        uVar.w(str);
    }

    public final void A(int i) {
        ContentState contentState;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = this.g;
        String str = this.n;
        x("createContentState: lastUiState=" + fVar + ", curkey=" + str + ", reason=" + i);
        ContentState contentState2 = fVar.c;
        ContentState contentState3 = ContentState.c;
        String str2 = fVar.b;
        if (contentState2 != contentState3 || ((str.length() <= 0 || Intrinsics.areEqual(str2, str)) && i != 1)) {
            ContentState contentState4 = ContentState.d;
            contentState = fVar.c;
            if (contentState == contentState4 && str.length() > 0 && !Intrinsics.areEqual(str2, str)) {
                contentState = ContentState.b;
            }
        } else {
            contentState = ContentState.b;
        }
        this.f = this.g;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVarJ = j(contentState);
        this.g = fVarJ;
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = this.t;
        if (dVar != null) {
            dVar.n(fVarJ.c, this.n.length() > 0 && !Intrinsics.areEqual(this.n, this.f.b), i);
        }
        if (this.y) {
            return;
        }
        D(this.f, this.g, i);
    }

    public final void B() {
        Object obj = com.oplus.systemui.plugins.seedling.capsule.m.c;
        com.oplus.systemui.plugins.seedling.capsule.m mVarY = com.heytap.log.strategy.f.y();
        FakePluginFrame fakePluginFrame = mVarY != null ? mVarY.b : null;
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "onExpand fakePluginFrame=" + fakePluginFrame + " capsuleFakeContainer=" + (fakePluginFrame != null ? fakePluginFrame.getParent() : null) + "  lastFakeContainerActive=" + (fakePluginFrame != null ? fakePluginFrame.getLastFakeContainerActive() : null), null, 8);
        com.oplus.systemui.plugins.seedling.capsule.m mVarY2 = com.heytap.log.strategy.f.y();
        if (mVarY2 != null) {
            mVarY2.a(true);
        }
        int i = 0;
        CallHandler.Companion.getInstance().disallowStatusBarIconScale(false);
        s sVar = new s(this);
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z;
        Context context = this.a;
        ArrayList arrayListN = eVar.q(context).n();
        F("EVENT_EXPAND", sVar);
        eVar.q(context);
        if (arrayListN != null) {
            int size = arrayListN.size();
            while (i < size) {
                Object obj2 = arrayListN.get(i);
                i++;
                ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).k.c();
            }
        }
    }

    public final void C() {
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "onShrink", null, 8);
        Object obj = com.oplus.systemui.plugins.seedling.capsule.m.c;
        com.oplus.systemui.plugins.seedling.capsule.m mVarY = com.heytap.log.strategy.f.y();
        if (mVarY != null) {
            mVarY.a(true);
        }
        CallHandler.Companion.getInstance().disallowStatusBarIconScale(false);
        com.oplus.systemui.plugins.seedling.card.window.i.o.s(com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(this.a).a, null).j(true);
        F("EVENT_SHRINK", null);
    }

    public void D(com.oplus.systemui.plugins.seedling.capsule.ui.model.f oldUiState, com.oplus.systemui.plugins.seedling.capsule.ui.model.f uiState, int i) {
        Intrinsics.checkNotNullParameter(oldUiState, "oldUiState");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        com.oplus.systemui.plugins.baseservice.common.d dVar = this.d;
        if (dVar != null) {
            dVar.I(uiState);
        }
    }

    public void E() {
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.data.repo.h.m;
        cVar.v(this.a).removeCallback(this);
        com.oplus.systemui.plugins.seedling.capsule.data.repo.h hVarV = cVar.v(this.a);
        hVarV.e.g(EntryType.ENTRY_STATUS_BAR, hVarV.j);
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).b(hVarV.h);
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
        com.oplus.systemui.plugins.seedling.statemachine.i.l(hVarV.k);
        com.oplus.systemui.plugins.seedling.statemachine.i.j(hVarV.l);
        com.oplus.systemui.plugins.seedling.capsule.data.repo.h.n = null;
        com.oplus.systemui.plugins.seedling.state.q.i.D().e(this.D);
        this.s.j();
        this.h.clear();
        this.r.clear();
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = this.t;
        if (dVar != null) {
            com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
            if (lVar != null) {
                com.oplus.systemui.plugins.seedling.capsule.strategy.c iBubbleSwitchListener = dVar.i;
                Intrinsics.checkNotNullParameter(iBubbleSwitchListener, "iBubbleSwitchListener");
                lVar.c.f(iBubbleSwitchListener);
            }
            dVar.p();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    public final void F(String event, s sVar) {
        Intrinsics.checkNotNullParameter(event, "event");
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c(event, new q(this, com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(this.a).c.e, m(this, Boolean.FALSE, false, false, this.f, this.g, 155)), sVar));
    }

    public final void G(String str, String str2, boolean z, boolean z2) {
        Object obj;
        com.oplus.systemui.plugins.seedling.capsule.data.model.a data;
        C0108d c0108d;
        if (Intrinsics.areEqual(this.n, str)) {
            return;
        }
        if (z2 && (c0108d = this.u) != null) {
            c0108d.d();
        }
        this.n = str;
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "BaseCapsuleContainerViewModel", "setCurrentShowing " + str2);
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = this.t;
        if (dVar != null && !Intrinsics.areEqual(dVar.c, str2)) {
            if (str2 == null) {
                str2 = "";
            }
            dVar.c = str2;
            dVar.e = dVar.j();
            if (dVar.c.length() > 0 && dVar.h()) {
                dVar.a.s(dVar.e, "capsuleToBubble");
            }
        }
        com.heytap.log.collect.auto.d dVar2 = this.s;
        dVar2.i("seizeCapsule");
        if (!z) {
            if (this.m.isEmpty()) {
                return;
            }
            ArrayList arrayList = this.m;
            int size = arrayList.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                data = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.h == 0) {
                    break;
                } else {
                    Intrinsics.checkNotNullParameter(data, "data");
                }
            } while (!data.E);
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            if (aVar == null) {
                return;
            }
            if (Intrinsics.areEqual(aVar.a, this.n)) {
                return;
            }
        }
        this.s.L("seizeCapsule", 5000L, 0, new C0810c(this, 1));
        if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CAPSULE_STATE")) {
            dVar2.s(-1L, "seizeCapsule");
        }
    }

    public abstract boolean H(com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar);

    public final void I() {
        com.heytap.log.collect.auto.d dVar = this.s;
        for (Map.Entry entry : ((ConcurrentHashMap) dVar.c).entrySet()) {
            if ((((com.oplus.systemui.plugins.seedling.util.j) entry.getValue()).a & 2) != 2) {
                dVar.O((String) entry.getKey());
            }
        }
    }

    public final void J(int i, String str, String str2) {
        Object obj;
        String strC;
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i3);
                i3++;
            }
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, str));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = new ArrayList(I6.W(arrayList2));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            arrayList3.add(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).v);
        }
        boolean z = this.l;
        if (str2 == null) {
            strC = com.heytap.log.core.bean.b.c(str, aVar != null ? aVar.C : null, aVar != null ? Integer.valueOf(aVar.z) : null);
        } else {
            strC = str2;
        }
        kVarR.g(this.a, str, arrayList3, z, i, strC, com.oplus.systemui.plugins.seedling.notification.c.g.w(this.a).b());
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.data.repo.a
    public void a(ArrayList newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        ArrayList data = new ArrayList();
        int size = newList.size();
        int i = 0;
        while (i < size) {
            Object obj = newList.get(i);
            i++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            if (H(aVar)) {
                data.add(obj);
            } else {
                x("hide seedling " + aVar.a + " due to should show false");
            }
        }
        Intrinsics.checkNotNullParameter(data, "data");
        List listN0 = L6.n0(data, new com.heytap.log.uploader.b(4, new com.heytap.log.uploader.b(3, new com.oplus.systemui.plugins.seedling.aod.a(1))));
        if (listN0.size() > 4) {
            listN0 = listN0.subList(0, 4);
        }
        ArrayList arrayListS0 = L6.s0(listN0);
        this.h = arrayListS0;
        int size2 = arrayListS0.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayListS0.get(i2);
            i2++;
            com.oplus.systemui.plugins.seedling.capsule.data.repo.e eVar = (com.oplus.systemui.plugins.seedling.capsule.data.repo.e) ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).n;
            eVar.getClass();
            ViewSize viewSize = ViewSize.c;
            com.oplus.systemui.plugins.seedling.data.interactor.n nVar = eVar.a;
            com.oplus.systemui.plugins.livealert.lib.h hVarE = nVar.E(viewSize);
            i iVar = this.F;
            if (iVar != null) {
                com.heytap.log.appender.a aVar2 = new com.heytap.log.appender.a(eVar.b, nVar, iVar, 2);
                if (hVarE != null) {
                    hVarE.m(aVar2);
                }
            } else if (hVarE != null) {
                hVarE.m(null);
            }
        }
        x("onCapsuleListChanged:" + this.h + ", forceApplyOnce: " + this.z + ", dataPendingUntilStable: " + this.k);
        g(n(this.h), this.z && !this.k);
        if (this.z) {
            this.z = false;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.b
    public final com.oplus.systemui.plugins.seedling.common.transition.e b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new C0807p(view, view);
    }

    public final void g(final int i, boolean z) {
        if (i == 1) {
            Pair pair = com.oplus.systemui.plugins.seedling.state.c.g.z().c;
            if (Intrinsics.areEqual(pair != null ? (String) pair.c() : null, PackageNames.LAUNCHER) && com.oplus.systemui.plugins.seedling.statemachine.i.a.a.j == AnimatorSceneType.CAPSULE_DISAPPEAR) {
                com.oplus.systemui.plugins.seedling.statemachine.i.d();
            }
        }
        if (z) {
            h(i);
            return;
        }
        final int i2 = 0;
        final int i3 = 1;
        com.oplus.systemui.plugins.seedling.statemachine.i.m(new Consumer(this) { // from class: com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.d
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i4 = i;
                u uVar = this.b;
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                switch (i2) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        uVar.h(i4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        uVar.getClass();
                        uVar.x("postApply: reason=" + i4);
                        if (!uVar.i) {
                            uVar.i = true;
                            uVar.j = i4;
                            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                            com.oplus.systemui.plugins.seedling.statemachine.i.h(uVar.B);
                        }
                        break;
                }
            }
        }, new Consumer(this) { // from class: com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.d
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i4 = i;
                u uVar = this.b;
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                switch (i3) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        uVar.h(i4);
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        uVar.getClass();
                        uVar.x("postApply: reason=" + i4);
                        if (!uVar.i) {
                            uVar.i = true;
                            uVar.j = i4;
                            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                            com.oplus.systemui.plugins.seedling.statemachine.i.h(uVar.B);
                        }
                        break;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02a0  */
    public final void h(int i) {
        Object obj;
        boolean z;
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar;
        com.oplus.systemui.plugins.seedling.data.config.e eVar;
        com.oplus.systemui.plugins.seedling.data.interactor.r rVar;
        Object obj2;
        Object obj3;
        com.oplus.systemui.plugins.seedling.data.config.e eVar2;
        com.oplus.systemui.plugins.seedling.data.config.e eVar3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        boolean zAreEqual = true;
        x("applyListInternal");
        x("cancelPostApply");
        int i2 = 0;
        if (this.i) {
            this.i = false;
            this.j = 0;
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
            com.oplus.systemui.plugins.seedling.statemachine.i.k(this.B);
        }
        ArrayList arrayList = this.m;
        ArrayList removes = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj9 = arrayList.get(i3);
            i3++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj9;
            ArrayList arrayList2 = this.h;
            if (arrayList2 == null || !arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i4 = 0;
                do {
                    if (i4 < size2) {
                        obj8 = arrayList2.get(i4);
                        i4++;
                    }
                } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj8).a, aVar.a));
            }
            removes.add(obj9);
        }
        Intrinsics.checkNotNullParameter(removes, "removes");
        int size3 = removes.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj10 = removes.get(i5);
            i5++;
            this.s.i(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj10).a);
        }
        ArrayList arrayList3 = this.h;
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList3.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj11 = arrayList3.get(i6);
            i6++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj11;
            ArrayList arrayList5 = this.m;
            if (arrayList5 == null || !arrayList5.isEmpty()) {
                int size5 = arrayList5.size();
                int i7 = 0;
                do {
                    if (i7 < size5) {
                        obj7 = arrayList5.get(i7);
                        i7++;
                    }
                } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj7).a, aVar2.a));
            }
            arrayList4.add(obj11);
        }
        y(arrayList4);
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = this.m;
        int size6 = arrayList8.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj12 = arrayList8.get(i8);
            i8++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar3 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj12;
            ArrayList arrayList9 = this.h;
            int size7 = arrayList9.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size7) {
                    obj6 = null;
                    break;
                }
                Object obj13 = arrayList9.get(i9);
                i9++;
                if (Intrinsics.areEqual(aVar3.a, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj13).a)) {
                    obj6 = obj13;
                    break;
                }
            }
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar4 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj6;
            if (Intrinsics.areEqual(aVar3, aVar4) && aVar3.k != aVar4.k) {
                arrayList6.add(aVar4);
            }
            if (Intrinsics.areEqual(aVar3, aVar4) && aVar3.u != aVar4.u) {
                String str = aVar4.c;
                if (!Intrinsics.areEqual("com.oplus.pantanal.ums", str) || (Intrinsics.areEqual("com.oplus.pantanal.ums", str) && aVar4.d)) {
                    arrayList7.add(aVar4);
                }
            }
        }
        z(arrayList6, arrayList7);
        LinkedHashMap linkedHashMap = this.r;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ArrayList arrayList10 = this.h;
            int size8 = arrayList10.size();
            int i10 = 0;
            do {
                if (i10 >= size8) {
                    obj5 = null;
                    break;
                } else {
                    obj5 = arrayList10.get(i10);
                    i10++;
                }
            } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj5).a, entry.getKey()));
            if (obj5 != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMapP = kotlin.collections.a.P(linkedHashMap2);
        this.r = linkedHashMapP;
        for (Map.Entry entry2 : linkedHashMapP.entrySet()) {
            ArrayList arrayList11 = this.h;
            int size9 = arrayList11.size();
            int i11 = 0;
            do {
                if (i11 >= size9) {
                    obj4 = null;
                    break;
                } else {
                    obj4 = arrayList11.get(i11);
                    i11++;
                }
            } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj4).a, entry2.getKey()));
            com.oplus.systemui.plugins.seedling.capsule.data.model.a model = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj4;
            if (model != null) {
                B b = (B) entry2.getValue();
                b.getClass();
                Intrinsics.checkNotNullParameter(model, "model");
                b.b = model;
            }
        }
        String str2 = this.n;
        ArrayList arrayList12 = this.h;
        int size10 = arrayList12.size();
        int i12 = 0;
        do {
            if (i12 >= size10) {
                obj = null;
                break;
            } else {
                obj = arrayList12.get(i12);
                i12++;
            }
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, str2));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar5 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        String str3 = this.v;
        if (aVar5 != null || Intrinsics.areEqual(this.n, str3)) {
            if (r()) {
                int size11 = arrayList4.size();
                int i13 = 0;
                while (true) {
                    rVar = com.oplus.systemui.plugins.seedling.data.interactor.r.b;
                    if (i13 >= size11) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList4.get(i13);
                    i13++;
                    com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar6 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                    if (aVar6.e) {
                        com.oplus.systemui.plugins.seedling.data.interactor.r rVar2 = aVar6.r;
                        rVar2.getClass();
                        if (Intrinsics.areEqual(rVar2, rVar) && ((eVar3 = aVar6.s) == null || eVar3.d != 1)) {
                            break;
                        }
                    }
                }
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar7 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                if (aVar7 == null) {
                    int size12 = arrayList6.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size12) {
                            obj3 = null;
                            break;
                        }
                        obj3 = arrayList6.get(i14);
                        i14++;
                        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar8 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3;
                        if (aVar8.e) {
                            com.oplus.systemui.plugins.seedling.data.interactor.r rVar3 = aVar8.r;
                            rVar3.getClass();
                            if (Intrinsics.areEqual(rVar3, rVar) && ((eVar2 = aVar8.s) == null || eVar2.d != 1)) {
                                break;
                            }
                        }
                    }
                    aVar7 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3;
                }
                if (aVar7 != null) {
                    String str4 = this.n;
                    String str5 = aVar7.a;
                    if (Intrinsics.areEqual(str5, str4) && AbstractC0751b.b(aVar7.z)) {
                        z = true;
                    } else {
                        G(str5, aVar7.v, true, true);
                        z = false;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!arrayList4.isEmpty()) {
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar9 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) arrayList4.get(0);
                if ((aVar5 != null && aVar9.h <= aVar5.h) || Intrinsics.areEqual(this.n, str3)) {
                    String str6 = ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) arrayList4.get(0)).a;
                    String str7 = ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) arrayList4.get(0)).v;
                    com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar10 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) arrayList4.get(0);
                    G(str6, str7, (aVar5 != null && aVar10.h == aVar5.h && aVar10.i < aVar5.i) || Intrinsics.areEqual(this.n, str3), true);
                }
            }
            if (this.g.c == ContentState.d && !arrayList7.isEmpty()) {
                int size13 = arrayList7.size();
                int i15 = 0;
                while (i15 < size13) {
                    Object obj14 = arrayList7.get(i15);
                    i15++;
                    com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar11 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj14;
                    if (!aVar11.t || ((eVar = aVar11.s) != null && eVar.t == 1 && (aVar11.F & 1) == 1)) {
                        G(aVar11.a, aVar11.v, true, true);
                    }
                }
            } else if (!arrayList7.isEmpty()) {
                int size14 = arrayList7.size();
                int i16 = 0;
                while (i16 < size14) {
                    Object obj15 = arrayList7.get(i16);
                    i16++;
                    com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar12 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj15;
                    com.oplus.systemui.plugins.seedling.data.config.e eVar4 = aVar12.s;
                    if (eVar4 != null && eVar4.t == 1 && (aVar12.F & 2) == 2 && (dVar = this.t) != null) {
                        dVar.m(com.oplus.systemui.plugins.seedling.capsule.ui.model.e.c);
                    }
                }
            }
        } else {
            if (!Intrinsics.areEqual(str2, str3)) {
                if (this.h.isEmpty()) {
                    G("", "", false, true);
                } else {
                    G(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) this.h.get(0)).a, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) this.h.get(0)).v, false, true);
                }
            }
            z = false;
        }
        ArrayList arrayList13 = this.m;
        ArrayList arrayList14 = this.h;
        String str8 = this.n;
        if (arrayList13.size() == arrayList14.size()) {
            int size15 = arrayList14.size();
            int i17 = 0;
            while (true) {
                if (i17 >= size15) {
                    zAreEqual = true ^ Intrinsics.areEqual(str2, str8);
                    break;
                }
                Object obj16 = arrayList14.get(i17);
                i17++;
                int i18 = i2 + 1;
                if (i2 < 0) {
                    H6.V();
                    throw null;
                }
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar13 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj16;
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar14 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) arrayList13.get(i2);
                if (!Intrinsics.areEqual(aVar14.a, aVar13.a)) {
                    break;
                }
                View viewD = aVar14.m.d();
                View viewD2 = aVar13.m.d();
                if (viewD != viewD2) {
                    x("compareLists: content view changed, key=" + aVar13.a + ", old=" + viewD + ", new=" + viewD2);
                    break;
                }
                i2 = i18;
            }
        }
        this.m = this.h;
        if (zAreEqual || z) {
            A(i);
        }
        if (this.r.isEmpty()) {
            this.f = new com.oplus.systemui.plugins.seedling.capsule.ui.model.f(EmptyList.b, "", ContentState.b);
        }
    }

    public abstract View i(com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar);

    public final com.oplus.systemui.plugins.seedling.capsule.ui.model.f j(ContentState contentState) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.m;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a capsuleModel = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            View capsuleContentView = i(capsuleModel);
            if (capsuleContentView != null) {
                Intrinsics.checkNotNullParameter(capsuleModel, "capsuleModel");
                Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
                com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = capsuleModel.m;
                cVar.getClass();
                Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
                com.oplus.systemui.plugins.livealert.lib.h hVarF = cVar.a.F(capsuleContentView);
                Object objB = hVarF != null ? hVarF.b("getStaticBubbleImageView") : null;
                arrayList.add(new com.oplus.systemui.plugins.seedling.capsule.ui.model.g(capsuleModel.a, capsuleContentView, objB instanceof View ? (View) objB : null, capsuleModel.z, capsuleModel.e, capsuleModel.n, capsuleModel.p));
            }
        }
        return new com.oplus.systemui.plugins.seedling.capsule.ui.model.f(arrayList, this.n, contentState);
    }

    public final void k(com.heytap.log.core.bean.b action) {
        Pair pair;
        Intrinsics.checkNotNullParameter(action, "action");
        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = com.oplus.systemui.plugins.seedling.statemachine.i.a.a;
        String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
        com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
        boolean zN = false;
        boolean z = lVar != null && lVar.e == 1;
        int iHashCode = strB.hashCode();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h.r;
        if (iHashCode != -1698707520) {
            zN = iHashCode != -1596507828 ? eVar.p(this.a).n() : eVar.p(this.a).n();
        } else if (!strB.equals("INSTANT_CARD_STATE")) {
            zN = true;
        }
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "capsuleAction: " + action + ", isClickToExpansion: " + z + ", " + strB + ", isManualCardState: " + eVar.p(this.a).n(), null, 8);
        if (z && zN && (action instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.a) && ((com.oplus.systemui.plugins.seedling.capsule.ui.model.a) action).d) {
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "shouldRouteCapsuleClickAsToggle animatorStatus: " + bVar.n + ", scene: " + bVar.j + "/" + bVar.k + ", event: " + bVar.a() + "/" + bVar.g, null, 8);
            AnimatorStatus animatorStatus = bVar.n;
            int i = animatorStatus == null ? -1 : j.a[animatorStatus.ordinal()];
            if (i == 1) {
                AnimatorSceneType animatorSceneType = bVar.j;
                if (animatorSceneType == AnimatorSceneType.CAPSULE_TO_CARD || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT) {
                    Boolean bool = Boolean.TRUE;
                    pair = new Pair(bool, bool);
                } else {
                    pair = new Pair(Boolean.FALSE, Boolean.TRUE);
                }
            } else if (i != 2) {
                pair = new Pair(Boolean.FALSE, Boolean.TRUE);
            } else {
                C0822a c0822a = bVar.g;
                if ((c0822a instanceof C0829c) || (c0822a instanceof C0832f)) {
                    Boolean bool2 = Boolean.TRUE;
                    pair = new Pair(bool2, bool2);
                } else {
                    pair = new Pair(Boolean.FALSE, Boolean.TRUE);
                }
            }
        } else {
            Boolean bool3 = Boolean.FALSE;
            pair = new Pair(bool3, bool3);
        }
        final boolean zBooleanValue = ((Boolean) pair.a()).booleanValue();
        if (!((Boolean) pair.b()).booleanValue() && !Intrinsics.areEqual(strB, "CAPSULE_STATE")) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "BaseCapsuleContainerViewModel", "no dispatch: " + action + ", current state " + strB, 8);
            return;
        }
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = this.t;
        if (dVar == null || !dVar.m(action)) {
            if (this.g.c == ContentState.d && ((action instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.a) || (action instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.b))) {
                return;
            }
            final e eVar2 = new e(this, action, zBooleanValue);
            if (bVar.j != AnimatorSceneType.NONE && bVar.l) {
                eVar2.invoke(Boolean.TRUE);
            } else {
                com.oplus.systemui.plugins.seedling.statemachine.i.m(new f(0, eVar2), new Consumer() { // from class: com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.g
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        StringBuilder sb = new StringBuilder("stateMachine not stable, toggle: ");
                        boolean z2 = zBooleanValue;
                        sb.append(z2);
                        com.oplus.systemui.plugins.common.util.o.B("Capsule", "BaseCapsuleContainerViewModel", sb.toString(), 8);
                        if (z2) {
                            eVar2.invoke(Boolean.TRUE);
                        }
                    }
                });
            }
        }
    }

    public void l(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("BaseCapsuleContainerViewModel  state: ".concat(getClass().getSimpleName()));
        com.heytap.log.a.v("\tisPendingCapsule:", this.i, pw);
        com.heytap.log.a.t("\tpendingReason:", this.j, pw);
        com.heytap.log.a.v("\tisJumpingToAPP:", this.y, pw);
        pw.println("\tuiState:" + this.g + " " + this.f);
        LinkedHashMap linkedHashMap = this.r;
        StringBuilder sb = new StringBuilder("\tviewModelCache:");
        sb.append(linkedHashMap);
        pw.println(sb.toString());
        com.heytap.log.a.v("\tisPanelExpandToThreshold:", this.o, pw);
        com.heytap.log.a.v("\tdataPendingUntilStable:", this.k, pw);
    }

    public int n(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return 0;
    }

    public final void o(ContentState contentState) {
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "BaseCapsuleContainerViewModel", "capsuleState bubbleEvent: from " + this.f.c + " to " + contentState);
        StringBuilder sb = new StringBuilder("handleBubbleChanged: ContentState=");
        sb.append(contentState);
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "BaseCapsuleContainerViewModel", sb.toString());
        if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CAPSULE_STATE")) {
            com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVarJ = j(contentState);
            com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = this.f;
            this.f = this.g;
            this.g = fVarJ;
            com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_BUBBLE_CHANGE", new n(this), new k(this, fVar, 1)));
            return;
        }
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = this.t;
        if (dVar != null) {
            int i = com.oplus.systemui.plugins.seedling.capsule.strategy.d.m;
            dVar.n(contentState, false, 0);
        }
        this.f = this.g;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVarJ2 = j(contentState);
        this.g = fVarJ2;
        com.oplus.systemui.plugins.baseservice.common.d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.I(fVarJ2);
        }
    }

    public void p(String key, boolean z) {
        com.oplus.systemui.plugins.seedling.data.config.e eVar;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = null;
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "handleClick: cacheList.size = " + this.m.size() + ",key:" + key + " interrupted=" + z, null, 8);
        this.A = 1;
        if (z) {
            key = this.n;
        }
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).a, this.n)) {
                obj = obj2;
                break;
            }
        }
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        if (aVar != null && (eVar = aVar.s) != null && eVar.g != 0) {
            v(this, key);
            return;
        }
        if (aVar != null && aVar.z == 3) {
            if (this.m.size() > 1) {
                w(key);
                return;
            } else {
                v(this, key);
                return;
            }
        }
        com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
        if (lVar == null || lVar.e != 1) {
            v(this, key);
        } else {
            w(key);
        }
    }

    public void q(String key, boolean z) {
        Object obj;
        Object obj2;
        com.oplus.systemui.plugins.seedling.data.config.e eVar;
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar;
        Boolean boolA;
        Intrinsics.checkNotNullParameter(key, "key");
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "BaseCapsuleContainerViewModel", "handleLongClick: key=" + key + " interrupted=" + z);
        this.A = 2;
        if (z) {
            key = this.n;
        }
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        boolean zBooleanValue = false;
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                obj2 = null;
                break;
            } else {
                obj2 = arrayList.get(i);
                i++;
            }
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).a, this.n));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
        if (aVar != null && aVar.z == 3) {
            w(key);
            return;
        }
        com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
        if ((lVar == null || lVar.e != 1) && (aVar == null || (eVar = aVar.s) == null || eVar.g == 0)) {
            w(key);
            return;
        }
        if (Intrinsics.areEqual(key, this.n)) {
            ArrayList arrayList2 = this.m;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList2.get(i2);
                i2++;
                if (Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3).a, key)) {
                    obj = obj3;
                    break;
                }
            }
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            if (aVar2 != null && (cVar = aVar2.o) != null && (boolA = cVar.a(kotlin.collections.a.E())) != null) {
                zBooleanValue = boolA.booleanValue();
            }
            com.heytap.log.a.u("longClickNormalAction: supApp:", "Capsule", "BaseCapsuleContainerViewModel", zBooleanValue);
            if (zBooleanValue) {
                return;
            }
            w(key);
        }
    }

    public final boolean t() {
        return AbstractC0751b.a() ? this.o : com.oplus.systemui.plugins.seedling.state.q.i.D().c.c;
    }

    public final boolean u() {
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.a).i(s());
        CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
        if (capsuleContainerL == null) {
            return false;
        }
        FrameLayout miniView = capsuleContainerL.j() ? capsuleContainerL.getMiniView() : capsuleContainerL.f(capsuleContainerL.l);
        return (miniView == null || com.oplus.systemui.plugins.seedling.state.q.i.D().c.c || !miniView.isShown() || miniView.getAlpha() == 0.0f || capsuleContainerL.getAlpha() == 0.0f) ? false : true;
    }

    public final void w(String str) {
        Object obj;
        String str2;
        int i = 1;
        J(this.A, str, null);
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i3);
                i3++;
            }
        } while (!((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).g);
        if (((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj) != null) {
            com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_LONG_CLICK", new p(this), null));
        }
        ArrayList arrayList2 = this.m;
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            com.oplus.systemui.plugins.seedling.data.config.e eVar = ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).s;
            if (eVar == null || (str2 = eVar.e) == null) {
                str2 = "";
            }
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "call long click action: ".concat(str2), null, 8);
            if (str2.length() > 0) {
                Object obj3 = com.oplus.systemui.plugins.seedling.util.b.c;
                com.heytap.log.core.bean.b.q().a().post(new RunnableC0808a(this, str2, i));
            }
        }
    }

    public final void x(String str) {
        if (this.l) {
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", com.heytap.log.a.B("lockscreen ", str), null, 8);
        } else {
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", str, null, 8);
        }
    }

    public void y(ArrayList adds) {
        Intrinsics.checkNotNullParameter(adds, "adds");
        int size = adds.size();
        int i = 0;
        while (i < size) {
            Object obj = adds.get(i);
            i++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            if (!aVar.t) {
                if (aVar.B == SourceType.SOURCE_SEEDLING && aVar.x) {
                    this.s.L(aVar.a, aVar.w, 0, new C0810c(this, 2));
                }
            }
        }
    }

    public void z(ArrayList updates, ArrayList mileUpdates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        Intrinsics.checkNotNullParameter(mileUpdates, "mileUpdates");
        int size = updates.size();
        int i = 0;
        while (i < size) {
            Object obj = updates.get(i);
            i++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            if (aVar.x && !aVar.t) {
                if (aVar.B == SourceType.SOURCE_SEEDLING && Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CAPSULE_STATE")) {
                    String str = aVar.a;
                    this.s.s(aVar.w, str);
                }
            }
        }
    }
}
