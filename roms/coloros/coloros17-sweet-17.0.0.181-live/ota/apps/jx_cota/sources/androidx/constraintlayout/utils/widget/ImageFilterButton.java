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
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.R$styleable;
import pa.e;
import u.a;
import u.c;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1004c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f1005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewOutlineProvider f1006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f1007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable[] f1008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayerDrawable f1009i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f1010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f1011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1012m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1013n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f1014o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1015p;

    public ImageFilterButton(Context context) {
        super(context);
        this.f1002a = new c();
        this.f1003b = 0.0f;
        this.f1004c = 0.0f;
        this.d = Float.NaN;
        this.f1008h = new Drawable[2];
        this.j = true;
        this.f1010k = null;
        this.f1011l = null;
        this.f1012m = Float.NaN;
        this.f1013n = Float.NaN;
        this.f1014o = Float.NaN;
        this.f1015p = Float.NaN;
        setPadding(0, 0, 0, 0);
    }

    private void setOverlay(boolean z10) {
        this.j = z10;
    }

    public final void a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f1010k = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.f1003b = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R$styleable.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.j));
                } else if (index == R$styleable.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f1012m));
                } else if (index == R$styleable.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f1013n));
                } else if (index == R$styleable.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f1015p));
                } else if (index == R$styleable.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f1014o));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f1011l = drawable;
            Drawable drawable2 = this.f1010k;
            Drawable[] drawableArr = this.f1008h;
            if (drawable2 == null || drawable == null) {
                Drawable drawable3 = getDrawable();
                this.f1011l = drawable3;
                if (drawable3 != null) {
                    Drawable drawableMutate = drawable3.mutate();
                    this.f1011l = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f1011l = drawableMutate2;
            drawableArr[0] = drawableMutate2;
            drawableArr[1] = this.f1010k.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f1009i = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f1003b * 255.0f));
            if (!this.j) {
                this.f1009i.getDrawable(0).setAlpha((int) ((1.0f - this.f1003b) * 255.0f));
            }
            super.setImageDrawable(this.f1009i);
        }
    }

    public final void b() {
        if (Float.isNaN(this.f1012m) && Float.isNaN(this.f1013n) && Float.isNaN(this.f1014o) && Float.isNaN(this.f1015p)) {
            return;
        }
        float f2 = Float.isNaN(this.f1012m) ? 0.0f : this.f1012m;
        float f10 = Float.isNaN(this.f1013n) ? 0.0f : this.f1013n;
        float f11 = Float.isNaN(this.f1014o) ? 1.0f : this.f1014o;
        float f12 = Float.isNaN(this.f1015p) ? 0.0f : this.f1015p;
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
        if (Float.isNaN(this.f1012m) && Float.isNaN(this.f1013n) && Float.isNaN(this.f1014o) && Float.isNaN(this.f1015p)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            b();
        }
    }

    public float getContrast() {
        return this.f1002a.f9499f;
    }

    public float getCrossfade() {
        return this.f1003b;
    }

    public float getImagePanX() {
        return this.f1012m;
    }

    public float getImagePanY() {
        return this.f1013n;
    }

    public float getImageRotate() {
        return this.f1015p;
    }

    public float getImageZoom() {
        return this.f1014o;
    }

    public float getRound() {
        return this.d;
    }

    public float getRoundPercent() {
        return this.f1004c;
    }

    public float getSaturation() {
        return this.f1002a.f9498e;
    }

    public float getWarmth() {
        return this.f1002a.f9500g;
    }

    @Override // android.view.View
    public final void layout(int i7, int i10, int i11, int i12) {
        super.layout(i7, i10, i11, i12);
        b();
    }

    public void setAltImageResource(int i7) {
        Drawable drawableMutate = e.n(getContext(), i7).mutate();
        this.f1010k = drawableMutate;
        Drawable drawable = this.f1011l;
        Drawable[] drawableArr = this.f1008h;
        drawableArr[0] = drawable;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1009i = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1003b);
    }

    public void setBrightness(float f2) {
        c cVar = this.f1002a;
        cVar.d = f2;
        cVar.a(this);
    }

    public void setContrast(float f2) {
        c cVar = this.f1002a;
        cVar.f9499f = f2;
        cVar.a(this);
    }

    public void setCrossfade(float f2) {
        this.f1003b = f2;
        if (this.f1008h != null) {
            if (!this.j) {
                this.f1009i.getDrawable(0).setAlpha((int) ((1.0f - this.f1003b) * 255.0f));
            }
            this.f1009i.getDrawable(1).setAlpha((int) (this.f1003b * 255.0f));
            super.setImageDrawable(this.f1009i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f1010k == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f1011l = drawableMutate;
        Drawable[] drawableArr = this.f1008h;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1010k;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1009i = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1003b);
    }

    public void setImagePanX(float f2) {
        this.f1012m = f2;
        c();
    }

    public void setImagePanY(float f2) {
        this.f1013n = f2;
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i7) {
        if (this.f1010k == null) {
            super.setImageResource(i7);
            return;
        }
        Drawable drawableMutate = e.n(getContext(), i7).mutate();
        this.f1011l = drawableMutate;
        Drawable[] drawableArr = this.f1008h;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f1010k;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f1009i = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f1003b);
    }

    public void setImageRotate(float f2) {
        this.f1015p = f2;
        c();
    }

    public void setImageZoom(float f2) {
        this.f1014o = f2;
        c();
    }

    public void setRound(float f2) {
        if (Float.isNaN(f2)) {
            this.d = f2;
            float f10 = this.f1004c;
            this.f1004c = -1.0f;
            setRoundPercent(f10);
            return;
        }
        boolean z10 = this.d != f2;
        this.d = f2;
        if (f2 != 0.0f) {
            if (this.f1005e == null) {
                this.f1005e = new Path();
            }
            if (this.f1007g == null) {
                this.f1007g = new RectF();
            }
            if (this.f1006f == null) {
                a aVar = new a(this, 1);
                this.f1006f = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            this.f1007g.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1005e.reset();
            Path path = this.f1005e;
            RectF rectF = this.f1007g;
            float f11 = this.d;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f2) {
        boolean z10 = this.f1004c != f2;
        this.f1004c = f2;
        if (f2 != 0.0f) {
            if (this.f1005e == null) {
                this.f1005e = new Path();
            }
            if (this.f1007g == null) {
                this.f1007g = new RectF();
            }
            if (this.f1006f == null) {
                a aVar = new a(this, 0);
                this.f1006f = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1004c) / 2.0f;
            this.f1007g.set(0.0f, 0.0f, width, height);
            this.f1005e.reset();
            this.f1005e.addRoundRect(this.f1007g, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f2) {
        c cVar = this.f1002a;
        cVar.f9498e = f2;
        cVar.a(this);
    }

    public void setWarmth(float f2) {
        c cVar = this.f1002a;
        cVar.f9500g = f2;
        cVar.a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1002a = new c();
        this.f1003b = 0.0f;
        this.f1004c = 0.0f;
        this.d = Float.NaN;
        this.f1008h = new Drawable[2];
        this.j = true;
        this.f1010k = null;
        this.f1011l = null;
        this.f1012m = Float.NaN;
        this.f1013n = Float.NaN;
        this.f1014o = Float.NaN;
        this.f1015p = Float.NaN;
        a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1002a = new c();
        this.f1003b = 0.0f;
        this.f1004c = 0.0f;
        this.d = Float.NaN;
        this.f1008h = new Drawable[2];
        this.j = true;
        this.f1010k = null;
        this.f1011l = null;
        this.f1012m = Float.NaN;
        this.f1013n = Float.NaN;
        this.f1014o = Float.NaN;
        this.f1015p = Float.NaN;
        a(attributeSet);
    }
}
