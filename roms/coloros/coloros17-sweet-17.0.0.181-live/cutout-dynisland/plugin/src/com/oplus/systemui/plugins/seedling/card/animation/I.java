package com.oplus.systemui.plugins.seedling.card.animation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0794c;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC0750a0 {
    public final CardView b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;

    public I(CardView card, int i, int i2, boolean z, boolean z2) {
        Resources resources;
        Intrinsics.checkNotNullParameter(card, "card");
        this.b = card;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
        Context context = card.getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
    }

    public static long a(int i, long j) {
        long j2 = j - (((long) i) * 33);
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:46:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0134  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0151  */
    /* JADX WARN: Code duplicated, block: B:60:0x0162  */
    /* JADX WARN: Code duplicated, block: B:63:0x0168  */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:70:0x018d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0195  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d2  */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        int measuredWidth;
        float f;
        float measuredHeight;
        long jA;
        float f2;
        long jA2;
        float alpha;
        long jA3;
        long j;
        long j2;
        float alpha2;
        long jA4;
        float f3;
        long jA5;
        C0794c animatorState;
        C0794c animatorState2;
        C0794c animatorState3;
        CardView cardView = this.b;
        View contentView = cardView.getContentView();
        View view = contentView != null ? contentView : cardView;
        if (cardView.getForeground() == null) {
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setColor(-16777216);
            colorDrawable.setAlpha(0);
            cardView.setForeground(colorDrawable);
        }
        ViewParent parent = cardView.getParent().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.card.ui.view.CardContainerRoot");
        float cardStartLocation = ((com.oplus.systemui.plugins.seedling.card.ui.view.e) parent).getCardStartLocation() - this.d;
        Context context = cardView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fA = com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f);
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(false);
        boolean z = this.e;
        CardView cardView2 = this.b;
        float scaleX = z ? cardView2.getScaleX() : 1.0f;
        int i = this.c;
        long jA6 = z ? a(i, 400L) : 400L;
        PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
        com.heytap.log.collect.auto.d dVarT = hVar.t(new C0812b(cardView2, scaleX, 0.4f, jA6, pathInterpolator, 32));
        CardView cardView3 = this.b;
        dVarT.R(new K(cardView3, z ? cardView3.getTranslationY() : 0.0f, cardStartLocation, z ? cardView.getTranslationX() : 0.0f, 0.0f, z ? a(i, 400L) : 400L, com.oplus.systemui.plugins.seedling.util.g.e, 128));
        CardView cardView4 = this.b;
        if (z) {
            C0794c animatorState4 = cardView4.getAnimatorState();
            if (animatorState4 != null) {
                f = animatorState4.a;
            } else {
                measuredWidth = cardView.getMeasuredWidth();
            }
            float f4 = f;
            float measuredWidth2 = cardView.getMeasuredWidth() * 0.12f;
            if (z || (animatorState3 = cardView.getAnimatorState()) == null) {
                measuredHeight = cardView.getMeasuredHeight();
            } else {
                measuredHeight = animatorState3.b;
            }
            float f5 = measuredHeight;
            float measuredWidth3 = cardView.getMeasuredWidth() * 0.12f;
            if (z) {
                jA = a(i, 400L);
            } else {
                jA = 400;
            }
            dVarT.R(new J(cardView4, f4, measuredWidth2, f5, measuredWidth3, jA, pathInterpolator, 0, 1792));
            f2 = 0.8f;
            CardView cardView5 = this.b;
            if (z && (animatorState2 = cardView5.getAnimatorState()) != null) {
                f2 = animatorState2.c;
            }
            float f6 = f2;
            if (z) {
                jA2 = a(i, 400L);
            } else {
                jA2 = 400;
            }
            dVarT.R(new C0812b(cardView5, f6, 0.0f, jA2, 48));
            Drawable foreground = cardView.getForeground();
            Intrinsics.checkNotNullExpressionValue(foreground, "getForeground(...)");
            if (z) {
                alpha = (cardView.getForeground().getAlpha() * 1.0f) / 255;
            } else {
                alpha = 0.0f;
            }
            if (z) {
                jA3 = a(i, 150L);
                j = 150;
            } else {
                jA3 = 150;
                j = 150;
            }
            j2 = j;
            dVarT.R(new C0812b(foreground, alpha, 1.0f, jA3));
            boolean z2 = !Intrinsics.areEqual(view, cardView);
            if (z) {
                alpha2 = view.getAlpha();
            } else {
                alpha2 = 1.0f;
            }
            if (z) {
                jA4 = a(i, j2);
            } else {
                jA4 = j2;
            }
            dVarT.T(z2, new C0812b(view, alpha2, 0.0f, jA4, 0, (byte) 0));
            boolean z3 = !Intrinsics.areEqual(view, cardView);
            if (z || (animatorState = cardView.getAnimatorState()) == null) {
                f3 = 0.0f;
            } else {
                f3 = animatorState.d;
            }
            if (z) {
                jA5 = a(i, 400L);
            } else {
                jA5 = 400;
            }
            dVarT.T(z3, new C0812b(view, f3, fA, jA5, 1, (byte) 0));
            CardView cardView6 = this.b;
            dVarT.T(this.f, new C0812b(cardView6, z ? cardView6.getAlpha() : 1.0f, 0.0f, a(i, 150L), 0, (byte) 0));
            return hVar;
        }
        measuredWidth = cardView4.getMeasuredWidth();
        f = measuredWidth;
        float f7 = f;
        float measuredWidth4 = cardView.getMeasuredWidth() * 0.12f;
        if (z) {
            measuredHeight = cardView.getMeasuredHeight();
        } else {
            measuredHeight = cardView.getMeasuredHeight();
        }
        float f8 = measuredHeight;
        float measuredWidth5 = cardView.getMeasuredWidth() * 0.12f;
        if (z) {
            jA = a(i, 400L);
        } else {
            jA = 400;
        }
        dVarT.R(new J(cardView4, f7, measuredWidth4, f8, measuredWidth5, jA, pathInterpolator, 0, 1792));
        f2 = 0.8f;
        CardView cardView7 = this.b;
        if (z) {
            f2 = animatorState2.c;
        }
        float f9 = f2;
        if (z) {
            jA2 = a(i, 400L);
        } else {
            jA2 = 400;
        }
        dVarT.R(new C0812b(cardView7, f9, 0.0f, jA2, 48));
        Drawable foreground2 = cardView.getForeground();
        Intrinsics.checkNotNullExpressionValue(foreground2, "getForeground(...)");
        if (z) {
            alpha = (cardView.getForeground().getAlpha() * 1.0f) / 255;
        } else {
            alpha = 0.0f;
        }
        if (z) {
            jA3 = a(i, 150L);
            j = 150;
        } else {
            jA3 = 150;
            j = 150;
        }
        j2 = j;
        dVarT.R(new C0812b(foreground2, alpha, 1.0f, jA3));
        boolean z4 = !Intrinsics.areEqual(view, cardView);
        if (z) {
            alpha2 = view.getAlpha();
        } else {
            alpha2 = 1.0f;
        }
        if (z) {
            jA4 = a(i, j2);
        } else {
            jA4 = j2;
        }
        dVarT.T(z4, new C0812b(view, alpha2, 0.0f, jA4, 0, (byte) 0));
        boolean z5 = !Intrinsics.areEqual(view, cardView);
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 0.0f;
        }
        if (z) {
            jA5 = a(i, 400L);
        } else {
            jA5 = 400;
        }
        dVarT.T(z5, new C0812b(view, f3, fA, jA5, 1, (byte) 0));
        CardView cardView8 = this.b;
        dVarT.T(this.f, new C0812b(cardView8, z ? cardView8.getAlpha() : 1.0f, 0.0f, a(i, 150L), 0, (byte) 0));
        return hVar;
    }
}
