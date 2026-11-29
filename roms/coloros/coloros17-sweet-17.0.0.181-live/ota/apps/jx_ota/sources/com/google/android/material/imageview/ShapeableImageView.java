package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import hg.c;
import i6.h;
import i6.m;
import i6.n;
import i6.w;
import m6.a;
import qd.f;
import r.g;

/* JADX INFO: loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements w {
    public static final int B = R$style.Widget_MaterialComponents_ShapeableImageView;
    public boolean A;
    public final f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f5584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f5585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f5586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f5587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f5588j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h f5589p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m f5590r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f5591s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Path f5592t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f5593u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5594v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5595w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5596y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f5597z;

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public final boolean a() {
        return getLayoutDirection() == 1;
    }

    public final void b(int i9, int i10) {
        RectF rectF = this.f5583e;
        rectF.set(getPaddingLeft(), getPaddingTop(), i9 - getPaddingRight(), i10 - getPaddingBottom());
        m mVar = this.f5590r;
        Path path = this.f5587i;
        this.d.a(mVar, 1.0f, rectF, null, path);
        Path path2 = this.f5592t;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f5584f;
        rectF2.set(0.0f, 0.0f, i9, i10);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.x;
    }

    public final int getContentPaddingEnd() {
        int i9 = this.f5597z;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        return a() ? this.f5593u : this.f5595w;
    }

    public int getContentPaddingLeft() {
        int i9;
        int i10;
        if (this.f5596y != Integer.MIN_VALUE || this.f5597z != Integer.MIN_VALUE) {
            if (a() && (i10 = this.f5597z) != Integer.MIN_VALUE) {
                return i10;
            }
            if (!a() && (i9 = this.f5596y) != Integer.MIN_VALUE) {
                return i9;
            }
        }
        return this.f5593u;
    }

    public int getContentPaddingRight() {
        int i9;
        int i10;
        if (this.f5596y != Integer.MIN_VALUE || this.f5597z != Integer.MIN_VALUE) {
            if (a() && (i10 = this.f5596y) != Integer.MIN_VALUE) {
                return i10;
            }
            if (!a() && (i9 = this.f5597z) != Integer.MIN_VALUE) {
                return i9;
            }
        }
        return this.f5595w;
    }

    public final int getContentPaddingStart() {
        int i9 = this.f5596y;
        if (i9 != Integer.MIN_VALUE) {
            return i9;
        }
        return a() ? this.f5595w : this.f5593u;
    }

    public int getContentPaddingTop() {
        return this.f5594v;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public m getShapeAppearanceModel() {
        return this.f5590r;
    }

    public ColorStateList getStrokeColor() {
        return this.f5588j;
    }

    public float getStrokeWidth() {
        return this.f5591s;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        setLayerType(0, null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f5592t, this.f5586h);
        if (this.f5588j == null) {
            return;
        }
        Paint paint = this.f5585g;
        paint.setStrokeWidth(this.f5591s);
        int colorForState = this.f5588j.getColorForState(getDrawableState(), this.f5588j.getDefaultColor());
        if (this.f5591s <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f5587i, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (!this.A && isLayoutDirectionResolved()) {
            this.A = true;
            if (!isPaddingRelative() && this.f5596y == Integer.MIN_VALUE && this.f5597z == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        b(i9, i10);
    }

    @Override // android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
        super.setPadding(getContentPaddingLeft() + i9, getContentPaddingTop() + i10, getContentPaddingRight() + i11, getContentPaddingBottom() + i12);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i9, int i10, int i11, int i12) {
        super.setPaddingRelative(getContentPaddingStart() + i9, getContentPaddingTop() + i10, getContentPaddingEnd() + i11, getContentPaddingBottom() + i12);
    }

    @Override // i6.w
    public void setShapeAppearanceModel(m mVar) {
        this.f5590r = mVar;
        h hVar = this.f5589p;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        b(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f5588j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i9) {
        setStrokeColor(g.c(i9, getContext()));
    }

    public void setStrokeWidth(float f3) {
        if (this.f5591s != f3) {
            this.f5591s = f3;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i9) {
        setStrokeWidth(getResources().getDimensionPixelSize(i9));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i9) {
        int i10 = B;
        super(a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.d = n.f9849a;
        this.f5587i = new Path();
        this.A = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f5586h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f5583e = new RectF();
        this.f5584f = new RectF();
        this.f5592t = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.ShapeableImageView, i9, i10);
        this.f5588j = c.p(context2, typedArrayObtainStyledAttributes, R$styleable.ShapeableImageView_strokeColor);
        this.f5591s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPadding, 0);
        this.f5593u = dimensionPixelSize;
        this.f5594v = dimensionPixelSize;
        this.f5595w = dimensionPixelSize;
        this.x = dimensionPixelSize;
        this.f5593u = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.f5594v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.f5595w = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.f5596y = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.f5597z = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f5585g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f5590r = m.b(context2, attributeSet, i9, i10).a();
        setOutlineProvider(new a6.a(this));
    }
}
