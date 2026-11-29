package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0768j0;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0770k0;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0785t;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0796e;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.NotificationProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0299jo extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0299jo(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 8:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((CapsuleContainer) this.b).setIsAnimatorRunning(false);
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CustomProgressBarView customProgressBarView = (CustomProgressBarView) this.b;
                ProgressBarSubView progressBarSubView = customProgressBarView.b;
                ProgressBarSubView progressBarSubView2 = null;
                if (progressBarSubView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView = null;
                }
                progressBarSubView.setProgressValueAnimating(false);
                progressBarSubView.O = false;
                progressBarSubView.P = false;
                com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = progressBarSubView.c();
                if (cVarC != null) {
                    cVarC.f = false;
                    com.oplus.systemui.plugins.shared.template.component.view.coniclight.f fVar = cVarC.c;
                    if (fVar != null) {
                        fVar.b();
                    }
                    cVarC.a.invoke();
                }
                ProgressBarSubView progressBarSubView3 = customProgressBarView.b;
                if (progressBarSubView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    progressBarSubView2 = progressBarSubView3;
                }
                progressBarSubView2.b();
                break;
            default:
                super.onAnimationCancel(animation);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        ProgressBarSubView progressBarSubView = null;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                ((C0668x2) obj).remove(animation);
                ((AbstractC0383mo) obj2).q.remove(animation);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((com.oplus.systemui.plugins.seedling.statemachine.event.b) obj).f(((C0785t) obj2).o);
                break;
            case 2:
            case 5:
            case 6:
            case 9:
            case 10:
            default:
                super.onAnimationEnd(animation);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0768j0 c0768j0 = (C0768j0) obj;
                c0768j0.m = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = (com.oplus.systemui.plugins.seedling.statemachine.event.b) obj2;
                if (c0768j0.l) {
                    bVar.f(c0768j0.j);
                }
                break;
            case 4:
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0770k0 c0770k0 = (C0770k0) obj;
                c0770k0.m = true;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) obj2;
                if (c0770k0.l) {
                    bVar2.f(c0770k0.j);
                }
                break;
            case 7:
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0796e c0796e = (C0796e) obj;
                c0796e.c.setVisibility(4);
                ((View) obj2).setRenderEffect(null);
                c0796e.d.setVisibility(0);
                break;
            case 8:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Log.i("CapsuleAppearWithOffsetByInterruptScene", "onAnimationEnd");
                CapsuleContainer capsuleContainer = (CapsuleContainer) obj;
                capsuleContainer.p();
                capsuleContainer.setIsAnimatorRunning(false);
                ((com.oplus.systemui.plugins.seedling.animatorscenes.O) ((com.heytap.log.collect.auto.d) obj2).d).invoke();
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.shared.template.component.media.view.q qVar = (com.oplus.systemui.plugins.shared.template.component.media.view.q) obj;
                Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "MediaFullScreenView#SwitchBg", qVar.hashCode());
                X x = (X) obj2;
                if (x != null) {
                    x.onAnimationEnd(animation);
                }
                qVar.f = false;
                Bitmap bitmap = qVar.g;
                if (bitmap != null) {
                    qVar.g = null;
                    qVar.a(bitmap, qVar.i, qVar.h);
                    qVar.h = null;
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.shared.template.component.module.s sVar = (com.oplus.systemui.plugins.shared.template.component.module.s) obj2;
                int i = sVar.b;
                int i2 = sVar.c;
                int iE = AbstractC0594uc.e(i, 0, i2);
                CustomProgressBarView customProgressBarView = (CustomProgressBarView) obj;
                customProgressBarView.g = i;
                int i3 = ProgressBarSubView.Q;
                customProgressBarView.h = com.heytap.log.strategy.f.F(i, i2);
                customProgressBarView.d(sVar, false);
                ProgressBarSubView progressBarSubView2 = customProgressBarView.b;
                if (progressBarSubView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView2 = null;
                }
                progressBarSubView2.setProgressValueAnimating(false);
                progressBarSubView2.O = false;
                progressBarSubView2.P = false;
                com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = progressBarSubView2.c();
                if (cVarC != null) {
                    cVarC.f = false;
                    com.oplus.systemui.plugins.shared.template.component.view.coniclight.f fVar = cVarC.c;
                    if (fVar != null) {
                        fVar.b();
                    }
                    cVarC.a.invoke();
                }
                ProgressBarSubView progressBarSubView3 = customProgressBarView.b;
                if (progressBarSubView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView3 = null;
                }
                progressBarSubView3.e(customProgressBarView.j, iE);
                ProgressBarSubView progressBarSubView4 = customProgressBarView.b;
                if (progressBarSubView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    progressBarSubView = progressBarSubView4;
                }
                if (progressBarSubView.p.l) {
                    ValueAnimator valueAnimator = progressBarSubView.M;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        progressBarSubView.post(new com.oplus.systemui.plugins.seedling.data.interactor.a(12, progressBarSubView));
                    }
                    break;
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                int i4 = NotificationProgressBarView.l;
                NotificationProgressBarView notificationProgressBarView = (NotificationProgressBarView) obj;
                notificationProgressBarView.getClass();
                int i5 = ProgressBarSubView.Q;
                notificationProgressBarView.h = com.heytap.log.strategy.f.F(notificationProgressBarView.g, ((com.oplus.systemui.plugins.shared.template.component.module.z) obj2).c);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        View view;
        switch (this.a) {
            case 0:
                ((AbstractC0383mo) this.c).q.add(animation);
                break;
            case 1:
            case 3:
            case 4:
            case 7:
            default:
                super.onAnimationStart(animation);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) ((com.oplus.systemui.plugins.seedling.statemachine.fluid.Q) this.b);
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI = zVar.e.i();
                if (nVarI != null) {
                    com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVarI.e;
                    com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI2 = zVar.e.i();
                    dVar.f(nVarI2 != null ? nVarI2.c : null, ViewStatus.c);
                }
                ((InstantContainer) this.c).setAlpha(1.0f);
                break;
            case 5:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((InstantContainer) this.b).setAlpha(1.0f);
                ((View) this.c).setVisibility(4);
                break;
            case 6:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((View) this.b).setVisibility(4);
                ((View) this.c).setVisibility(0);
                break;
            case 8:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CapsuleContainer capsuleContainer = (CapsuleContainer) this.b;
                capsuleContainer.setIsAnimatorRunning(true);
                capsuleContainer.setAlpha(1.0f);
                break;
            case 9:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((com.oplus.systemui.plugins.seedling.capsule.animation.q) this.b).a((CapsuleView) ((com.heytap.log.collect.auto.d) this.c).d);
                break;
            case 10:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.card.animation.D d = (com.oplus.systemui.plugins.seedling.card.animation.D) this.b;
                InstantContainer instantContainer = d.d;
                if (instantContainer != null) {
                    instantContainer.setAlpha(1.0f);
                }
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = d.e;
                if (nVar != null && (view = nVar.c) != null) {
                    view.setVisibility(0);
                }
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "ShapeAppearAnimatorFragment", "getPlayAnimator, delaytime " + ((ValueAnimator) this.c).getStartDelay() + ".");
                if (nVar != null) {
                    nVar.e.f(nVar.c, d.g == 2 ? ViewStatus.c : ViewStatus.b);
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "MediaFullScreenView#SwitchBg", ((com.oplus.systemui.plugins.shared.template.component.media.view.q) this.b).hashCode());
                X x = (X) this.c;
                if (x != null) {
                    x.onAnimationStart(animation);
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(animation, "animation");
                CustomProgressBarView customProgressBarView = (CustomProgressBarView) this.b;
                int i = customProgressBarView.j;
                com.oplus.systemui.plugins.shared.template.component.module.s sVar = (com.oplus.systemui.plugins.shared.template.component.module.s) this.c;
                customProgressBarView.d(CustomProgressBarView.b(sVar, i), false);
                ProgressBarSubView progressBarSubView = customProgressBarView.b;
                if (progressBarSubView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBarSubView = null;
                }
                int i2 = customProgressBarView.j;
                int iE = AbstractC0594uc.e(sVar.b, 0, sVar.c);
                progressBarSubView.setProgressValueAnimating(true);
                ArrayList points = progressBarSubView.l;
                boolean z = progressBarSubView.p.m;
                ArrayList segments = progressBarSubView.k;
                Intrinsics.checkNotNullParameter(points, "points");
                Intrinsics.checkNotNullParameter(segments, "segments");
                boolean z2 = iE > i2 && i2 + 1 <= 2 && 2 <= iE;
                boolean z3 = progressBarSubView.p.m;
                Intrinsics.checkNotNullParameter(points, "points");
                Intrinsics.checkNotNullParameter(segments, "segments");
                boolean z4 = iE > i2 && !z2;
                progressBarSubView.O = z2;
                progressBarSubView.P = false;
                com.oplus.systemui.plugins.shared.template.component.view.coniclight.c cVarC = progressBarSubView.c();
                if (cVarC != null) {
                    cVarC.f = true;
                    if (cVarC.d) {
                        if (z4) {
                            cVarC.g = true;
                            if (cVarC.e) {
                                cVarC.e();
                            } else {
                                cVarC.g();
                            }
                        } else if (z2) {
                            cVarC.g = false;
                            com.oplus.systemui.plugins.shared.template.component.view.coniclight.f fVar = cVarC.c;
                            if (fVar != null) {
                                fVar.b();
                            }
                            cVarC.h = false;
                            cVarC.f();
                        } else {
                            cVarC.g = false;
                            com.oplus.systemui.plugins.shared.template.component.view.coniclight.f fVar2 = cVarC.c;
                            if (fVar2 != null) {
                                fVar2.b();
                            }
                            cVarC.h = false;
                            cVarC.f();
                        }
                        cVarC.a.invoke();
                        break;
                    }
                }
                break;
        }
    }

    public C0299jo(AbstractC0383mo abstractC0383mo, C0668x2 c0668x2) {
        this.a = 0;
        this.c = abstractC0383mo;
        this.b = c0668x2;
    }
}
