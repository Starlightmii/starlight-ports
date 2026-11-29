package com.heytap.log.collect.auto;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.livealert.seedling.origin.AbstractC0018d;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.f;
import com.oplus.systemui.plugins.livealert.lib.i;
import com.oplus.systemui.plugins.livealert.lib.k;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.C0299jo;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.animatorscenes.O;
import com.oplus.systemui.plugins.seedling.animatorscenes.Z;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0793b;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0797f;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0801j;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0802k;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0803l;
import com.oplus.systemui.plugins.seedling.capsule.animation.K;
import com.oplus.systemui.plugins.seedling.capsule.animation.N;
import com.oplus.systemui.plugins.seedling.capsule.animation.q;
import com.oplus.systemui.plugins.seedling.capsule.animation.v;
import com.oplus.systemui.plugins.seedling.capsule.animation.w;
import com.oplus.systemui.plugins.seedling.capsule.animation.x;
import com.oplus.systemui.plugins.seedling.capsule.data.repo.h;
import com.oplus.systemui.plugins.seedling.capsule.ui.model.g;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.animation.AbstractC0813c;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.systemui.plugins.seedling.card.animation.C0815e;
import com.oplus.systemui.plugins.seedling.card.animation.F;
import com.oplus.systemui.plugins.seedling.card.data.repo.e;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import com.oplus.systemui.plugins.seedling.util.j;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.H;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p;
import pantanal.annotaions.EntranceTypeKt;
import pantanal.app.UIDataInterceptor;
import pantanal.app.bean.PantanalUIData;
import pantanal.internal.datachannel.CardAction;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.oplus.systemui.plugins.shared.api.b, UIDataInterceptor, InterfaceC0750a0, k, Qa, com.oplus.systemui.plugins.shared.template.animator.page.d, com.oplus.systemui.plugins.shared.template.animator.transition.a {
    public final /* synthetic */ int b;
    public Object c;
    public Object d;

    public /* synthetic */ d(int i) {
        this.b = i;
    }

    public static void h(ImageView imageView, v vVar, v vVar2, float f) {
        float f2 = vVar.a;
        float f3 = vVar2.a;
        if (f2 != f3) {
            imageView.setAlpha(o.v(f2, f3, f));
        }
        float f4 = vVar.b;
        float f5 = vVar2.b;
        if (f4 != f5) {
            imageView.setTranslationX(o.v(f4, f5, f));
        }
        float f6 = vVar.c;
        float f7 = vVar2.c;
        if (f6 == f7) {
            return;
        }
        imageView.setTranslationY(o.v(f6, f7, f));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void A(Animator animator, Bundle params) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(params, "params");
        ((com.oplus.systemui.plugins.shared.template.wrapper.impl.k) this.c).j.setTag(R.id.tag_animation, null);
    }

    public ValueAnimator B(v leftFromState, v leftToState, v rightFromState, v rightToState, C0793b properties) {
        Intrinsics.checkNotNullParameter(leftFromState, "leftFromState");
        Intrinsics.checkNotNullParameter(leftToState, "leftToState");
        Intrinsics.checkNotNullParameter(rightFromState, "rightFromState");
        Intrinsics.checkNotNullParameter(rightToState, "rightToState");
        Intrinsics.checkNotNullParameter(properties, "properties");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(properties.a);
        valueAnimatorOfFloat.setDuration(properties.b);
        valueAnimatorOfFloat.setStartDelay(properties.c);
        valueAnimatorOfFloat.addListener(new x(valueAnimatorOfFloat, this, leftFromState, rightFromState, leftToState, rightToState));
        valueAnimatorOfFloat.addUpdateListener(new w(this, leftFromState, leftToState, rightFromState, rightToState, 0));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public ValueAnimator C(q from, q to, C0793b properties) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(properties, "properties");
        CapsuleContainer capsuleContainer = (CapsuleContainer) this.c;
        int measuredWidth = capsuleContainer.getMeasuredWidth();
        int measuredHeight = capsuleContainer.getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            o.B("Capsule", "CapsuleStateAnimatorFragment", AbstractC0517rj.g(measuredWidth, measuredHeight, "getPlayAnimator: containerWidth=", " containerHeight="), 8);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(properties.a);
        valueAnimatorOfFloat.setDuration(properties.b);
        valueAnimatorOfFloat.setStartDelay(properties.c);
        valueAnimatorOfFloat.addListener(new C0299jo(9, from, this));
        valueAnimatorOfFloat.addUpdateListener(new C0803l(from, to, this, 1));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public long D() {
        Intrinsics.checkNotNullParameter("capsuleToBubble", "key");
        j jVar = (j) ((ConcurrentHashMap) this.c).get("capsuleToBubble");
        if (jVar == null || !((Handler) this.d).hasCallbacks(jVar.d)) {
            return -1L;
        }
        long jUptimeMillis = jVar.b - (SystemClock.uptimeMillis() - jVar.c);
        if (jUptimeMillis < 0) {
            return 0L;
        }
        return jUptimeMillis;
    }

    public void E() {
        n nVar = (n) this.c;
        m mVar = nVar.a;
        o.d("Track", "CapsulesRepository", com.heytap.log.a.B("capsule onHide - ", mVar.getKey()), null, 8);
        nVar.G();
        com.oplus.systemui.plugins.common.track.k.g.r().h(((h) this.d).a, nVar, 1, com.oplus.systemui.plugins.seedling.state.q.i.D().c.b, com.heytap.log.core.bean.b.c(mVar.getKey(), mVar.t().getString("componentName", ""), Integer.valueOf(nVar.i)));
    }

    public void F(boolean z) {
        n nVar = (n) this.c;
        if (nVar.L()) {
            boolean z2 = true;
            boolean z3 = nVar.n || nVar.m;
            if (z) {
                nVar.H();
            } else {
                nVar.G();
            }
            if (!nVar.n && !nVar.m) {
                z2 = false;
            }
            m mVar = nVar.a;
            o.d("Track", "CardsRepository", "instant onHide - " + mVar.getKey() + ", " + z + ", " + z3 + " & " + z2, null, 8);
            if (!z3 || z2) {
                return;
            }
            com.oplus.systemui.plugins.common.track.k.g.r().h(((e) this.d).a, nVar, 3, com.oplus.systemui.plugins.seedling.state.q.i.D().c.b, com.heytap.log.core.bean.b.c(mVar.getKey(), mVar.t().getString("componentName", ""), Integer.valueOf(nVar.i)));
        }
    }

    public boolean G(FrameLayout view, PendingIntent pi) {
        switch (this.b) {
            case 3:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(pi, "pi");
                com.oplus.systemui.livealert.classic.origin.o oVar = (com.oplus.systemui.livealert.classic.origin.o) this.d;
                return i.a((i) this.c, oVar.b, view, new ArrayList(), oVar.b.y(), pi, 32);
            default:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(pi, "pi");
                com.oplus.systemui.livealert.notification.origin.e eVar = (com.oplus.systemui.livealert.notification.origin.e) this.d;
                return i.a((i) this.c, eVar.b, view, new ArrayList(), eVar.b.y(), pi, 32);
        }
    }

    public boolean H(FrameLayout view, Intent intent) {
        switch (this.b) {
            case 3:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(intent, "intent");
                com.oplus.systemui.livealert.classic.origin.o oVar = (com.oplus.systemui.livealert.classic.origin.o) this.d;
                return i.a((i) this.c, oVar.b, view, AbstractC0324kl.B(intent), oVar.b.y(), null, 32);
            default:
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(intent, "intent");
                com.oplus.systemui.livealert.notification.origin.e eVar = (com.oplus.systemui.livealert.notification.origin.e) this.d;
                return i.a((i) this.c, eVar.b, view, AbstractC0324kl.B(intent), eVar.b.y(), null, 32);
        }
    }

    public void I() {
        n nVar = (n) this.c;
        nVar.P();
        m mVar = nVar.a;
        o.d("Track", "CapsulesRepository", com.heytap.log.a.B("capsule onShow - ", mVar.getKey()), null, 8);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
        com.oplus.systemui.plugins.common.track.k kVarR = cVar.r();
        h hVar = (h) this.d;
        kVarR.c(hVar.a, 1, mVar.getKey());
        cVar.r().j(mVar.getKey(), "seedlingShowTime", jCurrentTimeMillis);
        String strC = com.heytap.log.core.bean.b.c(mVar.getKey(), mVar.t().getString("componentName", ""), Integer.valueOf(nVar.i));
        cVar.r().d(1, hVar.a, "seeding_statusbar_state", mVar.getKey(), strC);
        cVar.r().e(hVar.a, mVar.getKey());
        Map mapN = mVar.n();
        Object obj = mapN != null ? mapN.get("milestoneMark") : null;
        if (Intrinsics.areEqual(obj instanceof String ? (String) obj : null, "")) {
            return;
        }
        cVar.r().d(1, hVar.a, "seeding_statusbar_state_milestone", mVar.getKey(), strC);
    }

    public void J(boolean z) {
        n nVar = (n) this.c;
        if (nVar.L()) {
            boolean z2 = nVar.n || nVar.m;
            if (z) {
                nVar.Q();
                nVar.G();
            } else {
                nVar.P();
                nVar.H();
            }
            m mVar = nVar.a;
            o.d("Track", "CardsRepository", "instant onShow - " + mVar.getKey() + ", " + z + ", " + z2, null, 8);
            if (z2) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
            cVar.r().c(((e) this.d).a, 3, mVar.getKey());
            cVar.r().j(mVar.getKey(), "seedlingShowTime", jCurrentTimeMillis);
        }
    }

    public void K(int i, String str) {
        ((com.heytap.log.uploader.k) this.d).i((com.heytap.log.uploader.h) this.c, i, str);
    }

    public void L(String key, long j, int i, Function1 observe) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observe, "observe");
        ((ConcurrentHashMap) this.c).put(key, new j(i, j, new com.oplus.systemui.livealert.classic.source.d(23, observe, key)));
    }

    public void M(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        com.oplus.systemui.plugins.common.util.n.a.removeCallbacksAndMessages(key);
        ((LinkedHashMap) this.c).remove(key);
        ((LinkedHashMap) this.d).remove(key);
    }

    public boolean N(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        j jVar = (j) ((ConcurrentHashMap) this.c).get(key);
        if (jVar == null) {
            return false;
        }
        return ((Handler) this.d).hasCallbacks(jVar.d);
    }

    public void O(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        o.d("Base", "TimerTaskSet", "stop task set:" + key, null, 8);
        ((Handler) this.d).removeCallbacksAndMessages(key);
    }

    public void P(com.oplus.systemui.plugins.seedling.engine.animatorengine.k fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = (com.oplus.systemui.plugins.seedling.engine.animatorengine.h) this.d;
        if (hVar.q) {
            if (((d) this.c) != null) {
                this.c = null;
            }
            hVar.o.add(fragment);
            return;
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("", true);
        hVar2.q = false;
        hVar2.o.addAll(hVar.o);
        hVar.q = true;
        ArrayList arrayList = hVar.o;
        arrayList.clear();
        arrayList.add(hVar2);
        arrayList.add(fragment);
    }

    public void Q(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        if (linkedHashMap.containsKey(key)) {
            linkedHashMap.put(key, Long.valueOf(j));
            com.oplus.systemui.plugins.common.util.n.a.removeCallbacksAndMessages(key);
            Runnable runnable = (Runnable) ((LinkedHashMap) this.d).get(key);
            if (runnable != null) {
                Long l = (Long) linkedHashMap.get(key);
                if (l != null) {
                    j = l.longValue();
                }
                com.oplus.systemui.plugins.common.util.n.b(key, j, "TimeManager", runnable);
            }
        }
    }

    public d R(com.oplus.systemui.plugins.seedling.engine.animatorengine.k fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = (com.oplus.systemui.plugins.seedling.engine.animatorengine.h) this.d;
        if (!hVar.q) {
            hVar.o.add(fragment);
            return this;
        }
        if (hVar.o.size() == 1) {
            hVar.q = false;
            hVar.o.add(fragment);
            return this;
        }
        d dVar = (d) this.c;
        if (dVar != null) {
            dVar.R(fragment);
            return this;
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("", true);
        hVar2.q = false;
        Object objRemoveLast = hVar.o.removeLast();
        Intrinsics.checkNotNullExpressionValue(objRemoveLast, "removeLast(...)");
        d dVarT = hVar2.t((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) objRemoveLast);
        dVarT.R(fragment);
        this.c = dVarT;
        hVar.o.add(hVar2);
        return this;
    }

    public void S(com.oplus.systemui.plugins.seedling.engine.animatorengine.k fragment, long j) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        R(new com.oplus.systemui.plugins.seedling.engine.animatorengine.i(fragment, j));
    }

    public void T(boolean z, AbstractC0813c abstractC0813c) {
        if (z) {
            R(abstractC0813c);
        }
    }

    public void U(com.oplus.systemui.plugins.seedling.engine.animatorengine.k kVar) {
        if (kVar != null) {
            R(kVar);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void a(Animator animator, Bundle params) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(params, "params");
        ((com.oplus.systemui.plugins.shared.template.wrapper.impl.k) this.c).j.setTag(R.id.tag_animation, animator);
        params.putInt("animObjTag", R.id.tag_animation);
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.transition.a
    public void b() {
        o.t("Template", "NormalCardWrapper", "onTransitionStart: " + ((com.oplus.systemui.plugins.shared.template.page.entity.c) this.c));
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.transition.a
    public void c(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        ((com.oplus.systemui.plugins.shared.template.wrapper.impl.h) this.d).j.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void d(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.transition.a
    public void f() {
        o.t("Template", "NormalCardWrapper", "onTransitionEnd: " + ((com.oplus.systemui.plugins.shared.template.page.entity.c) this.c));
    }

    public void g(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((PriorityBlockingQueue) this.d).add(runnable);
        try {
            ((ThreadPoolExecutor) this.c).execute(new com.oplus.systemui.plugins.seedling.data.interactor.a(3, this));
        } catch (RejectedExecutionException unused) {
            Log.w("Scheduler", "executor reject task");
        }
    }

    public void i(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((Handler) this.d).removeCallbacksAndMessages(key);
        ((ConcurrentHashMap) this.c).remove(key);
        o.d("Base", "TimerTaskSet", "delete task set:" + key, null, 8);
    }

    public void j() {
        Iterator it = ((ConcurrentHashMap) this.c).entrySet().iterator();
        while (it.hasNext()) {
            i((String) ((Map.Entry) it.next()).getKey());
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        g viewItem;
        CapsuleContainer capsuleContainerL;
        g viewItem2;
        com.oplus.systemui.plugins.seedling.engine.animatorengine.k kVarF;
        Resources resources;
        int i = 0;
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.i.e;
        long j = 200;
        View view = null;
        view = null;
        View view2 = null;
        view = null;
        int i2 = 8;
        switch (this.b) {
            case 7:
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                com.oplus.systemui.plugins.seedling.capsule.n nVar = cVar.u((Context) this.c).c;
                CapsuleContainer capsuleContainerL2 = nVar != null ? nVar.l() : null;
                CapsuleView capsuleViewF = capsuleContainerL2 != null ? capsuleContainerL2.f(capsuleContainerL2.l) : null;
                if (capsuleViewF != null && (viewItem = capsuleViewF.getViewItem()) != null) {
                    view = viewItem.b;
                }
                if (capsuleContainerL2 == null || capsuleViewF == null || view == null) {
                    o.B("StatusBar", "AppToNoneCapsuleAnimatorScene", "buildScene: capsuleController=" + nVar + " capsuleView=" + capsuleViewF, 8);
                    Unit unit = Unit.a;
                } else {
                    C0801j c0801j = new C0801j(capsuleContainerL2, capsuleViewF, view, 0);
                    hVar.f(new C0797f(capsuleContainerL2, i));
                    N n = new N(capsuleContainerL2, hVar.b, new K(StatusBarAnimationType.EXPAND_OUT, new long[]{200, 400}, 600L, 50L), false, capsuleContainerL2.getMeasuredWidth());
                    Z z = new Z(950L, 0L, 250L, (Function0) this.d);
                    d dVarT = hVar.t(c0801j);
                    dVarT.R(n);
                    dVarT.R(z);
                }
                return hVar;
            case 8:
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                com.oplus.systemui.plugins.seedling.capsule.n nVar2 = cVar.u((Context) this.c).c;
                if (nVar2 != null && (capsuleContainerL = nVar2.l()) != null) {
                    CapsuleView capsuleViewF2 = capsuleContainerL.f(capsuleContainerL.l);
                    if (capsuleViewF2 != null && (viewItem2 = capsuleViewF2.getViewItem()) != null) {
                        view2 = viewItem2.b;
                    }
                    if (capsuleViewF2 != null && view2 != null) {
                        C0802k c0802k = new C0802k(capsuleContainerL, capsuleViewF2, view2);
                        hVar2.f(new C0299jo(i2, capsuleContainerL, this));
                        hVar2.t(c0802k);
                    }
                }
                return hVar2;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar3 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("BlankShapeDisappearAnimatorScene", true);
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVar3 = (com.oplus.systemui.plugins.seedling.card.ui.model.n) this.c;
                View view3 = nVar3.c;
                if (view3 == null) {
                    o.B("CapsuleCard", "BlankShapeDisappearAnimatorScene", "smallCard == null", 8);
                } else {
                    com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVar3.e;
                    Intrinsics.checkNotNullParameter(view3, "view");
                    com.oplus.systemui.plugins.livealert.lib.h hVarF = dVar.a.F(view3);
                    Animator animatorJ = hVarF instanceof f ? ((f) hVarF).j("getAnimatorToWhite") : null;
                    o.t("CapsuleCard", "BlankShapeDisappearAnimatorScene", "buildScene: disappearToWhiteAnimator=" + animatorJ);
                    if (animatorJ != null) {
                        kVarF = new C0815e(animatorJ, 1);
                    } else {
                        j = 350;
                        kVarF = com.heytap.log.core.bean.b.K(new F(view3, 350L)).f(new X(6, this));
                    }
                    long j2 = j;
                    d dVarT2 = hVar3.t(kVarF);
                    View viewL = com.heytap.log.strategy.f.l((View) this.d);
                    if (viewL != null) {
                        Context context = viewL.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        dVarT2.R(new C0812b(viewL, 0.0f, com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f), j2, 1, (byte) 0));
                    }
                }
                return hVar3;
            default:
                CardView cardView = (CardView) this.c;
                int dimensionPixelSize = cardView.getContext().getResources().getDimensionPixelSize(R.dimen.card_middle_width);
                int dimensionPixelSize2 = cardView.getContext().getResources().getDimensionPixelSize(R.dimen.card_middle_height);
                Context context2 = cardView.getContext();
                if (context2 != null && (resources = context2.getResources()) != null) {
                    resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
                }
                com.oplus.systemui.plugins.seedling.common.transition.w wVar = (com.oplus.systemui.plugins.seedling.common.transition.w) this.d;
                if (wVar != null) {
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar4 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                    hVar4.t(new com.oplus.systemui.plugins.seedling.card.animation.x(cardView, wVar, dimensionPixelSize, dimensionPixelSize2));
                    return hVar4;
                }
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar5 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                hVar5.t(new C0812b((CardView) this.c, 1.0f, 0.0f, 100L, 0, (byte) 0)).R(new C0812b((CardView) this.c, 0.8f, 0.0f, 100L, 48));
                return hVar5;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                Object objL = ((C0294jj) this.c).l(new H(ra, (Q) this.d), continuation);
                return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
            case 21:
                Object objL2 = ((p) this.c).l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.c(ra, (com.oplus.systemui.plugins.shared.template.wrapper.impl.d) this.d), continuation);
                return objL2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL2 : Unit.a;
            case 22:
                Object objL3 = ((p) this.c).l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.g(ra, (com.oplus.systemui.plugins.shared.template.wrapper.impl.h) this.d), continuation);
                return objL3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL3 : Unit.a;
            default:
                Object objL4 = ((p) this.c).l(new com.oplus.systemui.plugins.shared.template.wrapper.impl.j(ra, (com.oplus.systemui.plugins.shared.template.wrapper.impl.k) this.d), continuation);
                return objL4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL4 : Unit.a;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void m(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // pantanal.app.UIDataInterceptor
    public boolean onReceiveUIData(PantanalUIData pantanalUiData) {
        Intrinsics.checkNotNullParameter(pantanalUiData, "pantanalUiData");
        com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.origin.d((AbstractC0018d) this.c, (com.oplus.systemui.livealert.seedling.origin.v) this.d, pantanalUiData, 2));
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.oplus.systemui.plugins.shared.api.b
    public void onStatusChanged(String str, Bundle params) {
        switch (this.b) {
            case 4:
                Intrinsics.checkNotNullParameter(params, "params");
                int iHashCode = str.hashCode();
                com.oplus.systemui.livealert.classic.origin.e eVar = ((com.oplus.systemui.livealert.classic.origin.o) this.d).b;
                k kVar = (k) this.c;
                switch (iHashCode) {
                    case -1948534917:
                        if (str.equals("StrokeColorChange") && kVar != null) {
                            kVar.m(params);
                        }
                        break;
                    case -455139192:
                        if (str.equals("SizeChangeAnimationEnd") && kVar != null) {
                            kVar.q(params);
                        }
                        break;
                    case 711009487:
                        if (str.equals("SizeChangeAnimationStart")) {
                            o.d("StatusBar", "DefaultViewWrapper", "onStatusChanged SizeChangeAnimationStart: " + params, null, 8);
                            if (kVar != null) {
                                kVar.x(params);
                            }
                            break;
                        }
                        break;
                    case 786314539:
                        if (str.equals("showMediaCardAlbumArt")) {
                            boolean z = params.getBoolean(CardAction.LIFE_CIRCLE_VALUE_SHOW);
                            for (com.oplus.systemui.plugins.livealert.lib.h hVar : eVar.j()) {
                                com.oplus.systemui.livealert.classic.origin.o oVar = hVar instanceof com.oplus.systemui.livealert.classic.origin.o ? (com.oplus.systemui.livealert.classic.origin.o) hVar : null;
                                if (oVar != null) {
                                    oVar.f.putBoolean("showMediaCardAlbumArt", z);
                                    oVar.c.p(new com.oplus.systemui.livealert.classic.origin.g(6, z));
                                }
                            }
                            break;
                        }
                        break;
                    case 814100552:
                        if (str.equals("onExtensionClick") && kVar != null) {
                            kVar.p(params);
                        }
                        break;
                    case 898544124:
                        if (str.equals("setProcessFps") && kVar != null) {
                            kVar.e(params);
                        }
                        break;
                    case 1438944937:
                        if (str.equals("resetProcessFps") && kVar != null) {
                            kVar.r(params);
                        }
                        break;
                    case 1525971815:
                        if (str.equals("onMediaIndexChanged")) {
                            int i = params.getInt("index");
                            for (com.oplus.systemui.plugins.livealert.lib.h hVar2 : eVar.j()) {
                                com.oplus.systemui.livealert.classic.origin.o oVar2 = hVar2 instanceof com.oplus.systemui.livealert.classic.origin.o ? (com.oplus.systemui.livealert.classic.origin.o) hVar2 : null;
                                if (oVar2 != null) {
                                    oVar2.f.putInt("mediaIndex", i);
                                    oVar2.c.p(new com.oplus.systemui.livealert.classic.origin.f(i, 0));
                                }
                            }
                            break;
                        }
                        break;
                    case 1984957126:
                        if (str.equals("SizeChangeAnimationProcessing") && kVar != null) {
                            kVar.d(params);
                        }
                        break;
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(params, "params");
                ((com.oplus.systemui.plugins.shared.api.b) this.d).onStatusChanged(str, params);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void p(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void q(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void s(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        j jVar = (j) ((ConcurrentHashMap) this.c).get(key);
        if (jVar == null) {
            return;
        }
        if (j > 0) {
            jVar.b = j;
        }
        Handler handler = (Handler) this.d;
        handler.removeCallbacksAndMessages(key);
        jVar.c = SystemClock.uptimeMillis();
        handler.postDelayed(jVar.d, key, jVar.b);
        o.d("Base", "TimerTaskSet", "execute task set:" + key + ", " + jVar.b, null, 8);
    }

    public void u() {
        for (Map.Entry entry : ((ConcurrentHashMap) this.c).entrySet()) {
            if ((((j) entry.getValue()).a & 1) != 1 && !N((String) entry.getKey())) {
                s(-1L, (String) entry.getKey());
            }
        }
    }

    public void w(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        j jVar = (j) ((ConcurrentHashMap) this.c).get(key);
        if (jVar == null) {
            return;
        }
        ((Handler) this.d).removeCallbacksAndMessages(key);
        com.oplus.systemui.plugins.common.util.n.a(jVar.d);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void x(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public void y() {
        if (((n) this.c).L()) {
            return;
        }
        com.oplus.systemui.plugins.seedling.notification.j jVarY = com.oplus.systemui.plugins.seedling.notification.j.w.y(((com.oplus.systemui.plugins.seedling.notification.m) this.d).a);
        if (jVarY.l) {
            jVarY.b();
            return;
        }
        List notificationinfoList = jVarY.d;
        Intrinsics.checkNotNullExpressionValue(notificationinfoList, "notificationinfoList");
        jVarY.f("onBackgroundColorChanged", notificationinfoList, false);
    }

    public String z() {
        return ((String) this.c) + File.separator + ((String) this.d);
    }

    public /* synthetic */ d(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public d() {
        this.b = 19;
        this.c = new ConcurrentHashMap();
        this.d = com.oplus.systemui.plugins.common.util.n.a;
    }

    public d(com.oplus.systemui.plugins.seedling.data.schedule.e threadFactory) {
        this.b = 16;
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        this.c = new ThreadPoolExecutor(1, 1, 60000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory);
        this.d = new PriorityBlockingQueue(1, new com.oplus.systemui.plugins.seedling.aod.a(4));
    }

    public d(ImageView leftCrescentMoon, ImageView rightCrescentMoon) {
        this.b = 10;
        Intrinsics.checkNotNullParameter(leftCrescentMoon, "leftCrescentMoon");
        Intrinsics.checkNotNullParameter(rightCrescentMoon, "rightCrescentMoon");
        this.c = leftCrescentMoon;
        this.d = rightCrescentMoon;
    }

    public d(CardView cardView, com.oplus.systemui.plugins.seedling.common.transition.w wVar) {
        this.b = 13;
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.c = cardView;
        this.d = wVar;
    }

    public d(Context context, O o) {
        this.b = 8;
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        this.d = o;
    }

    public d(Context context, Function0 function0) {
        this.b = 7;
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        this.d = function0;
    }

    public d(CapsuleContainer capsuleContainer, CapsuleView capsuleView) {
        this.b = 9;
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        this.c = capsuleContainer;
        this.d = capsuleView;
    }

    public d(com.oplus.systemui.plugins.seedling.card.ui.model.n uiState, View instantView) {
        this.b = 12;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(instantView, "instantView");
        this.c = uiState;
        this.d = instantView;
    }

    public d(com.heytap.log.uploader.k kVar, com.heytap.log.uploader.h hVar) {
        this.b = 2;
        this.d = kVar;
        this.c = hVar;
    }

    public d(com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar, com.oplus.systemui.plugins.seedling.engine.animatorengine.k fragment) {
        this.b = 15;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = hVar;
        hVar.q = true;
        hVar.o.clear();
        hVar.o.add(fragment);
    }
}
