package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.R$styleable;
import o.b;
import o.c;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f1195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewOutlineProvider f1196j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RectF f1197p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable[] f1198r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LayerDrawable f1199s;

    public ImageFilterView(Context context) {
        super(context);
        this.d = new c();
        this.f1191e = true;
        this.f1192f = 0.0f;
        this.f1193g = 0.0f;
        this.f1194h = Float.NaN;
    }

    private void setOverlay(boolean z10) {
        this.f1191e = z10;
    }

    public final void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.f1192f = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f1191e));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f1198r = drawableArr;
                drawableArr[0] = getDrawable();
                this.f1198r[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f1198r);
                this.f1199s = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f1192f * 255.0f));
                super.setImageDrawable(this.f1199s);
            }
        }
    }

    public float getBrightness() {
        return this.d.d;
    }

    public float getContrast() {
        return this.d.f11929f;
    }

    public float getCrossfade() {
        return this.f1192f;
    }

    public float getRound() {
        return this.f1194h;
    }

    public float getRoundPercent() {
        return this.f1193g;
    }

    public float getSaturation() {
        return this.d.f11928e;
    }

    public float getWarmth() {
        return this.d.f11930g;
    }

    public void setBrightness(float f3) {
        c cVar = this.d;
        cVar.d = f3;
        cVar.a(this);
    }

    public void setContrast(float f3) {
        c cVar = this.d;
        cVar.f11929f = f3;
        cVar.a(this);
    }

    public void setCrossfade(float f3) {
        this.f1192f = f3;
        if (this.f1198r != null) {
            if (!this.f1191e) {
                this.f1199s.getDrawable(0).setAlpha((int) ((1.0f - this.f1192f) * 255.0f));
            }
            this.f1199s.getDrawable(1).setAlpha((int) (this.f1192f * 255.0f));
            super.setImageDrawable(this.f1199s);
        }
    }

    public void setRound(float f3) {
        if (Float.isNaN(f3)) {
            this.f1194h = f3;
            float f10 = this.f1193g;
            this.f1193g = -1.0f;
            setRoundPercent(f10);
            return;
        }
        boolean z10 = this.f1194h != f3;
        this.f1194h = f3;
        if (f3 != 0.0f) {
            if (this.f1195i == null) {
                this.f1195i = new Path();
            }
            if (this.f1197p == null) {
                this.f1197p = new RectF();
            }
            if (this.f1196j == null) {
                b bVar = new b(this, 1);
                this.f1196j = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f1197p.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1195i.reset();
            Path path = this.f1195i;
            RectF rectF = this.f1197p;
            float f11 = this.f1194h;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f3) {
        boolean z10 = this.f1193g != f3;
        this.f1193g = f3;
        if (f3 != 0.0f) {
            if (this.f1195i == null) {
                this.f1195i = new Path();
            }
            if (this.f1197p == null) {
                this.f1197p = new RectF();
            }
            if (this.f1196j == null) {
                b bVar = new b(this, 0);
                this.f1196j = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1193g) / 2.0f;
            this.f1197p.set(0.0f, 0.0f, width, height);
            this.f1195i.reset();
            this.f1195i.addRoundRect(this.f1197p, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f3) {
        c cVar = this.d;
        cVar.f11928e = f3;
        cVar.a(this);
    }

    public void setWarmth(float f3) {
        c cVar = this.d;
        cVar.f11930g = f3;
        cVar.a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new c();
        this.f1191e = true;
        this.f1192f = 0.0f;
        this.f1193g = 0.0f;
        this.f1194h = Float.NaN;
        a(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.d = new c();
        this.f1191e = true;
        this.f1192f = 0.0f;
        this.f1193g = 0.0f;
        this.f1194h = Float.NaN;
        a(attributeSet);
    }
}
