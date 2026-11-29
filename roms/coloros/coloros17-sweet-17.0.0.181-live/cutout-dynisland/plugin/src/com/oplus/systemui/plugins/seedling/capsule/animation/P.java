package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.seedling.capsule.data.model.CapsuleSizeChangeAnimationSegment;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class P extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final CapsuleContainer d;
    public final CapsuleView e;
    public final com.oplus.systemui.plugins.seedling.capsule.data.model.c f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(CapsuleContainer capsuleContainer, CapsuleView capsuleView, com.oplus.systemui.plugins.seedling.capsule.data.model.c animationData) {
        super("WidthChangeAnimatorFragment");
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        this.d = capsuleContainer;
        this.e = capsuleView;
        this.f = animationData;
        AbstractC0594uc.D(capsuleView);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        PathInterpolator pathInterpolator;
        int i = 1;
        Intrinsics.checkNotNullParameter(context, "context");
        CapsuleContainer capsuleContainer = this.d;
        int measuredWidth = capsuleContainer.getMeasuredWidth();
        int measuredHeight = capsuleContainer.getMeasuredHeight();
        CapsuleView capsuleView = this.e;
        int measuredWidth2 = capsuleView.getMeasuredWidth();
        int measuredHeight2 = capsuleView.getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0 || measuredWidth2 <= 0 || measuredHeight2 <= 0) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "WidthChangeAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: container=", measuredWidth, measuredHeight, "*", " capsule="), measuredWidth2, measuredHeight2, "*"), 8);
            return new ValueAnimator();
        }
        com.oplus.systemui.plugins.seedling.capsule.data.model.c cVar = this.f;
        if (cVar.d.isEmpty()) {
            com.oplus.systemui.plugins.common.util.o.B("WidthChangeAnimatorFragment", "getPlayAnimator failed!: animValue is empty", null, 12);
            return new ValueAnimator();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = cVar.d;
        ArrayList arrayList3 = new ArrayList(I6.W(arrayList2));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2 += i;
            CapsuleSizeChangeAnimationSegment capsuleSizeChangeAnimationSegment = (CapsuleSizeChangeAnimationSegment) obj;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(capsuleSizeChangeAnimationSegment.d(), capsuleSizeChangeAnimationSegment.c());
            int iA = capsuleSizeChangeAnimationSegment.a();
            if (iA != i) {
                pathInterpolator = iA != 2 ? com.oplus.systemui.plugins.seedling.util.g.c : com.oplus.systemui.plugins.common.util.b.b;
            } else {
                pathInterpolator = com.oplus.systemui.plugins.common.util.b.a;
            }
            valueAnimatorOfInt.setInterpolator(pathInterpolator);
            valueAnimatorOfInt.setDuration(capsuleSizeChangeAnimationSegment.b());
            valueAnimatorOfInt.addUpdateListener(new C0709yf(2, this));
            arrayList3.add(valueAnimatorOfInt);
            cVar = cVar;
            i = 1;
        }
        com.oplus.systemui.plugins.seedling.capsule.data.model.c cVar2 = cVar;
        Animator animator = cVar2.c;
        if (animator != null) {
            arrayList.add(animator);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayList3);
        animatorSet.addListener(new O(this, 2));
        animatorSet.addListener(new O(this, 1));
        animatorSet.addListener(new O(this, 0));
        arrayList.add(animatorSet);
        if (cVar2.b && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            long jB = 0;
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                jB += ((CapsuleSizeChangeAnimationSegment) obj2).b();
            }
            long j = jB / ((long) 2);
            long j2 = jB - j;
            Context context2 = capsuleView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            float fA = com.oplus.systemui.plugins.seedling.util.c.a(context2, 3.0f);
            com.oplus.systemui.plugins.seedling.capsule.ui.model.g viewItem = capsuleView.getViewItem();
            View view = viewItem != null ? viewItem.b : null;
            if (view == null) {
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "WidthChangeAnimatorFragment", "getPlayAnimator failed!: blurView is null", 8);
                return new ValueAnimator();
            }
            Intrinsics.checkNotNullParameter(view, "<this>");
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially(com.heytap.log.strategy.f.b(view, 0.0f, fA, j), com.heytap.log.strategy.f.b(view, fA, 0.0f, j2));
            arrayList.add(animatorSet2);
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        return animatorSet3;
    }
}
