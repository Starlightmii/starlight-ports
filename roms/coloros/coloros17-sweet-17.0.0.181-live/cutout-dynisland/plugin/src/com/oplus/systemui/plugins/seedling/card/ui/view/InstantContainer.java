package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.AttachedSurfaceControl;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.O3;
import com.oplus.systemui.plugins.r8.Wj;
import com.oplus.systemui.plugins.seedling.base.m;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.model.n;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s;
import com.oplus.systemui.plugins.seedling.plugin.process.HiddenStatusIconManager;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.view.ViewRootManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class InstantContainer extends FrameLayout implements m {
    public static final /* synthetic */ int x = 0;
    public final Rect b;
    public final Rect c;
    public int d;
    public s e;
    public View f;
    public View g;
    public boolean h;
    public boolean i;
    public O3 j;
    public boolean k;
    public C0794c l;
    public n m;
    public n n;
    public final boolean o;
    public ViewRootManager p;
    public final float q;
    public k r;
    public final Matrix s;
    public final Matrix t;
    public final float[] u;
    public final g v;
    public final com.oplus.systemui.plugins.seedling.card.ui.view.touch.b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstantContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Rect();
        this.c = new Rect();
        this.o = com.oplus.systemui.plugins.common.util.a.a() || com.oplus.systemui.plugins.common.util.a.d;
        this.q = context.getResources().getDimension(R.dimen.capsule_card_shadow);
        this.s = new Matrix();
        this.t = new Matrix();
        this.u = new float[2];
        this.v = new g(1, this);
        this.w = new com.oplus.systemui.plugins.seedling.card.ui.view.touch.b(context, new Wj(this));
        q();
    }

    public static final Region d(InstantContainer instantContainer) {
        int[] iArr = new int[2];
        View view = instantContainer.g;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        int i = iArr[0];
        View view2 = instantContainer.g;
        int width = (view2 != null ? view2.getWidth() : 0) + i;
        int i2 = iArr[1];
        View view3 = instantContainer.g;
        int height = (view3 != null ? view3.getHeight() : 0) + i2;
        View view4 = instantContainer.g;
        Float fValueOf = view4 != null ? Float.valueOf(view4.getTranslationX()) : null;
        View view5 = instantContainer.g;
        Float fValueOf2 = view5 != null ? Float.valueOf(view5.getTranslationY()) : null;
        View view6 = instantContainer.g;
        Float fValueOf3 = view6 != null ? Float.valueOf(view6.getScaleX()) : null;
        View view7 = instantContainer.g;
        Float fValueOf4 = view7 != null ? Float.valueOf(view7.getScaleY()) : null;
        View view8 = instantContainer.g;
        Integer numValueOf = view8 != null ? Integer.valueOf(view8.getWidth()) : null;
        View view9 = instantContainer.g;
        Integer numValueOf2 = view9 != null ? Integer.valueOf(view9.getHeight()) : null;
        StringBuilder sb = new StringBuilder("calculateInstantTouchableRegion, translationX: ");
        sb.append(fValueOf);
        sb.append("translationY: ");
        sb.append(fValueOf2);
        sb.append("scaleX: ");
        sb.append(fValueOf3);
        sb.append("scaleY: ");
        sb.append(fValueOf4);
        sb.append("left: ");
        com.heytap.log.a.x(sb, i, " top: ", i2, " right: ");
        com.heytap.log.a.x(sb, width, " bottom: ", height, " width: ");
        sb.append(numValueOf);
        sb.append(" height: ");
        sb.append(numValueOf2);
        o.d("CapsuleCard", "InstantContainer", sb.toString(), null, 8);
        return new Region(i, i2, width, height);
    }

    private final int getSmallCardTopMargin() {
        boolean z = com.oplus.systemui.plugins.seedling.util.f.a;
        if (com.oplus.systemui.plugins.seedling.util.f.a) {
            return 0;
        }
        Rect rect = this.b;
        if (rect.width() != 0) {
            int i = this.c.top - rect.top;
            if (i < 0) {
                return 0;
            }
            return i;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC0206ge interfaceC0206ge = com.oplus.systemui.plugins.seedling.util.c.a;
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimensionPixelSize(R.dimen.offset_instant_top_margin);
    }

    public static void p(View view, Rect cropRect, float f, int i, int i2) {
        Drawable background;
        Drawable background2;
        Intrinsics.checkNotNullParameter(cropRect, "cropRect");
        if (view != null && (background2 = view.getBackground()) != null) {
            background2.setAlpha((int) ((f * i2) + ((1 - f) * i)));
        }
        if (view == null || (background = view.getBackground()) == null) {
            return;
        }
        background.setBounds(cropRect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOldUiState(n nVar) {
        this.m = nVar;
        o.d("CapsuleCard", "InstantContainer", "setOldUiState: " + nVar, null, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUiState(n nVar) {
        if (Intrinsics.areEqual(this.n, nVar)) {
            return;
        }
        n nVar2 = this.n;
        if (nVar2 != null) {
            nVar2.e.l(nVar2.c, null);
        }
        this.n = nVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void a(boolean z) {
        o.t("Capsule", "InstantContainer", "blockAnimation " + z + ":" + this.n);
        h(this.n, z);
        if (Intrinsics.areEqual(this.m, this.n)) {
            return;
        }
        h(this.m, z);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void b(float f) {
    }

    @Override // com.oplus.systemui.plugins.seedling.base.m
    public final void c(boolean z) {
        n nVar;
        o.t("Capsule", "InstantContainer", "blockUpdateView " + z + ": " + this.n);
        n nVar2 = this.n;
        if (nVar2 != null) {
            this.h = z;
            com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVar2.e;
            dVar.a(nVar2.c, z);
            dVar.a(nVar2.d, z);
        }
        if (Intrinsics.areEqual(this.m, this.n) || (nVar = this.m) == null) {
            return;
        }
        this.h = z;
        com.oplus.systemui.plugins.seedling.card.data.repo.d dVar2 = nVar.e;
        dVar2.a(nVar.c, z);
        dVar2.a(nVar.d, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        k kVar;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (l() && (view = this.g) != null && view.getWidth() > 0 && view.getHeight() > 0 && (kVar = this.r) != null) {
            kVar.g(view.getWidth(), view.getHeight());
            int iSave = canvas.save();
            try {
                canvas.translate(view.getLeft(), view.getTop());
                Matrix matrix = this.s;
                matrix.set(view.getMatrix());
                canvas.concat(matrix);
                kVar.b(canvas, view.getWidth(), view.getHeight());
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        View view;
        k kVar;
        View view2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (l() && (view2 = this.g) != null) {
            if (ev.getAction() == 0) {
                this.k = false;
            }
            this.w.b(view2, ev);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (l() && ev.getActionMasked() == 0 && (view = this.g) != null && (kVar = this.r) != null) {
            m(view, ev, kVar);
        }
        return zDispatchTouchEvent;
    }

    public final void g() {
        o.d("CapsuleCard", "InstantContainer", "appearResetState, instantView: " + this.g, null, 8);
        View view = this.g;
        if (view != null) {
            view.setClipToOutline(false);
            view.invalidateOutline();
            view.setOutlineProvider(new com.oplus.systemui.plugins.common.util.j(null, com.oplus.systemui.plugins.seedling.util.c.f()));
            Drawable background = view.getBackground();
            if (background != null) {
                background.setAlpha(255);
            }
            Drawable background2 = view.getBackground();
            if (background2 != null) {
                background2.setBounds(new Rect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight()));
            }
        }
    }

    public final C0794c getAnimatorState() {
        return this.l;
    }

    public final View getInstantView() {
        return this.g;
    }

    public final View getOldInstantView() {
        return this.f;
    }

    public final n getOldUiState() {
        return this.m;
    }

    public List<String> getShowingKeyList() {
        ArrayList arrayList = new ArrayList();
        n nVar = this.n;
        if (nVar != null) {
            arrayList.add(nVar.a);
        }
        return arrayList;
    }

    public final n getUiState() {
        return this.n;
    }

    public final void h(n nVar, boolean z) {
        if (nVar != null) {
            o.d("Capsule", "InstantContainer", "blockAnimationForUiState " + z + ": " + this.n, null, 8);
            this.i = z;
            com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVar.e;
            dVar.h(nVar.c, z ^ true);
            dVar.h(nVar.d, z ^ true);
        }
    }

    public final void i() {
        View viewL;
        o.d("CapsuleCard", "InstantContainer", "disappearResetInstantViewState uiState：" + this.n, null, 8);
        n nVar = this.n;
        if (nVar != null) {
            if (nVar.b) {
                View view = this.g;
                viewL = view != null ? com.heytap.log.strategy.f.l(view) : null;
            } else {
                View view2 = this.g;
                if (view2 == null) {
                    view2 = nVar.c;
                }
                viewL = view2 != null ? com.heytap.log.strategy.f.l(view2) : null;
                View view3 = nVar.d;
                if (view3 != null) {
                    view3.setAlpha(0.0f);
                    view3.setScaleX(1.0f);
                    view3.setScaleY(1.0f);
                    view3.setTranslationX(0.0f);
                    view3.setTranslationY(0.0f);
                    Drawable foreground = view3.getForeground();
                    if (foreground != null) {
                        foreground.setAlpha(0);
                    }
                }
            }
            o.d("CapsuleCard", "InstantContainer", "blurView ：" + viewL, null, 8);
            if (viewL != null) {
                viewL.setRenderEffect(null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        n();
        return super.invalidateChildInParent(iArr, rect);
    }

    public final void j() {
        View view;
        o.d("CapsuleCard", "InstantContainer", "disappearResetInstantViewState uiState：" + this.n, null, 8);
        s();
        setScaleX(1.0f);
        setScaleY(1.0f);
        setTranslationY(0.0f);
        setAlpha(1.0f);
        View view2 = this.g;
        if (view2 != null) {
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            view2.setTranslationY(0.0f);
            View viewL = com.heytap.log.strategy.f.l(view2);
            if (viewL != null) {
                viewL.setRenderEffect(null);
            }
        }
        n nVar = this.n;
        if (nVar == null || !nVar.b || (view = this.g) == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background != null) {
            background.setAlpha(255);
        }
        Drawable background2 = view.getBackground();
        if (background2 != null) {
            background2.setBounds(new Rect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight()));
        }
        Drawable foreground = view.getForeground();
        if (foreground != null) {
            foreground.setAlpha(0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k(n nVar, boolean z, boolean z2) {
        int iB;
        ObjectAnimator objectAnimator;
        o.d("CapsuleCard", "InstantContainer", "handleUiStateChanged: " + this.m + " --> " + nVar + ", keepCurrent: " + z + " immediatelyHide: " + z2, null, 8);
        if (nVar == null) {
            removeAllViews();
            return;
        }
        n nVar2 = this.n;
        if (nVar2 != null) {
            o.t("CapsuleCard", "InstantContainer", "updateInstantContainerView, keepCurrent: " + z + ".");
            boolean z3 = nVar2.b;
            View view = nVar2.d;
            View view2 = nVar2.c;
            if (!z) {
                int childCount = getChildCount();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (z3 && view != null && !Intrinsics.areEqual(childAt, view)) {
                        Intrinsics.checkNotNull(childAt);
                        arrayList.add(childAt);
                    }
                    if ((!z3 || view == null) && !Intrinsics.areEqual(childAt, view2)) {
                        Intrinsics.checkNotNull(childAt);
                        arrayList.add(childAt);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    removeView((View) obj);
                }
            }
            this.f = this.g;
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = q.i;
            com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVar2.e;
            if (z3 && view != null) {
                if (!view.isAttachedToWindow()) {
                    view.addOnAttachStateChangeListener(new i(nVar2, 0));
                }
                ViewParent parent = view.getParent();
                if (!Intrinsics.areEqual(parent, this) && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(view);
                }
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(com.oplus.systemui.plugins.seedling.util.c.c(context, displayMetrics.widthPixels, displayMetrics.heightPixels), -2);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.oplus.systemui.plugins.seedling.card.window.i iVarS = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context2, null);
                if (iVarS.k()) {
                    iB = getContext().getResources().getDimensionPixelSize(R.dimen.offset_between_status_bar_and_card);
                } else {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    iB = com.oplus.systemui.plugins.seedling.util.c.b(context3);
                }
                layoutParams.topMargin = iB;
                layoutParams.gravity = 1;
                if (Intrinsics.areEqual(parent, this)) {
                    view.setLayoutParams(layoutParams);
                } else {
                    e eVar2 = iVarS.g;
                    if (eVar2 == null || (objectAnimator = eVar2.k) == null || !objectAnimator.isRunning()) {
                        addView(view, layoutParams);
                    } else {
                        addView(view);
                    }
                }
                if (!Intrinsics.areEqual(this.g, view)) {
                    r(view, true);
                }
                this.g = view;
                u();
                HiddenStatusIconManager.Companion.getInstance().notifyHideStatusBarIcon(false, nVar2.a);
                n nVar3 = this.n;
                dVar.g(nVar3 != null ? nVar3.d : null, eVar.D().c());
            } else if (view2 != null) {
                k kVar = this.r;
                if (kVar != null) {
                    kVar.f();
                }
                Rect rect = this.b;
                o.t("CapsuleCard", "InstantContainer", AbstractC0517rj.g(rect.width(), this.d, "blankWidth: ", " maxHeight="));
                view2.setOnTouchListener(new com.oplus.systemui.plugins.seedling.card.ui.adapter.a(1, view2, this));
                if (rect.width() != 0) {
                    n nVar4 = this.n;
                    dVar.j(nVar4 != null ? nVar4.c : null, this.d);
                    dVar.c(rect.width(), view2);
                    n nVar5 = this.n;
                    dVar.b(nVar5 != null ? nVar5.c : null, rect);
                    n nVar6 = this.n;
                    dVar.g(nVar6 != null ? nVar6.c : null, eVar.D().c());
                }
                if (!view2.isAttachedToWindow()) {
                    view2.addOnAttachStateChangeListener(new i(nVar2, 1));
                }
                ViewParent parent2 = view2.getParent();
                if (!Intrinsics.areEqual(parent2, this) && (parent2 instanceof ViewGroup)) {
                    ((ViewGroup) parent2).removeView(view2);
                }
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.topMargin = getSmallCardTopMargin();
                layoutParams2.gravity = 1;
                if (Intrinsics.areEqual(parent2, this)) {
                    view2.setLayoutParams(layoutParams2);
                } else {
                    addView(view2, layoutParams2);
                }
                this.g = view2;
                dVar.l(view2, new j(this, nVar2));
                r(view2, false);
                u();
            } else {
                o.j("Origin", "InstantContainer", "no valid seedling card", 8);
            }
            setElevation(this.q);
        }
    }

    public final boolean l() {
        n nVar = this.n;
        if (nVar == null || !nVar.b) {
            return false;
        }
        return ((nVar != null ? nVar.d : null) == null || getChildCount() == 0) ? false : true;
    }

    public final void m(View view, MotionEvent motionEvent, k kVar) {
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            kVar.g(view.getWidth(), view.getHeight());
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float x2 = motionEvent.getX() - view.getLeft();
        float[] fArr = this.u;
        fArr[0] = x2;
        fArr[1] = motionEvent.getY() - view.getTop();
        Matrix matrix = this.s;
        matrix.set(view.getMatrix());
        Matrix matrix2 = this.t;
        if (matrix.invert(matrix2)) {
            matrix2.mapPoints(fArr);
        }
        motionEventObtain.setLocation(fArr[0], fArr[1]);
        Intrinsics.checkNotNull(motionEventObtain);
        kVar.c(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final void n() {
        SeedlingPlugin.IStub iStub;
        s sVar = this.e;
        if (sVar != null) {
            Intrinsics.checkNotNullParameter(this, "view");
            try {
                if (!q.i.D().c() || (iStub = sVar.k) == null) {
                    return;
                }
                iStub.requestScreenState(this, 3);
            } catch (Exception unused) {
                o.B("Capsule", "InstantViewModel", "no requestScreenState function.", 8);
            }
        }
    }

    public final void o() {
        k kVar = this.r;
        if (kVar != null) {
            kVar.f();
        }
        setScaleX(1.0f);
        setScaleY(1.0f);
        setTranslationY(0.0f);
        setAlpha(1.0f);
        setClipToOutline(false);
        invalidateOutline();
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.oplus.systemui.plugins.seedling.state.g.f.A().d(this.v);
        q();
        k kVar = this.r;
        this.w.o = kVar != null ? new h(this) : null;
        if (kVar != null) {
            kVar.d(this);
        }
        k kVar2 = this.r;
        if (kVar2 != null) {
            kVar2.g(getWidth(), getHeight());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View child, View target) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        n();
        super.onDescendantInvalidated(child, target);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        com.oplus.systemui.plugins.seedling.state.g.f.A().e(this.v);
        this.w.o = null;
        k kVar = this.r;
        if (kVar != null) {
            kVar.e();
        }
        o.d("Origin", "InstantContainer", "onDetachedFromWindow:", null, 8);
        n nVar = this.n;
        if (nVar != null) {
            nVar.e.l(nVar.c, null);
        }
        n nVar2 = this.n;
        if (nVar2 != null && nVar2.c != null) {
            HiddenStatusIconManager.Companion.getInstance().notifyHideStatusBarIcon(false, nVar2.a);
        }
        setUiState(null);
        this.m = null;
        this.g = null;
        this.f = null;
        this.p = null;
        this.j = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!l()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        View view = this.g;
        com.oplus.systemui.plugins.seedling.card.ui.view.touch.b bVar = this.w;
        WeakReference weakReference = bVar.f;
        if (Intrinsics.areEqual(view, weakReference != null ? (View) weakReference.get() : null)) {
            return bVar.l;
        }
        return false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        k kVar;
        super.onSizeChanged(i, i2, i3, i4);
        View view = this.g;
        if (!l() || view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || (kVar = this.r) == null) {
            return;
        }
        kVar.g(view.getWidth(), view.getHeight());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!l()) {
            return super.onTouchEvent(event);
        }
        if (event.getAction() == 0) {
            this.k = true;
        }
        return true;
    }

    public final void q() {
        int i = com.oplus.systemui.plugins.seedling.state.g.f.A().c & 2;
        com.oplus.systemui.plugins.seedling.card.ui.view.touch.b bVar = this.w;
        if (i == 0) {
            k kVar = this.r;
            if (kVar != null) {
                kVar.e();
            }
            this.r = null;
            bVar.o = null;
            invalidate();
            return;
        }
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.r = new k(context, "InstantContainer");
        bVar.o = new h(this);
        if (isAttachedToWindow()) {
            k kVar2 = this.r;
            if (kVar2 != null) {
                kVar2.d(this);
            }
            k kVar3 = this.r;
            if (kVar3 != null) {
                kVar3.g(getWidth(), getHeight());
            }
        }
    }

    public final void r(View view, boolean z) {
        o.j("Origin", "InstantContainer", "updateFeedbackHelper", 8);
        O3 o3 = new O3(view);
        if (!z) {
            o3.g = 0.98f;
        }
        o3.e = z ? 8 : 0;
        o3.y = z;
        this.j = o3;
    }

    public final void s() {
        int iB;
        n nVar = this.n;
        if (nVar != null) {
            if (nVar.b && nVar.d != null) {
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(com.oplus.systemui.plugins.seedling.util.c.c(context, displayMetrics.widthPixels, displayMetrics.heightPixels), -2);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (com.oplus.systemui.plugins.seedling.card.window.i.o.s(context2, null).k()) {
                    iB = getContext().getResources().getDimensionPixelSize(R.dimen.offset_between_status_bar_and_card);
                } else {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    iB = com.oplus.systemui.plugins.seedling.util.c.b(context3);
                }
                layoutParams.topMargin = iB;
                layoutParams.gravity = 1;
                View view = this.g;
                if (view != null) {
                    view.setLayoutParams(layoutParams);
                }
                o.t("CapsuleCard", "InstantContainer", "updateInstantContainerLpForLargeCard topMargin:" + layoutParams.topMargin);
            } else if (nVar.c != null) {
                t();
            }
        }
        u();
    }

    public final void setAnimatorState(C0794c c0794c) {
        this.l = c0794c;
    }

    public void setShouldBlockVisibilityChanges(boolean z) {
    }

    public final void t() {
        Rect rect = this.b;
        if (rect.width() != 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = getSmallCardTopMargin();
            layoutParams.gravity = 1;
            View view = this.g;
            if (view != null) {
                view.setLayoutParams(layoutParams);
            }
            o.t("CapsuleCard", "InstantContainer", AbstractC0517rj.g(this.c.top, rect.top, "updateInstantContainerLpByHole topMargin:", " - "));
        }
    }

    public final void u() {
        View view = this.g;
        if (view != null) {
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new com.oplus.systemui.plugins.seedling.capsule.g(1, this));
                return;
            }
            o.t("CapsuleCard", "InstantContainer", "setTouchableRegion.");
            AttachedSurfaceControl rootSurfaceControl = getRootSurfaceControl();
            if (rootSurfaceControl != null) {
                rootSurfaceControl.setTouchableRegion(d(this));
            }
            n nVar = this.n;
            if (nVar == null || !nVar.b || nVar.d == null) {
                return;
            }
            o.t("CapsuleCard", "InstantContainer", "setBackground.");
            if (this.o) {
                this.p = new ViewRootManager(this.g);
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            new com.heytap.log.nx.obus.a(context, 3).b(this.g, this.p);
        }
    }
}
