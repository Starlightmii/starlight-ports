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
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$styleable;
import hg.c;
import i2.a;
import nd.b;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public class COUIRoundImageView extends AppCompatImageView {
    public int A;
    public final Paint B;
    public final Paint C;
    public final int D;
    public final Matrix E;
    public BitmapShader F;
    public int G;
    public float H;
    public Drawable I;
    public Bitmap J;
    public float K;
    public Paint L;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f3626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f3628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f3631j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RectF f3632p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Drawable f3633r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bitmap f3634s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3635t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f3636u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3637v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3638w;
    public BitmapShader x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3639y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3640z;

    public COUIRoundImageView(Context context) {
        super(context);
        this.d = new RectF();
        this.f3626e = new RectF();
        this.D = 2;
        this.E = new Matrix();
        this.f3628g = context;
        Paint paint = new Paint();
        this.B = paint;
        paint.setAntiAlias(true);
        a();
        Paint paint2 = new Paint();
        this.C = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R$color.coui_roundimageview_outcircle_color));
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(Paint.Style.STROKE);
        this.f3627f = 0;
        this.G = getResources().getDimensionPixelSize(R$dimen.coui_roundimageview_default_radius);
        setupShader(getDrawable());
    }

    private void setupShader(Drawable drawable) {
        Bitmap bitmap;
        Drawable drawable2 = getDrawable();
        this.I = drawable2;
        if (drawable2 == null || drawable == null) {
            return;
        }
        if (drawable2 != drawable) {
            this.I = drawable;
        }
        this.f3639y = this.I.getIntrinsicWidth();
        this.f3640z = this.I.getIntrinsicHeight();
        Drawable drawable3 = this.I;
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
        this.J = bitmap;
        if (this.f3627f == 2) {
            Matrix matrix = this.E;
            matrix.reset();
            int i9 = this.f3637v;
            float f3 = i9;
            float f10 = (f3 * 1.0f) / this.f3639y;
            float f11 = this.f3638w;
            float f12 = (f11 * 1.0f) / this.f3640z;
            if (f10 <= 1.0f) {
                f10 = 1.0f;
            }
            float fMax = Math.max(f10, f12 > 1.0f ? f12 : 1.0f);
            float f13 = (f3 - (this.f3639y * fMax)) * 0.5f;
            float f14 = (f11 - (this.f3640z * fMax)) * 0.5f;
            matrix.setScale(fMax, fMax);
            float f15 = this.A / 2.0f;
            matrix.postTranslate(((int) (f13 + 0.5f)) + f15, f15 + ((int) (f14 + 0.5f)));
            Bitmap bitmap2 = this.J;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
            this.x = bitmapShader;
            bitmapShader.setLocalMatrix(matrix);
            Paint paint = this.B;
            paint.setShader(this.x);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            int i10 = this.f3635t;
            int i11 = this.f3636u;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i10, i11, config);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            int i12 = i9 / 2;
            this.f3630i = i12;
            Path path = (Path) a.f9742a.f11912a;
            d.H(path, this.d, i12);
            canvas2.drawPath(path, paint);
            Drawable drawable4 = this.f3633r;
            drawable4.setBounds(0, 0, i10, i11);
            drawable4.draw(canvas2);
            this.f3634s = bitmapCreateBitmap2;
            this.x = new BitmapShader(this.f3634s, tileMode, tileMode);
        }
        Bitmap bitmap3 = this.J;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        Bitmap bitmap4 = this.J;
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        this.F = new BitmapShader(bitmap4, tileMode2, tileMode2);
    }

    public final void a() {
        Paint paint = new Paint();
        this.L = paint;
        paint.setStrokeWidth(this.D);
        this.L.setStyle(Paint.Style.STROKE);
        this.L.setAntiAlias(true);
        this.L.setColor(getResources().getColor(R$color.coui_border));
    }

    public final void b() {
        int i9 = this.f3635t;
        float f3 = this.f3636u;
        RectF rectF = this.f3626e;
        rectF.set(0.0f, 0.0f, i9, f3);
        this.A = i9 - this.f3637v;
        RectF rectF2 = this.d;
        rectF2.set(rectF);
        int i10 = this.A;
        rectF2.inset(i10 / 2, i10 / 2);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.I != null) {
            this.I.setState(getDrawableState());
            setupShader(this.I);
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        this.K = 1.0f;
        Bitmap bitmap = this.J;
        Paint paint = this.B;
        if (bitmap != null && !bitmap.isRecycled()) {
            int i9 = this.f3627f;
            Matrix matrix = this.E;
            if (i9 == 0) {
                this.K = (this.G * 1.0f) / Math.min(this.J.getWidth(), this.J.getHeight());
            } else if (i9 == 1) {
                this.K = Math.max((getWidth() * 1.0f) / this.J.getWidth(), (getHeight() * 1.0f) / this.J.getHeight());
            } else if (i9 == 2) {
                this.K = Math.max((getWidth() * 1.0f) / this.f3635t, (getHeight() * 1.0f) / this.f3636u);
                matrix.reset();
                float f3 = this.K;
                matrix.setScale(f3, f3);
                this.x.setLocalMatrix(matrix);
                paint.setShader(this.x);
                canvas.drawRect(this.f3631j, paint);
                return;
            }
            float width = ((float) getWidth()) < ((float) this.J.getWidth()) * this.K ? (getWidth() - (this.J.getWidth() * this.K)) / 2.0f : 0.0f;
            float height = ((float) getHeight()) < ((float) this.J.getHeight()) * this.K ? (getHeight() - (this.J.getHeight() * this.K)) / 2.0f : 0.0f;
            float f10 = this.K;
            matrix.setScale(f10, f10);
            matrix.postTranslate(width, height);
            BitmapShader bitmapShader = this.F;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(this.F);
            }
        }
        int i10 = this.f3627f;
        Paint paint2 = this.C;
        if (i10 == 0) {
            if (!this.f3629h) {
                float f11 = this.H;
                canvas.drawCircle(f11, f11, f11, paint);
                return;
            } else {
                float f12 = this.H;
                canvas.drawCircle(f12, f12, f12, paint);
                float f13 = this.H;
                canvas.drawCircle(f13, f13, f13 - 0.5f, paint2);
                return;
            }
        }
        if (i10 == 1) {
            if (this.f3631j == null) {
                this.f3631j = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            }
            RectF rectF = this.f3632p;
            int i11 = this.D;
            if (rectF == null) {
                float f14 = i11 / 2.0f;
                this.f3632p = new RectF(f14, f14, getWidth() - f14, getHeight() - f14);
            }
            if (!this.f3629h) {
                b bVar = a.f9742a;
                RectF rectF2 = this.f3631j;
                float f15 = this.f3630i;
                Path path = (Path) bVar.f11912a;
                d.H(path, rectF2, f15);
                canvas.drawPath(path, paint);
                return;
            }
            b bVar2 = a.f9742a;
            RectF rectF3 = this.f3631j;
            float f16 = this.f3630i;
            Path path2 = (Path) bVar2.f11912a;
            d.H(path2, rectF3, f16);
            canvas.drawPath(path2, paint);
            RectF rectF4 = this.f3632p;
            float f17 = this.f3630i - (i11 / 2.0f);
            Path path3 = (Path) bVar2.f11912a;
            d.H(path3, rectF4, f17);
            canvas.drawPath(path3, paint2);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f3627f == 0) {
            int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
            if (iMin == 0) {
                iMin = this.G;
            }
            this.G = iMin;
            this.H = iMin / 2.0f;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        int i13 = this.f3627f;
        if (i13 == 1 || i13 == 2) {
            this.f3631j = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            float f3 = this.D / 2.0f;
            this.f3632p = new RectF(f3, f3, getWidth() - f3, getHeight() - f3);
        }
    }

    public void setBorderRectRadius(int i9) {
        this.f3630i = i9;
        invalidate();
    }

    public void setHasBorder(boolean z10) {
        this.f3629h = z10;
    }

    public void setHasDefaultPic(boolean z10) {
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        setupShader(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i9) {
        super.setImageResource(i9);
        setupShader(c.s(this.f3628g, i9));
    }

    public void setOutCircleColor(int i9) {
        this.C.setColor(i9);
        invalidate();
    }

    public void setType(int i9) {
        if (this.f3627f != i9) {
            this.f3627f = i9;
            if (i9 == 0) {
                int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
                if (iMin == 0) {
                    iMin = this.G;
                }
                this.G = iMin;
                this.H = iMin / 2.0f;
            }
            invalidate();
        }
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new RectF();
        this.f3626e = new RectF();
        this.D = 2;
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.E = new Matrix();
        this.f3628g = context;
        Paint paint = new Paint();
        this.B = paint;
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        a();
        Paint paint2 = new Paint();
        this.C = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(2);
        paint2.setStyle(Paint.Style.STROKE);
        Drawable drawable = context.getResources().getDrawable(R$drawable.coui_round_image_view_shadow);
        this.f3633r = drawable;
        this.f3635t = drawable.getIntrinsicWidth();
        this.f3636u = drawable.getIntrinsicHeight();
        int dimension = (int) context.getResources().getDimension(R$dimen.coui_roundimageView_src_width);
        this.f3637v = dimension;
        this.f3638w = dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRoundImageView);
        this.f3630i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRoundImageView_couiBorderRadius, (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        this.f3627f = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIRoundImageView_couiType, 0);
        this.f3629h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasBorder, false);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasDefaultPic, true);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUIRoundImageView_couiRoundImageViewOutCircleColor, getResources().getColor(R$color.coui_roundimageview_outcircle_color_dark)));
        b();
        setupShader(getDrawable());
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.d = new RectF();
        this.f3626e = new RectF();
        this.D = 2;
        b();
    }
}
