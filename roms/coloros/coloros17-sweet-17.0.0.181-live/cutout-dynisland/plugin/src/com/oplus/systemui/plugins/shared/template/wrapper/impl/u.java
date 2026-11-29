package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.r8.Zb;
import com.oplus.systemui.plugins.shared.data.parse.w;
import com.oplus.wrapper.os.Trace;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class u implements com.oplus.systemui.plugins.shared.api.c {
    public static final C0057b4 u = new C0057b4(2);
    public final Context a;
    public final Context b;
    public final Handler c;
    public final String d;
    public final kotlinx.coroutines.flow.p e;
    public Object f;
    public com.oplus.systemui.plugins.shared.template.page.entity.g g;
    public com.heytap.log.collect.auto.d h;
    public V8 i;
    public final FrameLayout j;
    public ValueAnimator k;
    public com.oplus.systemui.plugins.shared.data.model.g l;
    public final kotlinx.coroutines.flow.p m;
    public final kotlinx.coroutines.flow.p n;
    public final W7 o;
    public final W7 p;
    public int q;
    public com.oplus.systemui.plugins.shared.api.b r;
    public final com.oplus.systemui.plugins.shared.template.animator.transition.b s;
    public final r t;

    public u(Context context, Context hostContext, Handler workHandler, Bundle bundle, com.oplus.systemui.plugins.shared.data.model.g initData, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = context;
        this.b = hostContext;
        this.c = workHandler;
        this.d = name;
        this.e = AbstractC0423o8.a(new w(context).a(bundle));
        this.f = m(initData);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addOnAttachStateChangeListener(new com.oplus.systemui.livealert.classic.origin.n(7, this));
        this.j = frameLayout;
        this.l = initData;
        kotlinx.coroutines.flow.p pVarA = AbstractC0423o8.a(initData);
        this.m = pVarA;
        this.n = AbstractC0423o8.a(pVarA.getValue());
        int i = Zb.a;
        W7 w7A = AbstractC0200g8.a(new kotlinx.coroutines.android.a(workHandler, false));
        this.o = w7A;
        R8 r8 = R8.a;
        this.p = AbstractC0200g8.a(Nf.a.e);
        this.s = new com.oplus.systemui.plugins.shared.template.animator.transition.b(1, this);
        com.oplus.systemui.plugins.common.util.o.t("Template", "TransitionViewWrapper", "init currentPage:" + this.f);
        frameLayout.setLayoutParams(d());
        l();
        kotlinx.coroutines.a.d(w7A, null, new TransitionViewWrapper$1(this, null), 3);
        this.t = new r(this, 0);
    }

    @Override // com.oplus.systemui.plugins.shared.api.c
    public boolean a() {
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
        return gVar != null && gVar.a();
    }

    public final void c(com.oplus.systemui.plugins.shared.template.page.entity.g gVar) {
        FrameLayout frameLayout = this.j;
        frameLayout.removeAllViews();
        frameLayout.addView(gVar.d(), i());
        this.i = gVar.b();
    }

    public FrameLayout.LayoutParams d() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    @Override // com.oplus.systemui.plugins.shared.api.c
    public SpringAnimWrapper e(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.api.c
    public void f(com.oplus.systemui.plugins.shared.api.b statusListener) {
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        this.r = statusListener;
    }

    public abstract com.oplus.systemui.plugins.shared.template.page.entity.g g(Object obj);

    public final void h() {
        com.oplus.systemui.plugins.common.util.o.t("Template", "TransitionViewWrapper", "destroy, currentPage:" + this.g);
        this.c.postDelayed(new r(this, 1), 1000L);
        com.oplus.systemui.plugins.common.util.n.a(new r(this, 2));
    }

    public ViewGroup.LayoutParams i() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    public final EmptyList j(Bundle config) {
        Intrinsics.checkNotNullParameter(config, "config");
        com.oplus.systemui.plugins.common.util.o.t("Template", "TransitionViewWrapper", "getSpringAnimations. currentPage:" + this.g);
        com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
        if (gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.i) {
            Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.page.entity.ImmersiveCardPage");
            ((com.oplus.systemui.plugins.shared.template.page.entity.i) gVar).getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            return EmptyList.b;
        }
        if (!(gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.t)) {
            return EmptyList.b;
        }
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage");
        ((com.oplus.systemui.plugins.shared.template.page.entity.t) gVar).getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        return EmptyList.b;
    }

    public final FrameLayout k() {
        if (this.g == null) {
            l();
        }
        if (this.i == null) {
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
            this.i = gVar != null ? gVar.b() : null;
        }
        return this.j;
    }

    public final void l() {
        Object objM = m(this.l);
        this.f = objM;
        com.oplus.systemui.plugins.shared.template.page.entity.g gVarG = g(objM);
        gVarG.f();
        this.j.addView(gVarG.d(), i());
        this.g = gVarG;
        com.oplus.systemui.plugins.common.util.o.t("Template", "TransitionViewWrapper", "inflate, newPageState: " + objM + ", currentPage:" + gVarG);
    }

    public abstract Object m(com.oplus.systemui.plugins.shared.data.model.g gVar);

    public final void n() {
        com.oplus.systemui.plugins.common.util.n.a(new s(this, (com.oplus.systemui.plugins.shared.data.model.g) this.m.getValue(), 0));
    }

    @Override // com.oplus.systemui.plugins.shared.api.c
    public void notifyConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        boolean z = this.a.getResources().getBoolean(R.bool.config_qs_large_screen);
        kotlinx.coroutines.flow.p pVar = this.e;
        if (z != ((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue()).C) {
            pVar.g(com.oplus.systemui.plugins.shared.data.model.h.a((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue(), false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, z, 0, 0, false, -268435457));
        }
        int i = this.q;
        int i2 = newConfig.orientation;
        if (i != i2) {
            this.q = i2;
            com.oplus.systemui.plugins.shared.template.page.entity.g gVar = this.g;
            if ((gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.t) || (gVar instanceof com.oplus.systemui.plugins.shared.template.page.entity.l)) {
                com.oplus.systemui.plugins.shared.template.page.entity.c cVar = (com.oplus.systemui.plugins.shared.template.page.entity.c) gVar;
                if (cVar.d().isAttachedToWindow()) {
                    pVar.g(com.oplus.systemui.plugins.shared.data.model.h.a((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue(), false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, this.q, 0, false, -553648129));
                    cVar.d().post(new r(this, 3));
                }
            }
        }
        FrameLayout frameLayout = this.j;
        if (frameLayout.isAttachedToWindow()) {
            return;
        }
        frameLayout.dispatchConfigurationChanged(newConfig);
    }

    public final void o(com.oplus.systemui.plugins.shared.api.d data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.l = data.a;
        kotlinx.coroutines.flow.p pVar = this.e;
        if (((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue()).f) {
            com.oplus.systemui.plugins.common.util.o.c("Template", "TransitionViewWrapper", null, new com.oplus.systemui.livealert.seedling.source.e(this));
            return;
        }
        long j = Trace.TRACE_TAG_VIEW;
        Trace.traceBegin(j, "data update " + ((com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue()).B);
        this.m.g(data.a);
        Trace.traceEnd(j);
    }

    public final void p(Function1 transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        kotlinx.coroutines.flow.p pVar = this.e;
        com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue();
        com.oplus.systemui.plugins.shared.data.model.h hVar2 = (com.oplus.systemui.plugins.shared.data.model.h) transform.invoke(hVar);
        if (Intrinsics.areEqual(hVar2, hVar)) {
            return;
        }
        pVar.g(hVar2);
        if (!hVar.f || hVar2.f) {
            return;
        }
        this.m.g(this.l);
    }
}
