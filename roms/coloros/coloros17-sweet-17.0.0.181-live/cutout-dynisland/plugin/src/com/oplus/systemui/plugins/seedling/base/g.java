package com.oplus.systemui.plugins.seedling.base;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.window.SurfaceSyncGroup;
import com.oplus.graphics.OplusBlurManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.plugins.common.util.q;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.common.transition.r;
import com.oplus.systemui.plugins.seedling.common.transition.s;
import com.oplus.systemui.plugins.seedling.common.transition.t;
import com.oplus.systemui.plugins.seedling.common.transition.u;
import com.oplus.systemui.plugins.seedling.common.transition.v;
import com.oplus.systemui.plugins.seedling.common.transition.w;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.o;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.view.OplusRenderNodeAnimator;
import com.oplus.wrapper.util.MathUtils;
import com.oplus.wrapper.view.RemoteAnimationTarget;
import com.oplus.wrapper.view.SyncRtSurfaceTransactionApplier;
import com.oplus.wrapper.view.ViewRootImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public static final long w = com.oplus.systemui.plugins.seedling.common.transition.j.d.a - 266;
    public static final PorterDuffXfermode x = new PorterDuffXfermode(PorterDuff.Mode.SRC);
    public static final PathInterpolator y = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
    public static final PathInterpolator z = new PathInterpolator(0.2f, 0.0f, 1.0f, 1.0f);
    public final u d;
    public final com.oplus.systemui.plugins.seedling.common.transition.e e;
    public final View f;
    public final RemoteAnimationTarget g;
    public final RemoteAnimationTarget h;
    public final ArrayList i;
    public final t j;
    public final t k;
    public final Integer l;
    public final com.oplus.systemui.plugins.seedling.common.transition.c m;
    public final s n;
    public final AtomicBoolean o;
    public final Matrix p;
    public final float[] q;
    public final Matrix r;
    public final Rect s;
    public final RectF t;
    public final int[] u;
    public final float[] v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(w windowData, u timings) {
        super("BaseWindowFragment");
        Intrinsics.checkNotNullParameter(windowData, "windowData");
        Intrinsics.checkNotNullParameter(timings, "timings");
        this.d = timings;
        new LinkedHashSet();
        com.oplus.systemui.plugins.seedling.common.transition.e eVar = windowData.a;
        this.e = eVar;
        this.f = eVar.e();
        this.g = windowData.b;
        this.h = windowData.c;
        this.i = windowData.d;
        Pair pair = windowData.e;
        this.j = (t) pair.c();
        this.k = (t) pair.d();
        this.l = windowData.f;
        this.m = windowData.g;
        this.n = com.oplus.systemui.plugins.seedling.common.transition.j.e;
        this.o = new AtomicBoolean(false);
        this.p = new Matrix();
        this.q = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.t = new RectF();
        this.u = new int[2];
        this.v = new float[8];
        BaseWindowFragment$AlignType baseWindowFragment$AlignType = BaseWindowFragment$AlignType.b;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, android.view.ViewGroup] */
    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(o context) {
        ?? r15;
        ValueAnimator valueAnimator;
        final boolean z2 = false;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.common.transition.e eVar = this.e;
        ViewGroup transitionContainer = eVar.e();
        Intrinsics.checkNotNullParameter(transitionContainer, "transitionContainer");
        t endState = this.k;
        Intrinsics.checkNotNullParameter(endState, "endState");
        int[] iArr = new int[2];
        transitionContainer.getLocationOnScreen(iArr);
        int i = endState.a;
        int i2 = iArr[1];
        if (i > i2 || endState.b < transitionContainer.getHeight() + i2) {
            r15 = false;
        } else {
            int i3 = endState.c;
            int i4 = iArr[0];
            if (i3 > i4 || endState.d < transitionContainer.getWidth() + i4) {
                r15 = false;
            } else {
                r15 = true;
            }
        }
        t tVar = this.j;
        final t tVarA = tVar.a();
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        u uVar = this.d;
        valueAnimatorOfFloat.setDuration(uVar.a);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addListener(new e(this));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.systemui.plugins.seedling.base.d
            /* JADX WARN: Code duplicated, block: B:37:0x0158  */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                long frameNumber;
                float f;
                View view;
                long j;
                ViewRootImpl viewRootImplD;
                float f2;
                float f3;
                float f4;
                float fConstrain;
                boolean z3;
                Intrinsics.checkNotNullParameter(animation, "animation");
                float animatedFraction = animation.getAnimatedFraction();
                g gVar = this.a;
                t tVar2 = gVar.j;
                t tVar3 = tVarA;
                gVar.k(tVar3, animatedFraction, tVar2, gVar.k);
                gVar.j(gVar.j, animatedFraction, tVar3);
                boolean z4 = z2;
                if (z4) {
                    Animator animator = valueAnimatorOfFloat;
                    Intrinsics.checkNotNull(animator);
                    int i5 = com.oplus.systemui.plugins.common.util.a.a;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    frameNumber = OplusRenderNodeAnimator.getFrameNumber(animator);
                } else {
                    frameNumber = 0;
                }
                float f5 = tVar3.k;
                View view2 = gVar.f;
                ViewRootImpl viewRootImplD2 = com.heytap.log.strategy.f.D(view2);
                Matrix matrix = gVar.p;
                Rect rect = gVar.s;
                long j2 = 0;
                RemoteAnimationTarget remoteAnimationTarget = gVar.g;
                if (viewRootImplD2 == null || !remoteAnimationTarget.getLeash().isValid()) {
                    f = animatedFraction;
                    view = view2;
                    j = frameNumber;
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "BaseWindowFragment", "applyStateToWindow fail. viewRootImpl = " + viewRootImplD2 + ", isLeashValid = " + remoteAnimationTarget.getLeash().isValid());
                } else {
                    f = animatedFraction;
                    Rect screenSpaceBounds = remoteAnimationTarget.getScreenSpaceBounds();
                    int i6 = screenSpaceBounds.left;
                    int i7 = screenSpaceBounds.right;
                    float f6 = (i6 + i7) / 2.0f;
                    view = view2;
                    int i8 = screenSpaceBounds.top;
                    int i9 = screenSpaceBounds.bottom;
                    float f7 = (i8 + i9) / 2.0f;
                    int i10 = i7 - i6;
                    int i11 = i9 - i8;
                    if (i10 == 0 || i11 == 0) {
                        j = frameNumber;
                        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "BaseWindowFragment", "applyStateToWindow fail. Window size is invalid.");
                    } else {
                        long j3 = frameNumber;
                        float f8 = i11;
                        float fMax = Math.max(tVar3.e() / i10, tVar3.d() / f8);
                        matrix.reset();
                        matrix.setScale(fMax, fMax, f6, f7);
                        float f9 = f8 * fMax;
                        float fB = tVar3.b() - f6;
                        float f10 = ((f9 - f8) / 2.0f) + (tVar3.a - screenSpaceBounds.top);
                        float fD = f9 - tVar3.d();
                        int iOrdinal = gVar.i().ordinal();
                        if (iOrdinal == 0) {
                            fD = 0.0f;
                        } else if (iOrdinal == 1) {
                            fD /= 2.0f;
                        } else if (iOrdinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        matrix.postTranslate(fB, f10 - fD);
                        float f11 = tVar3.c - screenSpaceBounds.left;
                        float f12 = tVar3.a - screenSpaceBounds.top;
                        RectF rectF = gVar.t;
                        rectF.set(f11, f12, tVar3.e() + f11, tVar3.d() + f12);
                        Matrix matrix2 = gVar.r;
                        matrix.invert(matrix2);
                        matrix2.mapRect(rectF);
                        rect.set(AbstractC0594uc.z(rectF.left), AbstractC0594uc.z(rectF.top), AbstractC0594uc.z(rectF.right), AbstractC0594uc.z(rectF.bottom));
                        AtomicBoolean atomicBoolean = gVar.o;
                        boolean z5 = atomicBoolean.get();
                        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = r.j;
                        if (!z5) {
                            r rVarT = eVar2.t();
                            SurfaceControl leash = remoteAnimationTarget.getLeash();
                            if (leash != null) {
                                v vVar = (v) rVarT.f.get(leash);
                                z3 = (vVar != null ? vVar.i : null) != null;
                            }
                        }
                        float fMax2 = Math.max(tVar3.e, tVar3.f) / fMax;
                        float f13 = f < 0.1f ? 1.1f : 2.0f;
                        if (z3) {
                            j = j3;
                            atomicBoolean.set(true);
                        } else {
                            SurfaceControl leash2 = remoteAnimationTarget.getLeash();
                            Intrinsics.checkNotNullExpressionValue(leash2, "getLeash(...)");
                            com.heytap.log.log.h hVarH = gVar.h(viewRootImplD2, leash2, z4);
                            hVarH.s(f5);
                            hVarH.t(matrix);
                            hVarH.v(rect);
                            switch (hVarH.a) {
                                case 2:
                                    ((com.oplus.wrapper.view.SurfaceControl.Transaction) ((InterfaceC0206ge) hVarH.f).getValue()).setSmoothCornerRadius((SurfaceControl) hVarH.c, fMax2, f13);
                                    break;
                                default:
                                    hVarH.e = new Pair(Float.valueOf(fMax2), Float.valueOf(f13));
                                    break;
                            }
                            hVarH.u();
                            OplusBlurParam blurParam = tVar3.h;
                            if (blurParam != null) {
                                int i12 = tVar3.g;
                                int i13 = hVarH.a;
                                Intrinsics.checkNotNullParameter(blurParam, "blurParam");
                                switch (i13) {
                                    case 2:
                                        if (((Boolean) com.oplus.systemui.plugins.seedling.common.transition.j.f.getValue()).booleanValue()) {
                                            OplusBlurManager.setBackgroundBlurRadius((SurfaceControl.Transaction) hVarH.e, (SurfaceControl) hVarH.c, i12, blurParam);
                                        }
                                        break;
                                    default:
                                        hVarH.d = new Pair(Integer.valueOf(i12), blurParam);
                                        break;
                                }
                            }
                            j = j3;
                            hVarH.j(j);
                        }
                        boolean z6 = z3;
                        RectF rectF2 = new RectF(tVar3.c, tVar3.a, tVar3.d, tVar3.b);
                        r rVarT2 = eVar2.t();
                        SurfaceControl leash3 = remoteAnimationTarget.getLeash();
                        Intrinsics.checkNotNullExpressionValue(leash3, "getLeash(...)");
                        boolean z7 = f == 0.0f;
                        Intrinsics.checkNotNullParameter(leash3, "leash");
                        ConcurrentHashMap concurrentHashMap = rVarT2.f;
                        v vVar2 = (v) concurrentHashMap.get(leash3);
                        if (vVar2 == null && z7) {
                            vVar2 = new v();
                            concurrentHashMap.put(leash3, vVar2);
                        }
                        if (vVar2 != null) {
                            vVar2.a.set(rectF2);
                            vVar2.b = fMax2;
                            vVar2.c = f13;
                            vVar2.d = f5;
                            vVar2.e = tVar3.g;
                            vVar2.f = tVar3.h;
                            vVar2.g.set(matrix);
                            vVar2.h.set(rect);
                            if (z6) {
                                eVar2.t().f(remoteAnimationTarget.getLeash(), true);
                            }
                        }
                    }
                }
                PathInterpolator pathInterpolator = g.z;
                RemoteAnimationTarget remoteAnimationTarget2 = gVar.h;
                if (remoteAnimationTarget2 == null || (viewRootImplD = com.heytap.log.strategy.f.D(view)) == null || !remoteAnimationTarget2.getLeash().isValid()) {
                    f2 = f;
                    f3 = 1.0f;
                } else {
                    u uVar2 = com.oplus.systemui.plugins.seedling.common.transition.j.d;
                    f2 = f;
                    f3 = 1.0f;
                    float fT = com.heytap.log.core.bean.b.t(uVar2, f2, g.w, 133L);
                    SurfaceControl leash4 = remoteAnimationTarget2.getLeash();
                    Intrinsics.checkNotNullExpressionValue(leash4, "getLeash(...)");
                    com.heytap.log.log.h hVarH2 = gVar.h(viewRootImplD, leash4, z4);
                    if (fT > 0.0f) {
                        matrix.reset();
                        matrix.setTranslate(0.0f, tVar3.a - remoteAnimationTarget2.sourceContainerBounds().top);
                        rect.set(tVar3.c, 0, tVar3.d, tVar3.d());
                        hVarH2.s(g.y.getInterpolation(fT));
                        hVarH2.t(matrix);
                        hVarH2.v(rect);
                        hVarH2.u();
                    } else {
                        hVarH2.s(1.0f - pathInterpolator.getInterpolation(com.heytap.log.core.bean.b.t(uVar2, f2, 0L, 133L)));
                    }
                    hVarH2.j(j);
                }
                Iterator it = gVar.i.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    RemoteAnimationTarget remoteAnimationTarget3 = (RemoteAnimationTarget) next;
                    ViewRootImpl viewRootImplD3 = com.heytap.log.strategy.f.D(view);
                    if (viewRootImplD3 == null || !remoteAnimationTarget3.getLeash().isValid()) {
                        gVar.e.g(tVar3);
                    }
                    SurfaceControl leash5 = remoteAnimationTarget3.getLeash();
                    Intrinsics.checkNotNullExpressionValue(leash5, "getLeash(...)");
                    com.heytap.log.log.h hVarH3 = gVar.h(viewRootImplD3, leash5, z4);
                    u timings = com.oplus.systemui.plugins.seedling.common.transition.j.d;
                    Intrinsics.checkNotNullParameter(timings, "timings");
                    long j4 = timings.a;
                    if (j4 != j2) {
                        f4 = f3;
                        fConstrain = MathUtils.constrain(((j4 * f2) - j2) / 133, 0.0f, f4);
                    } else {
                        f4 = f3;
                        fConstrain = f4;
                    }
                    hVarH3.s(Math.max(f4 - pathInterpolator.getInterpolation(fConstrain), 0.7f));
                    hVarH3.j(j);
                    f3 = f4;
                    j2 = 0;
                }
                gVar.e.g(tVar3);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "run(...)");
        final boolean z3 = !eVar.h();
        Integer num = this.l;
        ValueAnimator valueAnimator2 = null;
        ?? r19 = 0;
        if (num != null) {
            final GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(num.intValue());
            gradientDrawable.setAlpha(0);
            final t tVarA2 = tVar.a();
            ?? E = eVar.e();
            final ViewGroupOverlay overlay = E.getOverlay();
            com.heytap.log.strategy.f.D(eVar.e());
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = E;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(uVar.a);
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            final View view = null;
            final boolean z4 = true;
            valueAnimator = valueAnimatorOfFloat;
            final boolean z5 = false;
            final ?? r110 = r19 == true ? 1 : 0;
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.systemui.plugins.seedling.base.c
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r8v4, types: [T, android.view.View, java.lang.Object] */
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    g gVar = this.a;
                    if (gVar.o.get()) {
                        return;
                    }
                    float animatedFraction = animation.getAnimatedFraction();
                    t tVar2 = tVarA2;
                    gVar.k(tVar2, animatedFraction, gVar.j, gVar.k);
                    GradientDrawable gradientDrawable2 = gradientDrawable;
                    Ref.ObjectRef objectRef2 = objectRef;
                    int i5 = 0;
                    if (z5 && !tVar2.j) {
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        if (!booleanRef2.element) {
                            booleanRef2.element = true;
                            overlay.remove(gradientDrawable2);
                            ViewOverlay viewOverlay = r110;
                            Intrinsics.checkNotNull(viewOverlay);
                            viewOverlay.add(gradientDrawable2);
                            ViewGroup view2 = gVar.e.e();
                            com.oplus.systemui.livealert.classic.common.a then = new com.oplus.systemui.livealert.classic.common.a(20);
                            Intrinsics.checkNotNullParameter(view2, "view");
                            ?? otherView = view;
                            Intrinsics.checkNotNullParameter(otherView, "otherView");
                            Intrinsics.checkNotNullParameter(then, "then");
                            ViewRootImpl viewRootImplD = com.heytap.log.strategy.f.D(view2);
                            ViewRootImpl viewRootImplD2 = com.heytap.log.strategy.f.D(otherView);
                            boolean z6 = !view2.isAttachedToWindow() || viewRootImplD == null;
                            boolean z7 = !otherView.isAttachedToWindow() || viewRootImplD2 == null;
                            if (z6 || z7 || Intrinsics.areEqual(viewRootImplD, viewRootImplD2)) {
                                Unit unit = Unit.a;
                            } else {
                                SurfaceSyncGroup surfaceSyncGroupC = q.c();
                                new com.oplus.wrapper.window.SurfaceSyncGroup(surfaceSyncGroupC).addSyncCompleteCallback(view2.getContext().getMainExecutor(), new com.oplus.systemui.livealert.template.origin.a(then));
                                surfaceSyncGroupC.add(view2.getRootSurfaceControl(), (Runnable) null);
                                surfaceSyncGroupC.add(otherView.getRootSurfaceControl(), (Runnable) null);
                                surfaceSyncGroupC.markSyncReady();
                            }
                            objectRef2.element = otherView;
                        }
                    }
                    View view3 = (View) objectRef2.element;
                    int[] iArr2 = gVar.u;
                    view3.getLocationOnScreen(iArr2);
                    int i6 = tVar2.c;
                    int i7 = iArr2[0];
                    int i8 = tVar2.a;
                    int i9 = iArr2[1];
                    gradientDrawable2.setBounds(i6 - i7, i8 - i9, tVar2.d - i7, tVar2.b - i9);
                    float[] fArr = gVar.v;
                    int length = fArr.length;
                    while (i5 < length) {
                        fArr[i5] = i5 < 4 ? tVar2.e : tVar2.f;
                        i5++;
                    }
                    gradientDrawable2.setCornerRadii(fArr);
                    u uVar2 = gVar.d;
                    uVar2.getClass();
                    float fT = com.heytap.log.core.bean.b.t(uVar2, animatedFraction, 0L, uVar2.b);
                    s sVar = gVar.n;
                    if (fT < 1.0f) {
                        gradientDrawable2.setAlpha(AbstractC0594uc.z(sVar.c.getInterpolation(fT) * 255));
                        return;
                    }
                    if (!z4) {
                        gradientDrawable2.setAlpha(255);
                        return;
                    }
                    gradientDrawable2.setAlpha(AbstractC0594uc.z((1 - sVar.d.getInterpolation(com.heytap.log.core.bean.b.t(uVar2, animatedFraction, uVar2.c, uVar2.d))) * 255));
                    if (z3) {
                        new com.oplus.wrapper.graphics.drawable.GradientDrawable(gradientDrawable2).setXfermode(g.x);
                    }
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfFloat2);
            valueAnimatorOfFloat2.addListener(new f(overlay, gradientDrawable, false, null, overlay, gradientDrawable));
            valueAnimator2 = valueAnimatorOfFloat2;
        } else {
            valueAnimator = valueAnimatorOfFloat;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        if (valueAnimator2 == null) {
            animatorSet.playTogether(valueAnimator);
        } else {
            animatorSet.playTogether(valueAnimator, valueAnimator2);
        }
        animatorSet.addListener(new e(this, r15, r15));
        return animatorSet;
    }

    public final com.heytap.log.log.h h(ViewRootImpl viewRootImpl, SurfaceControl surfaceControl, boolean z2) {
        if (z2) {
            ContextHandler.Companion.getInstance().getSysUiCtx();
            return new com.heytap.log.log.h(viewRootImpl, surfaceControl, this.q);
        }
        ContextHandler.Companion.getInstance().getSysUiCtx();
        return new com.heytap.log.log.h(new SyncRtSurfaceTransactionApplier(this.f), surfaceControl);
    }

    public abstract BaseWindowFragment$AlignType i();

    public void j(t startState, float f, t animatingState) {
        Intrinsics.checkNotNullParameter(startState, "startState");
        Intrinsics.checkNotNullParameter(animatingState, "animatingState");
    }

    public abstract void k(t tVar, float f, t tVar2, t tVar3);
}
