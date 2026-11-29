package com.oplus.systemui.plugins.seedling.capsule;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.R6;
import com.oplus.systemui.plugins.r8.ViewTreeObserverOnPreDrawListenerC0627vh;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.capsule.animation.v;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainerRoot;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.FakePluginFrame;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.wrapper.view.View;
import com.oplus.wrapper.view.ViewRootImpl;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends com.oplus.systemui.plugins.seedling.base.k {
    public float A;
    public float B;
    public boolean C;
    public final Rect D;
    public final Rect E;
    public SurfaceControl F;
    public boolean G;
    public boolean H;
    public final com.oplus.systemui.plugins.baseservice.common.d I;
    public final f J;
    public final Context r;
    public CapsuleContainer s;
    public boolean t;
    public final LinkedList u;
    public AnimatorSceneType v;
    public boolean w;
    public boolean x;
    public final c y;
    public final a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context pluginContext, Context sysUiContext, CapsuleContainerRoot capsuleContainerRoot) {
        super(pluginContext, sysUiContext, capsuleContainerRoot);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(sysUiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(capsuleContainerRoot, "capsuleContainerRoot");
        this.r = sysUiContext;
        this.u = new LinkedList();
        this.v = AnimatorSceneType.NONE;
        this.x = q.i.D().b.i;
        this.y = new c(this);
        this.z = new a(0, this);
        this.A = -1.0f;
        this.B = -1.0f;
        this.D = new Rect();
        this.E = new Rect();
        this.H = true;
        this.I = new com.oplus.systemui.plugins.baseservice.common.d(7, this);
        this.J = new f(this, pluginContext.getMainExecutor());
    }

    public final void A() {
        int i = 0;
        if (this.G) {
            this.G = false;
            this.F = null;
            this.E.setEmpty();
            this.A = -1.0f;
            Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
            com.heytap.log.core.bean.b.q().a().post(new b(this, i));
        }
    }

    public final void B(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.a.getVisibility() != 0 || l().getVisibility() == 8) {
            i = 0;
        }
        if (Math.abs(n() - i) < 10) {
            return;
        }
        o(i, reason);
    }

    public final void C(String str) {
        B(l().getMeasuredWidth(), str);
    }

    public final void D() {
        ViewRootImpl viewRootImpl = new View(this.a).getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (((h) this.I.c).l().getCapsuleViewNum() <= 0 || !this.C || surfaceControl == null) {
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewController", "no need sample");
            A();
            return;
        }
        Rect rect = this.D;
        Rect rect2 = this.E;
        if (Intrinsics.areEqual(rect, rect2) && Intrinsics.areEqual(surfaceControl, this.F)) {
            return;
        }
        if (rect.isEmpty()) {
            com.oplus.systemui.plugins.common.util.o.j("Capsule", "CapsuleContainerViewController", "do not register", 8);
            A();
            return;
        }
        A();
        this.G = true;
        rect2.set(rect);
        Rect rect3 = new Rect(rect2);
        this.F = surfaceControl;
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.livealert.classic.origin.d(surfaceControl, this, rect3, 9));
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void f(int i, Rect absoluteRect, Rect seedlingRect) {
        FakePluginFrame fakePluginFrame;
        Context sysUiCtx;
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(absoluteRect, "holeRect");
        Intrinsics.checkNotNullParameter(seedlingRect, "seedlingRect");
        if (!seedlingRect.contains(absoluteRect) || i < seedlingRect.bottom) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "CapsuleContainerViewController", "onPositionChanged: sbHeight=" + i + " seedling(" + seedlingRect + ") is not contains hole(" + absoluteRect + ")!", 8);
        }
        int i2 = seedlingRect.top;
        int i3 = i - seedlingRect.bottom;
        this.a.setPadding(0, i2 > i3 ? i2 - i3 : 0, 0, i2 < i3 ? i3 - i2 : 0);
        CapsuleContainer capsuleContainerL = l();
        int iHeight = seedlingRect.height();
        int i4 = capsuleContainerL.c;
        if (i4 != iHeight) {
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainer", AbstractC0517rj.g(i4, iHeight, "onMaxHeightChanged:", " "));
            capsuleContainerL.c = iHeight;
            ArrayList arrayList = capsuleContainerL.k;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) obj;
                ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) gVar.f).c(gVar.b, capsuleContainerL.c);
            }
        }
        int i6 = absoluteRect.left;
        int i7 = absoluteRect.top;
        int i8 = seedlingRect.top;
        Rect rect = new Rect(i6, i7 - i8, absoluteRect.right, absoluteRect.bottom - i8);
        CapsuleContainer capsuleContainerL2 = l();
        capsuleContainerL2.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(absoluteRect, "absoluteRect");
        int i9 = capsuleContainerL2.d;
        int i10 = rect.top;
        if (i9 != i10 || capsuleContainerL2.e != rect.bottom) {
            capsuleContainerL2.d = i10;
            capsuleContainerL2.e = com.oplus.systemui.plugins.seedling.util.f.a ? rect.bottom - 19 : rect.bottom;
            ViewGroup.LayoutParams layoutParams = capsuleContainerL2.getMiniView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int i11 = capsuleContainerL2.e - capsuleContainerL2.d;
            layoutParams2.width = i11;
            layoutParams2.height = i11;
            capsuleContainerL2.getMiniView().setLayoutParams(layoutParams2);
        }
        Context sysUiCtx2 = ContextHandler.Companion.getInstance().getSysUiCtx();
        Integer numValueOf = null;
        Integer numValueOf2 = (sysUiCtx2 == null || (resources = sysUiCtx2.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.densityDpi);
        if (capsuleContainerL2.b != rect.width() || !Intrinsics.areEqual(numValueOf2, capsuleContainerL2.g)) {
            capsuleContainerL2.g = numValueOf2;
            int i12 = capsuleContainerL2.b;
            int iWidth = rect.width();
            Integer num = capsuleContainerL2.g;
            StringBuilder sbN = com.heytap.log.a.n("onCutoutChanged:", i12, iWidth, " ", " density");
            sbN.append(num);
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainer", sbN.toString());
            capsuleContainerL2.b = rect.width();
            ArrayList arrayList2 = capsuleContainerL2.k;
            int size2 = arrayList2.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList2.get(i13);
                i13++;
                com.oplus.systemui.plugins.seedling.capsule.ui.model.g gVar2 = (com.oplus.systemui.plugins.seedling.capsule.ui.model.g) obj2;
                ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) gVar2.f).a(capsuleContainerL2.b, gVar2.b);
            }
        }
        com.heytap.log.strategy.f.b = com.oplus.systemui.plugins.seedling.util.c.h(this.r, rect.width());
        CapsuleContainer capsuleContainerL3 = l();
        float fCenterY = absoluteRect.centerY() - seedlingRect.centerY();
        capsuleContainerL3.r = fCenterY;
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainer", "updateMoonTransitionY: " + fCenterY, null, 8);
        if (capsuleContainerL3.m == ContentState.c) {
            if (capsuleContainerL3.getLeftMoon().getVisibility() == 0) {
                capsuleContainerL3.getLeftMoon().setTranslationY(fCenterY);
            }
            if (capsuleContainerL3.getRightMoon().getVisibility() == 0) {
                capsuleContainerL3.getRightMoon().setTranslationY(fCenterY);
            }
        }
        Object obj3 = m.c;
        m mVarY = com.heytap.log.strategy.f.y();
        if (mVarY == null || (fakePluginFrame = mVarY.b) == null || (sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx()) == null) {
            return;
        }
        com.oplus.systemui.plugins.seedling.data.config.l lVar = com.oplus.systemui.plugins.seedling.data.config.l.m;
        if (lVar != null) {
            int iB = lVar.g;
            if (iB == -1) {
                iB = lVar.b();
            }
            numValueOf = Integer.valueOf(iB);
        }
        if (numValueOf != null && numValueOf.intValue() == 0 && com.oplus.systemui.plugins.seedling.util.c.j(sysUiCtx, 3)) {
            fakePluginFrame.c = com.oplus.systemui.plugins.seedling.util.c.e(sysUiCtx);
        } else {
            fakePluginFrame.c = 0;
        }
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "FakePluginFrame", "canvasTranslationX=" + fakePluginFrame.c);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void g() {
        super.g();
        l().addOnLayoutChangeListener(this.z);
        q.i.D().b(this.y);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void h() {
        super.h();
        l().removeOnLayoutChangeListener(this.z);
        q.i.D().e(this.y);
        A();
    }

    public final boolean j() {
        return this.H && l().m != ContentState.d;
    }

    public void k(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CapsuleContainerViewController  state: ");
        int i = this.f;
        int i2 = this.g;
        int i3 = this.h;
        StringBuilder sbN = com.heytap.log.a.n("\t orientation:", i, i2, ", rotation:", ", density:");
        sbN.append(i3);
        pw.println(sbN.toString());
        com.heytap.log.a.t("\t statusBarHeight:", this.m, pw);
        pw.println("\t holeRect:" + this.j);
        pw.println("\t virtualHoleRect:" + this.k);
        pw.println("\t seedlingRect:" + this.l);
        ViewGroup viewGroup = this.a;
        pw.println("\t containerView:paddingTop:" + viewGroup.getPaddingTop() + ", paddingBottom:" + viewGroup.getPaddingBottom());
        pw.println("CapsuleContainerViewController  state: ");
        pw.println("\tcurrentAnimatorSceneType: " + this.v);
        pw.println("\tisAnimatorSceneContinuity: " + this.w);
        com.heytap.log.a.t("\trootViewVis: ", viewGroup.getVisibility(), pw);
        com.heytap.log.a.v("\tsamplingEnabled: ", this.C, pw);
        pw.println("\tsamplingListenerRegistered: " + this.G);
        pw.println("\tregisteredBounds: " + this.E);
        pw.println("\tsamplingBounds: " + this.D);
        pw.println("\tcurrentMedianLuma: " + this.B);
        pw.println("\tisAnimationRequesting: " + this.t);
        CapsuleContainer capsuleContainerL = l();
        capsuleContainerL.getClass();
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CapsuleContainer  state: ");
        pw.println("    currentSize: " + capsuleContainerL.getCapsuleViewNum() + " position: " + capsuleContainerL.l);
        com.heytap.log.a.t("    blankWidth: ", capsuleContainerL.b, pw);
        com.heytap.log.a.t("    blankTop: ", capsuleContainerL.d, pw);
        com.heytap.log.a.t("    blankBottom: ", capsuleContainerL.e, pw);
        com.heytap.log.a.v("    isBlockedUpdate: ", capsuleContainerL.o, pw);
        com.heytap.log.a.v("    isBlockedAnimation: ", capsuleContainerL.p, pw);
        com.heytap.log.a.v("    isAnimating: ", capsuleContainerL.s, pw);
        pw.println("    isAnimatingContinuity: " + capsuleContainerL.t);
        int measuredWidth = capsuleContainerL.getMeasuredWidth();
        int measuredHeight = capsuleContainerL.getMeasuredHeight();
        int width = capsuleContainerL.getWidth();
        int height = capsuleContainerL.getHeight();
        int visibility = capsuleContainerL.getVisibility();
        StringBuilder sbN2 = com.heytap.log.a.n("    measureWidth: ", measuredWidth, measuredHeight, " measuredHeight: ", " width: ");
        com.heytap.log.a.x(sbN2, width, " height: ", height, " vis=");
        sbN2.append(visibility);
        pw.println(sbN2.toString());
        pw.println("    alpha: " + capsuleContainerL.getAlpha());
        CapsuleView capsuleViewF = capsuleContainerL.f(capsuleContainerL.l);
        if (capsuleViewF != null) {
            capsuleViewF.d(pw);
        } else {
            capsuleViewF = null;
        }
        pw.println("other capsuleViews:");
        int childCount = capsuleContainerL.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            android.view.View childAt = capsuleContainerL.getChildAt(i4);
            if ((childAt instanceof CapsuleView) && childAt != capsuleViewF) {
                ((CapsuleView) childAt).d(pw);
            }
        }
        pw.println("currentViewList: " + capsuleContainerL.k);
        boolean z = j.a;
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CapsuleHotAreaHelper state: ");
        pw.println("\t isToggleSupport: " + j.a);
        pw.println("\t hotArea: " + j.b);
    }

    public final CapsuleContainer l() {
        CapsuleContainer capsuleContainer = this.s;
        if (capsuleContainer != null) {
            return capsuleContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("capsuleContainer");
        return null;
    }

    public final Rect m(boolean z) {
        ViewGroup viewGroup = this.a;
        if (!z) {
            return new Rect(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = this.d.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        int height = viewGroup.getHeight();
        int i = displayMetrics.heightPixels / 2;
        return new Rect(0, i, viewGroup.getWidth(), height + i);
    }

    public abstract int n();

    public abstract void o(int i, String str);

    public final void p(String requester, Function0 done) {
        Intrinsics.checkNotNullParameter(requester, "requester");
        Intrinsics.checkNotNullParameter(done, "done");
        this.u.add(done);
        if (this.t) {
            return;
        }
        this.t = true;
        if (l().getVisibility() == 8 || !l().isAttachedToWindow()) {
            q();
            return;
        }
        if (l().isInLayout()) {
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewController", com.heytap.log.a.B("requestAnimation isInLayout! requester=", requester), null, 8);
            CapsuleContainer capsuleContainerL = l();
            ViewTreeObserverOnPreDrawListenerC0627vh.a(capsuleContainerL, new d(capsuleContainerL, this, 0));
            return;
        }
        CapsuleContainer capsuleContainerL2 = l();
        R6 block = new R6(2);
        Intrinsics.checkNotNullParameter(block, "block");
        com.oplus.systemui.plugins.seedling.engine.utils.a aVar = new com.oplus.systemui.plugins.seedling.engine.utils.a(new z(10, block, capsuleContainerL2));
        com.oplus.systemui.livealert.seedling.source.g block2 = new com.oplus.systemui.livealert.seedling.source.g(4, this);
        Intrinsics.checkNotNullParameter(block2, "block");
        aVar.b = block2;
        z block3 = new z(6, requester, this);
        Intrinsics.checkNotNullParameter(block3, "block");
        aVar.c = block3;
        aVar.b();
    }

    public final void q() {
        if (this.t) {
            this.t = false;
            LinkedList linkedList = this.u;
            LinkedList linkedList2 = new LinkedList(linkedList);
            linkedList.clear();
            while (!linkedList2.isEmpty()) {
                Function0 function0 = (Function0) linkedList2.poll();
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final void r(CapsuleView capsuleView) {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewController", "reset capsule state");
        com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem = capsuleView.getViewItem();
        android.view.View view = viewItem != null ? viewItem.b : null;
        if (view != null) {
            int measuredWidth = (l().getMeasuredWidth() - capsuleView.getMeasuredWidth()) / 2;
            int measuredHeight = (l().getMeasuredHeight() - capsuleView.getMeasuredHeight()) / 2;
            com.heytap.log.core.bean.c.g(measuredWidth, measuredHeight, capsuleView.getMeasuredWidth() + measuredWidth, capsuleView.getMeasuredHeight() + measuredHeight).a(capsuleView);
            com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 31).a(view);
            v vVarH = com.heytap.log.core.bean.c.h(2, (l().getCapsuleViewNum() > 1 || l().j()) ? 1.0f : 0.0f, 0.0f, l().j() ? l().getMoonTransitionY() : 0.0f);
            vVarH.a(l().getLeftMoon());
            vVarH.a(l().getRightMoon());
        }
    }

    public final void s(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        CapsuleView capsuleViewF = l().f(key);
        if (capsuleViewF != null) {
            r(capsuleViewF);
        }
    }

    public final void t() {
        CapsuleContainer capsuleContainerL = l();
        CapsuleView capsuleViewF = capsuleContainerL.f(capsuleContainerL.l);
        if (capsuleViewF != null) {
            r(capsuleViewF);
        }
    }

    public final void u(boolean z, boolean z2) {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewController", "setAnimatorSceneEnd: type=" + this.v + " isCancelled=" + z + " isContinuity=" + z2);
        this.v = AnimatorSceneType.NONE;
        this.w = z2;
        l().setIsAnimatorContinuity(z2);
        CapsuleContainer capsuleContainerL = l();
        if (!capsuleContainerL.isLaidOut() || capsuleContainerL.isLayoutRequested()) {
            capsuleContainerL.addOnLayoutChangeListener(new g(0, this));
        } else {
            C("animator_scene_end_on_layout");
        }
    }

    public final void v(AnimatorSceneType animatorSceneType) {
        Intrinsics.checkNotNullParameter(animatorSceneType, "animatorSceneType");
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewController", "setAnimatorSceneStart: type=" + animatorSceneType + " isAnimatorSceneContinuity=" + this.w);
        this.v = animatorSceneType;
        if (this.w) {
            this.w = false;
            CapsuleContainer capsuleContainerL = l();
            ViewTreeObserverOnPreDrawListenerC0627vh.a(capsuleContainerL, new d(capsuleContainerL, this, 1));
        }
    }

    public final void w(boolean z) {
        if (this.H != z) {
            this.H = z;
            ViewGroup mView = this.a;
            if (z) {
                Intrinsics.checkNotNullExpressionValue(mView, "mView");
                mView.animate().cancel();
                mView.setVisibility(0);
                mView.animate().alpha(1.0f).setDuration(300L).setInterpolator(com.oplus.systemui.plugins.seedling.util.g.b).withEndAction(new b(this, 1)).start();
                return;
            }
            Intrinsics.checkNotNullExpressionValue(mView, "mView");
            mView.animate().cancel();
            mView.setVisibility(0);
            mView.animate().alpha(0.0f).setDuration(300L).setInterpolator(com.oplus.systemui.plugins.seedling.util.g.a).withEndAction(new com.oplus.systemui.livealert.classic.source.d(15, mView, this)).start();
        }
    }

    public final void x() {
        l().setAlpha(0.0f);
    }

    public final void y(boolean z, boolean z2) {
        int i;
        CapsuleContainer capsuleContainerL = l();
        if (z) {
            i = 0;
        } else {
            i = z2 ? 4 : 8;
        }
        capsuleContainerL.setVisibility(i);
        if (this.v == AnimatorSceneType.NONE) {
            C("capsule_container_set_shown");
        }
    }

    public final void z(com.oplus.systemui.plugins.seedling.capsule.ui.model.f uiState, boolean z) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        l().h(uiState, z);
    }
}
