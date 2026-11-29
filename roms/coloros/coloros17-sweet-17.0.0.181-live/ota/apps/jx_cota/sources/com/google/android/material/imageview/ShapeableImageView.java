package com.google.android.material.imageview;

import a7.a;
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
import i5.b;
import w6.h;
import w6.m;
import w6.n;
import w6.o;
import w6.x;
import x1.d;

/* JADX INFO: loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements x {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f4546v = R$style.Widget_MaterialComponents_ShapeableImageView;
    public final o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f4547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f4548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f4549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f4551i;
    public ColorStateList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f4552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m f4553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Path f4555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4557p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4558q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4559r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4560s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4561t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4562u;

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public final boolean a() {
        return getLayoutDirection() == 1;
    }

    public final void b(int i7, int i10) {
        RectF rectF = this.f4547e;
        rectF.set(getPaddingLeft(), getPaddingTop(), i7 - getPaddingRight(), i10 - getPaddingBottom());
        m mVar = this.f4553l;
        Path path = this.f4551i;
        this.d.a(mVar, 1.0f, rectF, null, path);
        Path path2 = this.f4555n;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f4548f;
        rectF2.set(0.0f, 0.0f, i7, i10);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f4559r;
    }

    public final int getContentPaddingEnd() {
        int i7 = this.f4561t;
        if (i7 != Integer.MIN_VALUE) {
            return i7;
        }
        return a() ? this.f4556o : this.f4558q;
    }

    public int getContentPaddingLeft() {
        int i7;
        int i10;
        if (this.f4560s != Integer.MIN_VALUE || this.f4561t != Integer.MIN_VALUE) {
            if (a() && (i10 = this.f4561t) != Integer.MIN_VALUE) {
                return i10;
            }
            if (!a() && (i7 = this.f4560s) != Integer.MIN_VALUE) {
                return i7;
            }
        }
        return this.f4556o;
    }

    public int getContentPaddingRight() {
        int i7;
        int i10;
        if (this.f4560s != Integer.MIN_VALUE || this.f4561t != Integer.MIN_VALUE) {
            if (a() && (i10 = this.f4560s) != Integer.MIN_VALUE) {
                return i10;
            }
            if (!a() && (i7 = this.f4561t) != Integer.MIN_VALUE) {
                return i7;
            }
        }
        return this.f4558q;
    }

    public final int getContentPaddingStart() {
        int i7 = this.f4560s;
        if (i7 != Integer.MIN_VALUE) {
            return i7;
        }
        return a() ? this.f4558q : this.f4556o;
    }

    public int getContentPaddingTop() {
        return this.f4557p;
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
        return this.f4553l;
    }

    public ColorStateList getStrokeColor() {
        return this.j;
    }

    public float getStrokeWidth() {
        return this.f4554m;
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
        canvas.drawPath(this.f4555n, this.f4550h);
        if (this.j == null) {
            return;
        }
        Paint paint = this.f4549g;
        paint.setStrokeWidth(this.f4554m);
        int colorForState = this.j.getColorForState(getDrawableState(), this.j.getDefaultColor());
        if (this.f4554m <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f4551i, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (!this.f4562u && isLayoutDirectionResolved()) {
            this.f4562u = true;
            if (!isPaddingRelative() && this.f4560s == Integer.MIN_VALUE && this.f4561t == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        b(i7, i10);
    }

    @Override // android.view.View
    public final void setPadding(int i7, int i10, int i11, int i12) {
        super.setPadding(getContentPaddingLeft() + i7, getContentPaddingTop() + i10, getContentPaddingRight() + i11, getContentPaddingBottom() + i12);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i7, int i10, int i11, int i12) {
        super.setPaddingRelative(getContentPaddingStart() + i7, getContentPaddingTop() + i10, getContentPaddingEnd() + i11, getContentPaddingBottom() + i12);
    }

    @Override // w6.x
    public void setShapeAppearanceModel(m mVar) {
        this.f4553l = mVar;
        h hVar = this.f4552k;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        b(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i7) {
        setStrokeColor(d.q(getContext(), i7));
    }

    public void setStrokeWidth(float f2) {
        if (this.f4554m != f2) {
            this.f4554m = f2;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i7) {
        setStrokeWidth(getResources().getDimensionPixelSize(i7));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4546v;
        super(a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.d = n.f10109a;
        this.f4551i = new Path();
        this.f4562u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f4550h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f4547e = new RectF();
        this.f4548f = new RectF();
        this.f4555n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.ShapeableImageView, i7, i10);
        this.j = z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.ShapeableImageView_strokeColor);
        this.f4554m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPadding, 0);
        this.f4556o = dimensionPixelSize;
        this.f4557p = dimensionPixelSize;
        this.f4558q = dimensionPixelSize;
        this.f4559r = dimensionPixelSize;
        this.f4556o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.f4557p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.f4558q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.f4559r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.f4560s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.f4561t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f4549g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f4553l = m.b(context2, attributeSet, i7, i10).a();
        setOutlineProvider(new b(this));
    }
}
