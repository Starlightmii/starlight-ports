package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.seedling.capsule.animation.w;
import com.oplus.wrapper.os.Trace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ u c;
    public final /* synthetic */ com.oplus.systemui.plugins.shared.data.model.g d;

    public /* synthetic */ s(u uVar, com.oplus.systemui.plugins.shared.data.model.g gVar, int i) {
        this.b = i;
        this.c = uVar;
        this.d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        com.oplus.systemui.plugins.shared.data.model.g gVar = this.d;
        switch (this.b) {
            case 0:
                u uVar = this.c;
                uVar.j.removeAllViews();
                com.oplus.systemui.plugins.shared.template.page.entity.g gVar2 = uVar.g;
                if (gVar2 != null) {
                    gVar2.dispose();
                }
                uVar.n.g(gVar);
                kotlinx.coroutines.flow.p pVar = uVar.e;
                com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) pVar.getValue();
                Context context = uVar.a;
                pVar.g(com.oplus.systemui.plugins.shared.data.model.h.a(hVar, false, false, false, null, 0.0f, false, false, false, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, context.getResources().getBoolean(R.bool.config_qs_large_screen), context.getResources().getConfiguration().orientation, 0, false, -805306369));
                uVar.l();
                com.oplus.systemui.plugins.shared.template.page.entity.g gVar3 = uVar.g;
                uVar.i = gVar3 != null ? gVar3.b() : null;
                break;
            default:
                u uVar2 = this.c;
                Object objM = uVar2.m(gVar);
                kotlinx.coroutines.flow.p pVar2 = uVar2.e;
                String str = "updatePageState " + ((com.oplus.systemui.plugins.shared.data.model.h) pVar2.getValue()).B + " " + uVar2.f + "->" + objM;
                com.oplus.systemui.plugins.common.util.o.d("Template", "TransitionViewWrapper", str, null, 8);
                Trace.traceBegin(Trace.TRACE_TAG_VIEW, str);
                boolean zAreEqual = Intrinsics.areEqual(objM, uVar2.f);
                FrameLayout frameLayout = uVar2.j;
                kotlinx.coroutines.flow.p pVar3 = uVar2.n;
                if (zAreEqual) {
                    pVar3.g(gVar);
                } else {
                    uVar2.f = objM;
                    com.oplus.systemui.plugins.shared.template.page.entity.g gVar4 = uVar2.g;
                    if (gVar4 != null) {
                        gVar4.dispose();
                    }
                    pVar3.g(gVar);
                    com.oplus.systemui.plugins.shared.template.page.entity.g gVarG = uVar2.g(objM);
                    gVarG.f();
                    com.oplus.systemui.plugins.shared.template.page.entity.g gVar5 = uVar2.g;
                    uVar2.g = gVarG;
                    ValueAnimator valueAnimator2 = uVar2.k;
                    if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = uVar2.k) != null) {
                        valueAnimator.cancel();
                    }
                    if (gVar5 == null || ((com.oplus.systemui.plugins.shared.data.model.h) pVar2.getValue()).i || !((com.oplus.systemui.plugins.shared.data.model.h) pVar2.getValue()).g || !frameLayout.isShown()) {
                        uVar2.c(gVarG);
                    } else {
                        Ref.IntRef intRef = new Ref.IntRef();
                        Ref.IntRef intRef2 = new Ref.IntRef();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(300L);
                        valueAnimatorOfFloat.setInterpolator(u.u);
                        valueAnimatorOfFloat.addUpdateListener(new w(gVar5, gVarG, intRef, intRef2, uVar2, 1));
                        valueAnimatorOfFloat.addListener(new t(intRef, gVar5, intRef2, gVarG, uVar2));
                        uVar2.k = valueAnimatorOfFloat;
                        frameLayout.removeAllViews();
                        frameLayout.addView(gVar5.d(), uVar2.i());
                        frameLayout.addView(gVarG.d(), uVar2.i());
                        Iterator it = gVarG.g().entrySet().iterator();
                        while (it.hasNext()) {
                            com.oplus.systemui.plugins.shared.template.section.entity.w wVar = (com.oplus.systemui.plugins.shared.template.section.entity.w) ((Map.Entry) it.next()).getValue();
                            if (wVar != null) {
                                wVar.f();
                            }
                        }
                        ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
                        com.oplus.systemui.plugins.shared.template.animator.transition.b bVar = uVar2.s;
                        viewTreeObserver.removeOnPreDrawListener(bVar);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(bVar);
                    }
                }
                Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                r rVar = uVar2.t;
                frameLayout.removeCallbacks(rVar);
                frameLayout.setTag("cardViewLayoutAnimatorSupport");
                frameLayout.post(rVar);
                break;
        }
    }
}
