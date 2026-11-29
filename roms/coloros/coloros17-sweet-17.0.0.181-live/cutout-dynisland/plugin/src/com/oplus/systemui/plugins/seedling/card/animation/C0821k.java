package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0821k implements InterfaceC0750a0 {
    public final ArrayList b;
    public final CardContainer c;

    public C0821k(ArrayList cardList, CardContainer cardContainer) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        this.b = cardList;
        this.c = cardContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList] */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        float f;
        float f2;
        Resources resources;
        ArrayList arrayList = this.b;
        boolean z = true;
        if (arrayList.isEmpty()) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        ?? r2 = 0;
        Context context = ((CardView) arrayList.get(0)).getContext();
        if (context != null && (resources = context.getResources()) != null) {
            resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
        }
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("card_appear_interrupt", false);
        ?? arrayList2 = new ArrayList();
        List listM0 = L6.m0(this.c.getItemViewsCenter());
        int i = 0;
        for (CardView cardView : L6.m0(arrayList)) {
            int iIntValue = ((Number) listM0.get(i)).intValue();
            ViewParent parent = cardView.getParent().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.card.ui.view.CardContainerRoot");
            float cardStartLocation = ((com.oplus.systemui.plugins.seedling.card.ui.view.e) parent).getCardStartLocation() - iIntValue;
            View contentView = cardView.getContentView();
            View view = contentView != null ? contentView : cardView;
            if (cardView.getForeground() == null) {
                ColorDrawable colorDrawable = new ColorDrawable();
                colorDrawable.setColor(-16777216);
                cardView.setForeground(colorDrawable);
            }
            float measuredWidth = cardView.getMeasuredWidth();
            float measuredHeight = cardView.getMeasuredHeight();
            Context context2 = cardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            float fA = com.oplus.systemui.plugins.seedling.util.c.a(context2, 12.0f);
            C0794c animatorState = cardView.getAnimatorState();
            if (animatorState != null) {
                measuredWidth = animatorState.a;
                measuredHeight = animatorState.b;
                f = animatorState.c;
                f2 = animatorState.d;
            } else {
                f = 0.8f;
                f2 = 0.0f;
            }
            float f3 = measuredWidth;
            float f4 = measuredHeight;
            float f5 = f2;
            float f6 = f;
            com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(r2);
            float scaleX = cardView.getScaleX();
            long j = ((long) i) * 33;
            long j2 = 400 - j;
            long j3 = j2 < 0 ? 0L : j2;
            PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
            View view2 = view;
            boolean z2 = z;
            com.heytap.log.collect.auto.d dVarT = hVar2.t(new C0812b(cardView, scaleX, 0.4f, j3, pathInterpolator, 32));
            dVarT.R(new K(cardView, cardView.getTranslationY(), cardStartLocation, 0.0f, 0.0f, j2 < 0 ? 0L : j2, com.oplus.systemui.plugins.seedling.util.g.e, 128));
            dVarT.R(new J(cardView, f3, cardView.getMeasuredWidth() * 0.12f, f4, cardView.getMeasuredWidth() * 0.12f, j2 < 0 ? 0L : j2, pathInterpolator, 0, 1792));
            dVarT.R(new C0812b(cardView, f6, 0.0f, j2 < 0 ? 0L : j2, 48));
            Drawable foreground = cardView.getForeground();
            Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
            long j4 = 200 - j;
            dVarT.R(new C0812b(foreground, (cardView.getForeground().getAlpha() * 1.0f) / 255, 1.0f, j4 < 0 ? 0L : j4));
            dVarT.T(!Intrinsics.areEqual(view2, cardView), new C0812b(view2, view2.getAlpha(), 0.0f, j2 < 0 ? 0L : j2, 0, (byte) 0));
            dVarT.T(!Intrinsics.areEqual(view2, cardView), new C0812b(view2, f5, fA, j2 < 0 ? 0L : j2, 1, (byte) 0));
            hVar2.f(new com.oplus.systemui.plugins.seedling.animatorscenes.I(cardView, 2));
            arrayList2.add(hVar2);
            i++;
            z = z2;
            r2 = 0;
        }
        Object obj = arrayList2.get(r2);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        com.heytap.log.collect.auto.d dVarT2 = hVar.t((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) obj);
        int size = arrayList2.size();
        for (?? r3 = r2; r3 < size; r3++) {
            if (r3 > 0) {
                Object obj2 = arrayList2.get(r3);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                dVarT2.R((com.oplus.systemui.plugins.seedling.engine.animatorengine.k) obj2);
            }
        }
        return hVar;
    }
}
