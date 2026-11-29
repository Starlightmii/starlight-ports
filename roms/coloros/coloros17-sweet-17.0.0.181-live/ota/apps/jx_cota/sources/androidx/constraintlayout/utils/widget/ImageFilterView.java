package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.R$styleable;
import pa.e;
import u.b;
import u.c;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f1017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f1018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1020i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Path f1021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ViewOutlineProvider f1022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public RectF f1023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable[] f1024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LayerDrawable f1025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1027q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1028r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1029s;

    public ImageFilterView(Context context) {
        super(context);
        this.d = new c();
        this.f1016e = true;
        this.f1017f = null;
        this.f1018g = null;
        this.f1019h = 0.0f;
        this.f1020i = 0.0f;
        this.j = Float.NaN;
        this.f1024n = new Drawable[2];
        this.f1026p = Float.NaN;
        this.f1027q = Float.NaN;
        this.f1028r = Float.NaN;
        this.f1029s = Float.NaN;
    }

    private void setOverlay(boolean z10) {
        this.f1016e = z10;
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f1017f = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.f1019h = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R$styleable.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_brightness) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1016e));
                } else if (index == R$styleable.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f1026p));
                } else if (index == R$styleable.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f1027q));
                } else if (index == R$styleable.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f1029s));
                } else if (index == R$styleable.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f1028r));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f1018g = drawable;
            Drawable drawable2 = this.f1017f;
            Drawable[] drawableArr = this.f1024n;
            if (drawable2 == null || drawable == null) {
                Drawable drawable3 = getDrawable();
                this.f1018g = drawable3;
                if (drawable3 != null) {
                    Drawable drawableMutate = drawable3.mutate();
                    this.f1018g = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f1018g = drawableMutate2;
            drawableArr[0] = drawableMutate2;
            drawableArr[1] = this.f1017f.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f1025o = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f1019h * 255.0f));
            if (!this.f1016e) {
                this.f1025o.getDrawable(0).setAlpha((int) ((1.0f - this.f1019h) * 255.0f));
            }
            super.setImageDrawable(this.f1025o);
        }
    }

    public final void b() {
        if (Float.isNaN(this.f1026p) && Float.isNaN(this.f1027q) && Float.isNaN(this.f1028r) && Float.isNaN(this.f1029s)) {
            return;
        }
        float f2 = Float.isNaN(this.f1026p) ? 0.0f : this.f1026p;
        float f10 = Float.isNaN(this.f1027q) ? 0.0f : this.f1027q;
        float f11 = Float.isNaN(this.f1028r) ? 1.0f : this.f1028r;
        float f12 = Float.isNaN(this.f1029s) ? 0.0f : this.f1029s;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f13 = f11 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f13, f13);
        float f14 = intrinsicWidth * f13;
        float f15 = f13 * intrinsicHeight;
        matrix.postTranslate(((((width - f14) * f2) + width) - f14) * 0.5f, ((((height - f15) * f10) + height) - f15) * 0.5f);
        matrix.postRotate(f12, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void c() {
        if (Float.isNaN(this.f1026p) && Float.isNaN(this.f1027q) && Float.isNaN(this.f1028r) && Float.isNaN(this.f1029s)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            b();
        }
    }

    public float getBrightness() {
        return this.d.d;
    }

    public float getContrast() {
        return this.d.f9499f;
    }

    public float getCrossfade() {
        return this.f1019h;
    }

    public float getImagePanX() {
        return this.f1026p;
    }

    public float getImagePanY() {
        return this.f1027q;
    }

    public float getImageRotate() {
        return this.f1029s;
    }

    public float getImageZoom() {
        return this.f1028r;
    }

    public float getRound() {
        return this.j;
    }

    public float getRoundPercent() {
        return this.f1020i;
    }

    public float getSaturation() {
        return this.d.f9498e;
    }

    public float getWarmth() {
        return this.d.f9500g;
    }

    @Override // android.view.View
    public final void layout(int i7, int i10, int i11, int i12) {
        super.layout(i7, i10, i11, i12);
        b();
    }

    public void setAltImageResource(int i7) {
        Drawable drawableMutate = e.n(getContext(), i7).mutate();
        this.f1017f = drawableMutate;
        Drawable drawable = this.f1018g;
        Drawable[] drawableArr = this.f1024n;
        drawableArr[0] = drawable;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1025o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1019h);
    }

    public void setBrightness(float f2) {
        c cVar = this.d;
        cVar.d = f2;
        cVar.a(this);
    }

    public void setContrast(float f2) {
        c cVar = this.d;
        cVar.f9499f = f2;
        cVar.a(this);
    }

    public void setCrossfade(float f2) {
        this.f1019h = f2;
        if (this.f1024n != null) {
            if (!this.f1016e) {
                this.f1025o.getDrawable(0).setAlpha((int) ((1.0f - this.f1019h) * 255.0f));
            }
            this.f1025o.getDrawable(1).setAlpha((int) (this.f1019h * 255.0f));
            super.setImageDrawable(this.f1025o);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f1017f == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f1018g = drawableMutate;
        Drawable[] drawableArr = this.f1024n;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1017f;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1025o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1019h);
    }

    public void setImagePanX(float f2) {
        this.f1026p = f2;
        c();
    }

    public void setImagePanY(float f2) {
        this.f1027q = f2;
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i7) {
        if (this.f1017f == null) {
            super.setImageResource(i7);
            return;
        }
        Drawable drawableMutate = e.n(getContext(), i7).mutate();
        this.f1018g = drawableMutate;
        Drawable[] drawableArr = this.f1024n;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1017f;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1025o = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1019h);
    }

    public void setImageRotate(float f2) {
        this.f1029s = f2;
        c();
    }

    public void setImageZoom(float f2) {
        this.f1028r = f2;
        c();
    }

    public void setRound(float f2) {
        if (Float.isNaN(f2)) {
            this.j = f2;
            float f10 = this.f1020i;
            this.f1020i = -1.0f;
            setRoundPercent(f10);
            return;
        }
        boolean z10 = this.j != f2;
        this.j = f2;
        if (f2 != 0.0f) {
            if (this.f1021k == null) {
                this.f1021k = new Path();
            }
            if (this.f1023m == null) {
                this.f1023m = new RectF();
            }
            if (this.f1022l == null) {
                b bVar = new b(this, 1);
                this.f1022l = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f1023m.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1021k.reset();
            Path path = this.f1021k;
            RectF rectF = this.f1023m;
            float f11 = this.j;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f2) {
        boolean z10 = this.f1020i != f2;
        this.f1020i = f2;
        if (f2 != 0.0f) {
            if (this.f1021k == null) {
                this.f1021k = new Path();
            }
            if (this.f1023m == null) {
                this.f1023m = new RectF();
            }
            if (this.f1022l == null) {
                b bVar = new b(this, 0);
                this.f1022l = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1020i) / 2.0f;
            this.f1023m.set(0.0f, 0.0f, width, height);
            this.f1021k.reset();
            this.f1021k.addRoundRect(this.f1023m, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f2) {
        c cVar = this.d;
        cVar.f9498e = f2;
        cVar.a(this);
    }

    public void setWarmth(float f2) {
        c cVar = this.d;
        cVar.f9500g = f2;
        cVar.a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new c();
        this.f1016e = true;
        this.f1017f = null;
        this.f1018g = null;
        this.f1019h = 0.0f;
        this.f1020i = 0.0f;
        this.j = Float.NaN;
        this.f1024n = new Drawable[2];
        this.f1026p = Float.NaN;
        this.f1027q = Float.NaN;
        this.f1028r = Float.NaN;
        this.f1029s = Float.NaN;
        a(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.d = new c();
        this.f1016e = true;
        this.f1017f = null;
        this.f1018g = null;
        this.f1019h = 0.0f;
        this.f1020i = 0.0f;
        this.j = Float.NaN;
        this.f1024n = new Drawable[2];
        this.f1026p = Float.NaN;
        this.f1027q = Float.NaN;
        this.f1028r = Float.NaN;
        this.f1029s = Float.NaN;
        a(attributeSet);
    }
}
