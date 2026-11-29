package com.oplus.systemui.plugins.shared.template.animator.drawable;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.X;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {
    public final Context a;
    public final Paint b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final float g;
    public float h;
    public final AnimatorSet i;
    public int j;
    public boolean k;
    public final X l;

    public b(Context context) {
        final int i = 4;
        final int i2 = 3;
        final int i3 = 0;
        final int i4 = 2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        final int i5 = 1;
        Paint paint = new Paint(1);
        paint.setMaskFilter(new BlurMaskFilter(100.0f, BlurMaskFilter.Blur.NORMAL));
        this.b = paint;
        this.e = 8.0f;
        this.f = 16.0f;
        this.g = o.g(context, 37);
        AnimatorSet animatorSet = new AnimatorSet();
        this.i = animatorSet;
        this.j = -1;
        X x = new X(11, this);
        this.l = x;
        C0057b4 c0057b4 = new C0057b4(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.5f);
        valueAnimatorOfFloat.setDuration(917L);
        valueAnimatorOfFloat.setInterpolator(c0057b4);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.drawable.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                switch (i3) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        b bVar = this.b;
                        bVar.c = fFloatValue;
                        bVar.invalidateSelf();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue2 = ((Float) animatedValue2).floatValue();
                        b bVar2 = this.b;
                        bVar2.c = fFloatValue2;
                        bVar2.invalidateSelf();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue3 = ((Float) animatedValue3).floatValue();
                        b bVar3 = this.b;
                        bVar3.f = fFloatValue3;
                        bVar3.invalidateSelf();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue4 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue4 = ((Float) animatedValue4).floatValue();
                        b bVar4 = this.b;
                        bVar4.e = fFloatValue4;
                        bVar4.invalidateSelf();
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue5 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue5 = ((Float) animatedValue5).floatValue();
                        b bVar5 = this.b;
                        bVar5.d = fFloatValue5;
                        bVar5.invalidateSelf();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue6 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue6 = ((Float) animatedValue6).floatValue();
                        b bVar6 = this.b;
                        bVar6.d = fFloatValue6;
                        bVar6.invalidateSelf();
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.5f, 0.0f);
        valueAnimatorOfFloat2.setDuration(1600L);
        valueAnimatorOfFloat2.setInterpolator(c0057b4);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.drawable.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                switch (i5) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        b bVar = this.b;
                        bVar.c = fFloatValue;
                        bVar.invalidateSelf();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue2 = ((Float) animatedValue2).floatValue();
                        b bVar2 = this.b;
                        bVar2.c = fFloatValue2;
                        bVar2.invalidateSelf();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue3 = ((Float) animatedValue3).floatValue();
                        b bVar3 = this.b;
                        bVar3.f = fFloatValue3;
                        bVar3.invalidateSelf();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue4 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue4 = ((Float) animatedValue4).floatValue();
                        b bVar4 = this.b;
                        bVar4.e = fFloatValue4;
                        bVar4.invalidateSelf();
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue5 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue5 = ((Float) animatedValue5).floatValue();
                        b bVar5 = this.b;
                        bVar5.d = fFloatValue5;
                        bVar5.invalidateSelf();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue6 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue6 = ((Float) animatedValue6).floatValue();
                        b bVar6 = this.b;
                        bVar6.d = fFloatValue6;
                        bVar6.invalidateSelf();
                        break;
                }
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(16.0f, 130.0f);
        valueAnimatorOfFloat3.setDuration(2517L);
        valueAnimatorOfFloat3.setInterpolator(c0057b4);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.drawable.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                switch (i4) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        b bVar = this.b;
                        bVar.c = fFloatValue;
                        bVar.invalidateSelf();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue2 = ((Float) animatedValue2).floatValue();
                        b bVar2 = this.b;
                        bVar2.c = fFloatValue2;
                        bVar2.invalidateSelf();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue3 = ((Float) animatedValue3).floatValue();
                        b bVar3 = this.b;
                        bVar3.f = fFloatValue3;
                        bVar3.invalidateSelf();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue4 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue4 = ((Float) animatedValue4).floatValue();
                        b bVar4 = this.b;
                        bVar4.e = fFloatValue4;
                        bVar4.invalidateSelf();
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue5 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue5 = ((Float) animatedValue5).floatValue();
                        b bVar5 = this.b;
                        bVar5.d = fFloatValue5;
                        bVar5.invalidateSelf();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue6 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue6 = ((Float) animatedValue6).floatValue();
                        b bVar6 = this.b;
                        bVar6.d = fFloatValue6;
                        bVar6.invalidateSelf();
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(8.0f, 85.0f);
        valueAnimatorOfFloat4.setDuration(2017L);
        valueAnimatorOfFloat4.setInterpolator(c0057b4);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.drawable.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                switch (i2) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        b bVar = this.b;
                        bVar.c = fFloatValue;
                        bVar.invalidateSelf();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue2 = ((Float) animatedValue2).floatValue();
                        b bVar2 = this.b;
                        bVar2.c = fFloatValue2;
                        bVar2.invalidateSelf();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue3 = ((Float) animatedValue3).floatValue();
                        b bVar3 = this.b;
                        bVar3.f = fFloatValue3;
                        bVar3.invalidateSelf();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue4 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue4 = ((Float) animatedValue4).floatValue();
                        b bVar4 = this.b;
                        bVar4.e = fFloatValue4;
                        bVar4.invalidateSelf();
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue5 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue5 = ((Float) animatedValue5).floatValue();
                        b bVar5 = this.b;
                        bVar5.d = fFloatValue5;
                        bVar5.invalidateSelf();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue6 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue6 = ((Float) animatedValue6).floatValue();
                        b bVar6 = this.b;
                        bVar6.d = fFloatValue6;
                        bVar6.invalidateSelf();
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 0.6f);
        valueAnimatorOfFloat5.setDuration(633L);
        valueAnimatorOfFloat5.setInterpolator(c0057b4);
        valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.drawable.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                switch (i) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        b bVar = this.b;
                        bVar.c = fFloatValue;
                        bVar.invalidateSelf();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue2 = ((Float) animatedValue2).floatValue();
                        b bVar2 = this.b;
                        bVar2.c = fFloatValue2;
                        bVar2.invalidateSelf();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue3 = ((Float) animatedValue3).floatValue();
                        b bVar3 = this.b;
                        bVar3.f = fFloatValue3;
                        bVar3.invalidateSelf();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue4 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue4 = ((Float) animatedValue4).floatValue();
                        b bVar4 = this.b;
                        bVar4.e = fFloatValue4;
                        bVar4.invalidateSelf();
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue5 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue5 = ((Float) animatedValue5).floatValue();
                        b bVar5 = this.b;
                        bVar5.d = fFloatValue5;
                        bVar5.invalidateSelf();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue6 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue6 = ((Float) animatedValue6).floatValue();
                        b bVar6 = this.b;
                        bVar6.d = fFloatValue6;
                        bVar6.invalidateSelf();
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.6f, 0.0f);
        valueAnimatorOfFloat6.setDuration(1384L);
        valueAnimatorOfFloat6.setInterpolator(c0057b4);
        final int i6 = 5;
        valueAnimatorOfFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.drawable.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                switch (i6) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        b bVar = this.b;
                        bVar.c = fFloatValue;
                        bVar.invalidateSelf();
                        break;
                    case 1:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue2 = ((Float) animatedValue2).floatValue();
                        b bVar2 = this.b;
                        bVar2.c = fFloatValue2;
                        bVar2.invalidateSelf();
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue3 = ((Float) animatedValue3).floatValue();
                        b bVar3 = this.b;
                        bVar3.f = fFloatValue3;
                        bVar3.invalidateSelf();
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue4 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue4 = ((Float) animatedValue4).floatValue();
                        b bVar4 = this.b;
                        bVar4.e = fFloatValue4;
                        bVar4.invalidateSelf();
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue5 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue5 = ((Float) animatedValue5).floatValue();
                        b bVar5 = this.b;
                        bVar5.d = fFloatValue5;
                        bVar5.invalidateSelf();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue6 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue6 = ((Float) animatedValue6).floatValue();
                        b bVar6 = this.b;
                        bVar6.d = fFloatValue6;
                        bVar6.invalidateSelf();
                        break;
                }
            }
        });
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(valueAnimatorOfFloat5, valueAnimatorOfFloat6);
        animatorSet.playTogether(animatorSet2, valueAnimatorOfFloat3, animatorSet3, valueAnimatorOfFloat4);
        animatorSet.addListener(x);
    }

    public final void a() {
        if (this.k) {
            this.k = false;
            AnimatorSet animatorSet = this.i;
            X x = this.l;
            animatorSet.removeListener(x);
            animatorSet.cancel();
            animatorSet.addListener(x);
            this.c = 0.0f;
            this.d = 0.0f;
            this.f = 16.0f;
            this.e = 8.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.k) {
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            boolean zU = o.u(this.a);
            float f = this.g;
            this.h = zU ? bounds.left + f : (bounds.left + iWidth) - f;
            float f2 = (iHeight / 2.0f) + bounds.top;
            Paint paint = this.b;
            float f3 = 255;
            paint.setAlpha((int) (this.c * f3));
            canvas.drawCircle(this.h, f2, this.f * 5.0f, paint);
            paint.setAlpha((int) (f3 * this.d));
            canvas.drawCircle(this.h, f2, this.e * 5.0f, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
