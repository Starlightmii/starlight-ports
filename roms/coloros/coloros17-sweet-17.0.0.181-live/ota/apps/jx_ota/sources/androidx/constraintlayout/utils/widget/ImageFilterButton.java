package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.R$styleable;
import o.a;
import o.c;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1184b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f1185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewOutlineProvider f1186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f1187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable[] f1188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayerDrawable f1189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1190j;

    public ImageFilterButton(Context context) {
        super(context);
        this.f1183a = new c();
        this.f1184b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.f1190j = true;
        setPadding(0, 0, 0, 0);
    }

    private void setOverlay(boolean z10) {
        this.f1190j = z10;
    }

    public final void a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.f1184b = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1190j));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f1188h = drawableArr;
                drawableArr[0] = getDrawable();
                this.f1188h[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f1188h);
                this.f1189i = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f1184b * 255.0f));
                super.setImageDrawable(this.f1189i);
            }
        }
    }

    public float getContrast() {
        return this.f1183a.f11929f;
    }

    public float getCrossfade() {
        return this.f1184b;
    }

    public float getRound() {
        return this.d;
    }

    public float getRoundPercent() {
        return this.c;
    }

    public float getSaturation() {
        return this.f1183a.f11928e;
    }

    public float getWarmth() {
        return this.f1183a.f11930g;
    }

    public void setBrightness(float f3) {
        c cVar = this.f1183a;
        cVar.d = f3;
        cVar.a(this);
    }

    public void setContrast(float f3) {
        c cVar = this.f1183a;
        cVar.f11929f = f3;
        cVar.a(this);
    }

    public void setCrossfade(float f3) {
        this.f1184b = f3;
        if (this.f1188h != null) {
            if (!this.f1190j) {
                this.f1189i.getDrawable(0).setAlpha((int) ((1.0f - this.f1184b) * 255.0f));
            }
            this.f1189i.getDrawable(1).setAlpha((int) (this.f1184b * 255.0f));
            super.setImageDrawable(this.f1189i);
        }
    }

    public void setRound(float f3) {
        if (Float.isNaN(f3)) {
            this.d = f3;
            float f10 = this.c;
            this.c = -1.0f;
            setRoundPercent(f10);
            return;
        }
        boolean z10 = this.d != f3;
        this.d = f3;
        if (f3 != 0.0f) {
            if (this.f1185e == null) {
                this.f1185e = new Path();
            }
            if (this.f1187g == null) {
                this.f1187g = new RectF();
            }
            if (this.f1186f == null) {
                a aVar = new a(this, 1);
                this.f1186f = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            this.f1187g.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1185e.reset();
            Path path = this.f1185e;
            RectF rectF = this.f1187g;
            float f11 = this.d;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f3) {
        boolean z10 = this.c != f3;
        this.c = f3;
        if (f3 != 0.0f) {
            if (this.f1185e == null) {
                this.f1185e = new Path();
            }
            if (this.f1187g == null) {
                this.f1187g = new RectF();
            }
            if (this.f1186f == null) {
                a aVar = new a(this, 0);
                this.f1186f = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.c) / 2.0f;
            this.f1187g.set(0.0f, 0.0f, width, height);
            this.f1185e.reset();
            this.f1185e.addRoundRect(this.f1187g, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f3) {
        c cVar = this.f1183a;
        cVar.f11928e = f3;
        cVar.a(this);
    }

    public void setWarmth(float f3) {
        c cVar = this.f1183a;
        cVar.f11930g = f3;
        cVar.a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1183a = new c();
        this.f1184b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.f1190j = true;
        a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f1183a = new c();
        this.f1184b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.f1190j = true;
        a(attributeSet);
    }
}
