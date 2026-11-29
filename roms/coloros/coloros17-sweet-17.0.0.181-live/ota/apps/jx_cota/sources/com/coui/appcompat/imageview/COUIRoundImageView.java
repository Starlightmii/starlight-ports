package com.coui.appcompat.imageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatImageView;
import b5.a;
import b5.b;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$styleable;
import pa.e;
import y8.c;

/* JADX INFO: loaded from: classes.dex */
public class COUIRoundImageView extends AppCompatImageView {
    public int A;
    public float B;
    public Drawable C;
    public Bitmap D;
    public float E;
    public Paint F;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f3305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f3307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3309i;
    public RectF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RectF f3310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Drawable f3311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f3312m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public BitmapShader f3317r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3319t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3320u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Paint f3321v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f3322w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Matrix f3324y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public BitmapShader f3325z;

    public COUIRoundImageView(Context context) {
        super(context);
        this.d = new RectF();
        this.f3305e = new RectF();
        this.f3323x = 2;
        this.f3324y = new Matrix();
        this.f3307g = context;
        Paint paint = new Paint();
        this.f3321v = paint;
        paint.setAntiAlias(true);
        a();
        Paint paint2 = new Paint();
        this.f3322w = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R$color.coui_roundimageview_outcircle_color));
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(Paint.Style.STROKE);
        this.f3306f = 0;
        this.A = getResources().getDimensionPixelSize(R$dimen.coui_roundimageview_default_radius);
        setupShader(getDrawable());
    }

    private void setupShader(Drawable drawable) {
        Bitmap bitmap;
        Drawable drawable2 = getDrawable();
        this.C = drawable2;
        if (drawable2 == null || drawable == null) {
            return;
        }
        if (drawable2 != drawable) {
            this.C = drawable;
        }
        this.f3318s = this.C.getIntrinsicWidth();
        this.f3319t = this.C.getIntrinsicHeight();
        Drawable drawable3 = this.C;
        if (drawable3 instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable3).getBitmap();
        } else {
            int iMax = Math.max(1, drawable3.getIntrinsicHeight());
            int iMax2 = Math.max(1, drawable3.getIntrinsicWidth());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax2, iMax, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable3.setBounds(0, 0, iMax2, iMax);
            drawable3.draw(canvas);
            bitmap = bitmapCreateBitmap;
        }
        this.D = bitmap;
        if (this.f3306f == 2) {
            Matrix matrix = this.f3324y;
            matrix.reset();
            int i7 = this.f3315p;
            float f2 = i7;
            float f10 = (f2 * 1.0f) / this.f3318s;
            float f11 = this.f3316q;
            float f12 = (f11 * 1.0f) / this.f3319t;
            if (f10 <= 1.0f) {
                f10 = 1.0f;
            }
            float fMax = Math.max(f10, f12 > 1.0f ? f12 : 1.0f);
            float f13 = (f2 - (this.f3318s * fMax)) * 0.5f;
            float f14 = (f11 - (this.f3319t * fMax)) * 0.5f;
            matrix.setScale(fMax, fMax);
            float f15 = this.f3320u / 2.0f;
            matrix.postTranslate(((int) (f13 + 0.5f)) + f15, f15 + ((int) (f14 + 0.5f)));
            Bitmap bitmap2 = this.D;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
            this.f3317r = bitmapShader;
            bitmapShader.setLocalMatrix(matrix);
            Paint paint = this.f3321v;
            paint.setShader(this.f3317r);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            int i10 = this.f3313n;
            int i11 = this.f3314o;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i10, i11, config);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            int i12 = i7 / 2;
            this.f3309i = i12;
            Path path = (Path) a.f2621a.f10811b;
            b.a(path, this.d, i12);
            canvas2.drawPath(path, paint);
            Drawable drawable4 = this.f3311l;
            drawable4.setBounds(0, 0, i10, i11);
            drawable4.draw(canvas2);
            this.f3312m = bitmapCreateBitmap2;
            this.f3317r = new BitmapShader(this.f3312m, tileMode, tileMode);
        }
        Bitmap bitmap3 = this.D;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        Bitmap bitmap4 = this.D;
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        this.f3325z = new BitmapShader(bitmap4, tileMode2, tileMode2);
    }

    public final void a() {
        Paint paint = new Paint();
        this.F = paint;
        paint.setStrokeWidth(this.f3323x);
        this.F.setStyle(Paint.Style.STROKE);
        this.F.setAntiAlias(true);
        this.F.setColor(getResources().getColor(R$color.coui_border));
    }

    public final void b() {
        int i7 = this.f3313n;
        float f2 = this.f3314o;
        RectF rectF = this.f3305e;
        rectF.set(0.0f, 0.0f, i7, f2);
        this.f3320u = i7 - this.f3315p;
        RectF rectF2 = this.d;
        rectF2.set(rectF);
        int i10 = this.f3320u;
        rectF2.inset(i10 / 2, i10 / 2);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.C != null) {
            this.C.setState(getDrawableState());
            setupShader(this.C);
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        this.E = 1.0f;
        Bitmap bitmap = this.D;
        Paint paint = this.f3321v;
        if (bitmap != null && !bitmap.isRecycled()) {
            int i7 = this.f3306f;
            Matrix matrix = this.f3324y;
            if (i7 == 0) {
                this.E = (this.A * 1.0f) / Math.min(this.D.getWidth(), this.D.getHeight());
            } else if (i7 == 1) {
                this.E = Math.max((getWidth() * 1.0f) / this.D.getWidth(), (getHeight() * 1.0f) / this.D.getHeight());
            } else if (i7 == 2) {
                this.E = Math.max((getWidth() * 1.0f) / this.f3313n, (getHeight() * 1.0f) / this.f3314o);
                matrix.reset();
                float f2 = this.E;
                matrix.setScale(f2, f2);
                this.f3317r.setLocalMatrix(matrix);
                paint.setShader(this.f3317r);
                canvas.drawRect(this.j, paint);
                return;
            }
            float width = ((float) getWidth()) < ((float) this.D.getWidth()) * this.E ? (getWidth() - (this.D.getWidth() * this.E)) / 2.0f : 0.0f;
            float height = ((float) getHeight()) < ((float) this.D.getHeight()) * this.E ? (getHeight() - (this.D.getHeight() * this.E)) / 2.0f : 0.0f;
            float f10 = this.E;
            matrix.setScale(f10, f10);
            matrix.postTranslate(width, height);
            BitmapShader bitmapShader = this.f3325z;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(this.f3325z);
            }
        }
        int i10 = this.f3306f;
        Paint paint2 = this.f3322w;
        if (i10 == 0) {
            if (!this.f3308h) {
                float f11 = this.B;
                canvas.drawCircle(f11, f11, f11, paint);
                return;
            } else {
                float f12 = this.B;
                canvas.drawCircle(f12, f12, f12, paint);
                float f13 = this.B;
                canvas.drawCircle(f13, f13, f13 - 0.5f, paint2);
                return;
            }
        }
        if (i10 == 1) {
            if (this.j == null) {
                this.j = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            }
            RectF rectF = this.f3310k;
            int i11 = this.f3323x;
            if (rectF == null) {
                float f14 = i11 / 2.0f;
                this.f3310k = new RectF(f14, f14, getWidth() - f14, getHeight() - f14);
            }
            if (!this.f3308h) {
                c cVar = a.f2621a;
                RectF rectF2 = this.j;
                float f15 = this.f3309i;
                Path path = (Path) cVar.f10811b;
                b.a(path, rectF2, f15);
                canvas.drawPath(path, paint);
                return;
            }
            c cVar2 = a.f2621a;
            RectF rectF3 = this.j;
            float f16 = this.f3309i;
            Path path2 = (Path) cVar2.f10811b;
            b.a(path2, rectF3, f16);
            canvas.drawPath(path2, paint);
            RectF rectF4 = this.f3310k;
            float f17 = this.f3309i - (i11 / 2.0f);
            Path path3 = (Path) cVar2.f10811b;
            b.a(path3, rectF4, f17);
            canvas.drawPath(path3, paint2);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.f3306f == 0) {
            int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
            if (iMin == 0) {
                iMin = this.A;
            }
            this.A = iMin;
            this.B = iMin / 2.0f;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        int i13 = this.f3306f;
        if (i13 == 1 || i13 == 2) {
            this.j = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            float f2 = this.f3323x / 2.0f;
            this.f3310k = new RectF(f2, f2, getWidth() - f2, getHeight() - f2);
        }
    }

    public void setBorderRectRadius(int i7) {
        this.f3309i = i7;
        invalidate();
    }

    public void setHasBorder(boolean z10) {
        this.f3308h = z10;
    }

    public void setHasDefaultPic(boolean z10) {
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        setupShader(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i7) {
        super.setImageResource(i7);
        setupShader(e.n(this.f3307g, i7));
    }

    public void setOutCircleColor(int i7) {
        this.f3322w.setColor(i7);
        invalidate();
    }

    public void setType(int i7) {
        if (this.f3306f != i7) {
            this.f3306f = i7;
            if (i7 == 0) {
                int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
                if (iMin == 0) {
                    iMin = this.A;
                }
                this.A = iMin;
                this.B = iMin / 2.0f;
            }
            invalidate();
        }
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new RectF();
        this.f3305e = new RectF();
        this.f3323x = 2;
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.f3324y = new Matrix();
        this.f3307g = context;
        Paint paint = new Paint();
        this.f3321v = paint;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        a();
        Paint paint2 = new Paint();
        this.f3322w = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(2);
        paint2.setStyle(Paint.Style.STROKE);
        Drawable drawable = context.getResources().getDrawable(R$drawable.coui_round_image_view_shadow);
        this.f3311l = drawable;
        this.f3313n = drawable.getIntrinsicWidth();
        this.f3314o = drawable.getIntrinsicHeight();
        int dimension = (int) context.getResources().getDimension(R$dimen.coui_roundimageView_src_width);
        this.f3315p = dimension;
        this.f3316q = dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRoundImageView);
        this.f3309i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRoundImageView_couiBorderRadius, (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        this.f3306f = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIRoundImageView_couiType, 0);
        this.f3308h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasBorder, false);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasDefaultPic, true);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUIRoundImageView_couiRoundImageViewOutCircleColor, getResources().getColor(R$color.coui_roundimageview_outcircle_color_dark)));
        b();
        setupShader(getDrawable());
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.d = new RectF();
        this.f3305e = new RectF();
        this.f3323x = 2;
        b();
    }
}
