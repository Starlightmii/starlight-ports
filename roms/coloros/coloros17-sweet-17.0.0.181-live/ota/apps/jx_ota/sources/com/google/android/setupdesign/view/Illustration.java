package com.google.android.setupdesign.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class Illustration extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f5978b;
    public Drawable c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f5979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5981g;

    public Illustration(Context context) {
        super(context);
        this.d = new Rect();
        this.f5979e = new Rect();
        this.f5980f = 1.0f;
        this.f5981g = 0.0f;
        a(null, 0);
    }

    public final void a(AttributeSet attributeSet, int i9) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudIllustration, i9, 0);
            this.f5981g = typedArrayObtainStyledAttributes.getFloat(R$styleable.SudIllustration_sudAspectRatio, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f5977a = getResources().getDisplayMetrics().density * 8.0f;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.f5978b;
        Rect rect = this.f5979e;
        if (drawable != null) {
            canvas.save();
            canvas.translate(0.0f, rect.height());
            float f3 = this.f5980f;
            canvas.scale(f3, f3, 0.0f, 0.0f);
            if (getLayoutDirection() == 1 ? this.f5978b.isAutoMirrored() : false) {
                canvas.scale(-1.0f, 1.0f);
                canvas.translate(-this.f5978b.getBounds().width(), 0.0f);
            }
            this.f5978b.draw(canvas);
            canvas.restore();
        }
        if (this.c != null) {
            canvas.save();
            if (getLayoutDirection() == 1 ? this.c.isAutoMirrored() : false) {
                canvas.scale(-1.0f, 1.0f);
                canvas.translate(-rect.width(), 0.0f);
            }
            this.c.draw(canvas);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int i13 = i11 - i9;
        int i14 = i12 - i10;
        Drawable drawable = this.c;
        Rect rect = this.f5979e;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.c.getIntrinsicHeight();
            Rect rect2 = this.d;
            rect2.set(0, 0, i13, i14);
            if (this.f5981g != 0.0f) {
                float f3 = i13 / intrinsicWidth;
                this.f5980f = f3;
                intrinsicHeight = (int) (intrinsicHeight * f3);
                intrinsicWidth = i13;
            }
            Gravity.apply(55, intrinsicWidth, intrinsicHeight, rect2, rect);
            this.c.setBounds(rect);
        }
        Drawable drawable2 = this.f5978b;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, (int) Math.ceil(i13 / this.f5980f), (int) Math.ceil((i14 - rect.height()) / this.f5980f));
        }
        super.onLayout(z10, i9, i10, i11, i12);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        if (this.f5981g != 0.0f) {
            float size = (int) (View.MeasureSpec.getSize(i9) / this.f5981g);
            setPadding(0, (int) (size - (size % this.f5977a)), 0, 0);
        }
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        super.onMeasure(i9, i10);
    }

    public void setAspectRatio(float f3) {
        this.f5981g = f3;
        invalidate();
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == this.f5978b) {
            return;
        }
        this.f5978b = drawable;
        invalidate();
        requestLayout();
    }

    @Override // android.view.View
    @Deprecated
    public void setForeground(Drawable drawable) {
        setIllustration(drawable);
    }

    public void setIllustration(Drawable drawable) {
        if (drawable == this.c) {
            return;
        }
        this.c = drawable;
        invalidate();
        requestLayout();
    }

    public Illustration(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new Rect();
        this.f5979e = new Rect();
        this.f5980f = 1.0f;
        this.f5981g = 0.0f;
        a(attributeSet, 0);
    }

    @TargetApi(11)
    public Illustration(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.d = new Rect();
        this.f5979e = new Rect();
        this.f5980f = 1.0f;
        this.f5981g = 0.0f;
        a(attributeSet, i9);
    }
}
