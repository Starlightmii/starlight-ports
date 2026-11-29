package com.oplus.systemui.plugins.r8;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.airbnb.lottie.AsyncUpdates;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import com.oplus.systemui.plugins.shared.template.section.media.C0890e;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0709yf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0709yf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        C0794c animatorState;
        C0794c animatorState2;
        View view;
        int i = 0;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                com.airbnb.lottie.b bVar = (com.airbnb.lottie.b) obj;
                AsyncUpdates asyncUpdates = bVar.L;
                if (asyncUpdates == null) {
                    asyncUpdates = AsyncUpdates.b;
                }
                if (asyncUpdates != AsyncUpdates.c) {
                    Z6 z6 = bVar.q;
                    if (z6 != null) {
                        z6.r(bVar.c.a());
                    }
                } else {
                    bVar.invalidateSelf();
                }
                break;
            case 1:
                ((View) ((Lq) ((Vg) obj).c).d1.getParent()).invalidate();
                break;
            case 2:
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                com.oplus.systemui.plugins.seedling.capsule.animation.P p = (com.oplus.systemui.plugins.seedling.capsule.animation.P) obj;
                ImageView leftMoon = p.d.getLeftMoon();
                CapsuleView capsuleView = p.e;
                leftMoon.setTranslationX((capsuleView.getMeasuredWidth() - iIntValue) / 2.0f);
                p.d.getRightMoon().setTranslationX((iIntValue - capsuleView.getMeasuredWidth()) / 2.0f);
                capsuleView.setCapsuleDrawableWidth(iIntValue);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(it, "it");
                C0812b c0812b = (C0812b) obj;
                ((Drawable) c0812b.e).setAlpha((int) (((it.getAnimatedFraction() * c0812b.g) + ((1 - it.getAnimatedFraction()) * c0812b.f)) * 255));
                break;
            case 4:
                Intrinsics.checkNotNullParameter(it, "it");
                C0812b c0812b2 = (C0812b) obj;
                ((View) c0812b2.e).setScaleX((it.getAnimatedFraction() * c0812b2.g) + ((1 - it.getAnimatedFraction()) * c0812b2.f));
                View view2 = (View) c0812b2.e;
                view2.setScaleY(view2.getScaleX());
                break;
            case 5:
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.seedling.card.animation.C c = (com.oplus.systemui.plugins.seedling.card.animation.C) obj;
                c.d.setScaleX((it.getAnimatedFraction() * c.f) + ((1 - it.getAnimatedFraction()) * c.e));
                CardView cardView = c.d;
                cardView.setScaleY(cardView.getScaleX());
                int i2 = (cardView.getScaleX() == 1.0f ? 1 : 0) ^ 1;
                int width = cardView.getScaleX() == 1.0f ? cardView.getWidth() : (int) (cardView.getWidth() - 0.5f);
                int i3 = (cardView.getScaleY() == 1.0f ? 1 : 0) ^ 1;
                int height = cardView.getScaleY() == 1.0f ? cardView.getHeight() : (int) (cardView.getHeight() - 0.5f);
                Rect rect = c.i;
                rect.set(i2, i3, width, height);
                cardView.setLeftTopRightBottomForBlur(rect);
                break;
            case 6:
                Intrinsics.checkNotNullParameter(it, "it");
                C0812b c0812b3 = (C0812b) obj;
                float animatedFraction = (it.getAnimatedFraction() * c0812b3.g) + ((1 - it.getAnimatedFraction()) * c0812b3.f);
                int iD = com.oplus.systemui.plugins.seedling.util.c.d(AbstractC0594uc.d(animatedFraction, 0.0f, 1.0f));
                View view3 = (View) c0812b3.e;
                view3.setOutlineSpotShadowColor(iD);
                if ((view3 instanceof CardView) && (animatorState2 = ((CardView) view3).getAnimatorState()) != null) {
                    animatorState2.c = animatedFraction;
                }
                ViewParent parent = view3.getParent();
                InstantContainer instantContainer = parent instanceof InstantContainer ? (InstantContainer) parent : null;
                if (instantContainer != null && (animatorState = instantContainer.getAnimatorState()) != null) {
                    animatorState.c = animatedFraction;
                    break;
                }
                break;
            case 7:
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.seedling.card.animation.J j = (com.oplus.systemui.plugins.seedling.card.animation.J) obj;
                float fV = com.oplus.systemui.plugins.common.util.o.v(j.e, j.f, it.getAnimatedFraction());
                float fV2 = com.oplus.systemui.plugins.common.util.o.v(j.g, j.h, it.getAnimatedFraction());
                View view4 = j.d;
                Rect rect2 = new Rect((int) ((view4.getMeasuredWidth() - fV) / 2.0f), (int) ((view4.getMeasuredHeight() - fV2) / 2.0f), (int) ((view4.getMeasuredWidth() + fV) / 2.0f), (int) ((view4.getMeasuredHeight() + fV2) / 2.0f));
                Rect rect3 = new Rect();
                rect3.set(rect2);
                if (view4.getScaleX() != 1.0f) {
                    rect3.inset(1, 1);
                }
                if (rect3.left > rect3.right || rect3.top > rect3.bottom) {
                    rect3.set(rect2);
                }
                if (view4 instanceof CardView) {
                    CardView cardView2 = (CardView) view4;
                    C0794c animatorState3 = cardView2.getAnimatorState();
                    if (animatorState3 != null) {
                        animatorState3.a = fV;
                    }
                    C0794c animatorState4 = cardView2.getAnimatorState();
                    if (animatorState4 != null) {
                        animatorState4.b = fV2;
                    }
                    cardView2.setLeftTopRightBottomForBlur(rect3);
                }
                ViewParent parent2 = view4.getParent();
                InstantContainer instantContainer2 = parent2 instanceof InstantContainer ? (InstantContainer) parent2 : null;
                if (instantContainer2 != null) {
                    C0794c animatorState5 = instantContainer2.getAnimatorState();
                    if (animatorState5 != null) {
                        animatorState5.a = fV;
                    }
                    C0794c animatorState6 = instantContainer2.getAnimatorState();
                    if (animatorState6 != null) {
                        animatorState6.b = fV2;
                    }
                }
                ViewParent parent3 = view4.getParent();
                if ((parent3 instanceof InstantContainer ? (InstantContainer) parent3 : null) != null) {
                    InstantContainer.p(view4, rect3, it.getAnimatedFraction(), j.k, j.l);
                }
                com.oplus.systemui.plugins.common.util.k.c(view4, rect2, 0.0f, com.oplus.systemui.plugins.seedling.util.c.f(), 12);
                break;
            case 8:
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.seedling.card.animation.K k = (com.oplus.systemui.plugins.seedling.card.animation.K) obj;
                float f = 1;
                k.d.setTranslationX((it.getAnimatedFraction() * k.h) + ((f - it.getAnimatedFraction()) * k.g));
                k.d.setTranslationY((it.getAnimatedFraction() * k.f) + ((f - it.getAnimatedFraction()) * k.e));
                break;
            case 9:
                CardView.d((CardView) obj, it);
                break;
            case 10:
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue2 = ((Integer) animatedValue2).intValue();
                com.heytap.log.log.h hVar = (com.heytap.log.log.h) obj;
                View view5 = (View) hVar.b;
                ((ViewGroup) hVar.c).setTranslationX((view5.getMeasuredWidth() - iIntValue2) / 2.0f);
                ((ViewGroup) hVar.d).setTranslationX((iIntValue2 - view5.getMeasuredWidth()) / 2.0f);
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.shared.template.animator.transition.c cVar = (com.oplus.systemui.plugins.shared.template.animator.transition.c) obj;
                Rect rect4 = cVar.f;
                Rect rect5 = cVar.e;
                int i4 = rect5.left;
                Rect rect6 = cVar.d;
                rect4.set(i4, (int) com.oplus.systemui.plugins.common.util.o.v(rect6.top, rect5.top, it.getAnimatedFraction()), rect5.right, (int) com.oplus.systemui.plugins.common.util.o.v(rect6.bottom, rect5.bottom, it.getAnimatedFraction()));
                Rect rect7 = cVar.f;
                cVar.a.setLeftTopRightBottom(rect7.left, rect7.top, rect7.right, rect7.bottom);
                com.oplus.systemui.plugins.shared.template.animator.transition.a aVar = cVar.c;
                if (aVar != null) {
                    aVar.c(rect7);
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(it, "it");
                long jUptimeMillis = SystemClock.uptimeMillis();
                com.oplus.systemui.plugins.shared.template.component.light.f fVar = (com.oplus.systemui.plugins.shared.template.component.light.f) obj;
                if (jUptimeMillis - fVar.q >= fVar.c) {
                    fVar.q = jUptimeMillis;
                    fVar.invalidateSelf();
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Intrinsics.checkNotNullParameter(it, "animator");
                Object animatedValue3 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue3 = ((Integer) animatedValue3).intValue();
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((com.oplus.systemui.plugins.shared.template.component.media.view.b) obj2).setAlpha(iIntValue3);
                }
                break;
            case 14:
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.shared.template.component.media.view.u uVar = (com.oplus.systemui.plugins.shared.template.component.media.view.u) obj;
                int i5 = uVar.g;
                if (1 == i5) {
                    View view6 = uVar.e;
                    if (view6 != null) {
                        view6.setAlpha((it.getAnimatedFraction() * 0.2f) + 0.0f);
                    }
                    break;
                } else if (i5 == 0 && (view = uVar.e) != null) {
                    view.setAlpha((it.getAnimatedFraction() * (-0.2f)) + 0.2f);
                    break;
                }
                break;
            case 15:
                int i6 = ProgressBarSubView.Q;
                Intrinsics.checkNotNullParameter(it, "animation");
                Object animatedValue4 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                ProgressBarSubView progressBarSubView = (ProgressBarSubView) obj;
                progressBarSubView.J = ((Float) animatedValue4).floatValue();
                progressBarSubView.invalidate();
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "animation");
                float animatedFraction2 = it.getAnimatedFraction();
                float f2 = 255;
                C0890e c0890e = (C0890e) obj;
                c0890e.s.setAlbumAlpha((int) (f2 * animatedFraction2));
                c0890e.r.setAlbumAlpha((int) ((1.0f - animatedFraction2) * f2));
                break;
        }
    }

    public /* synthetic */ C0709yf(Vg vg, View view) {
        this.a = 1;
        this.b = vg;
    }
}
