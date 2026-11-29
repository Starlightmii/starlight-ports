package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.R$attr;
import androidx.constraintlayout.widget.R$styleable;
import okhttp3.internal.http2.Settings;
import pa.d;
import t.b;
import u.e;

/* JADX INFO: loaded from: classes.dex */
public class MotionLabel extends View implements b {
    public float A;
    public float B;
    public Drawable C;
    public Matrix D;
    public Bitmap E;
    public BitmapShader F;
    public Matrix G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final Paint L;
    public int M;
    public Rect N;
    public Paint O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f1043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Path f1044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1045c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewOutlineProvider f1049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RectF f1050i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1051k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1052l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1053m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1054n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f1055o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1056p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f1057q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1058r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1059s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1060t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1061u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f1062v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1063w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1064x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1065y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1066z;

    public MotionLabel(Context context) {
        super(context);
        this.f1043a = new TextPaint();
        this.f1044b = new Path();
        this.f1045c = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.d = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1046e = false;
        this.f1047f = 0.0f;
        this.f1048g = Float.NaN;
        this.j = 48.0f;
        this.f1051k = Float.NaN;
        this.f1054n = 0.0f;
        this.f1055o = "Hello World";
        this.f1056p = true;
        this.f1057q = new Rect();
        this.f1058r = 1;
        this.f1059s = 1;
        this.f1060t = 1;
        this.f1061u = 1;
        this.f1063w = 8388659;
        this.f1064x = 0;
        this.f1065y = false;
        this.H = Float.NaN;
        this.I = Float.NaN;
        this.J = 0.0f;
        this.K = 0.0f;
        this.L = new Paint();
        this.M = 0;
        this.Q = Float.NaN;
        this.R = Float.NaN;
        this.S = Float.NaN;
        this.T = Float.NaN;
        b(context, null);
    }

    private float getHorizontalOffset() {
        float f2 = Float.isNaN(this.f1051k) ? 1.0f : this.j / this.f1051k;
        String str = this.f1055o;
        return ((this.J + 1.0f) * ((((Float.isNaN(this.A) ? getMeasuredWidth() : this.A) - getPaddingLeft()) - getPaddingRight()) - (this.f1043a.measureText(str, 0, str.length()) * f2))) / 2.0f;
    }

    private float getVerticalOffset() {
        float f2 = Float.isNaN(this.f1051k) ? 1.0f : this.j / this.f1051k;
        Paint.FontMetrics fontMetrics = this.f1043a.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.B) ? getMeasuredHeight() : this.B) - getPaddingTop()) - getPaddingBottom();
        float f10 = fontMetrics.descent;
        float f11 = fontMetrics.ascent;
        return (((1.0f - this.K) * (measuredHeight - ((f10 - f11) * f2))) / 2.0f) - (f2 * f11);
    }

    public final void a(float f2) {
        if (this.f1046e || f2 != 1.0f) {
            this.f1044b.reset();
            String str = this.f1055o;
            int length = str.length();
            TextPaint textPaint = this.f1043a;
            Rect rect = this.f1057q;
            textPaint.getTextBounds(str, 0, length, rect);
            this.f1043a.getTextPath(str, 0, length, 0.0f, 0.0f, this.f1044b);
            if (f2 != 1.0f) {
                Log.v("MotionLabel", d.h() + " scale " + f2);
                Matrix matrix = new Matrix();
                matrix.postScale(f2, f2);
                this.f1044b.transform(matrix);
            }
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.f1056p = false;
        }
    }

    public final void b(Context context, AttributeSet attributeSet) {
        Typeface typefaceCreate;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true);
        int i7 = typedValue.data;
        this.f1045c = i7;
        TextPaint textPaint = this.f1043a;
        textPaint.setColor(i7);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLabel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionLabel_android_text) {
                    setText(typedArrayObtainStyledAttributes.getText(index));
                } else if (index == R$styleable.MotionLabel_android_fontFamily) {
                    this.f1062v = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R$styleable.MotionLabel_scaleFromTextSize) {
                    this.f1051k = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.f1051k);
                } else if (index == R$styleable.MotionLabel_android_textSize) {
                    this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.j);
                } else if (index == R$styleable.MotionLabel_android_textStyle) {
                    this.f1052l = typedArrayObtainStyledAttributes.getInt(index, this.f1052l);
                } else if (index == R$styleable.MotionLabel_android_typeface) {
                    this.f1053m = typedArrayObtainStyledAttributes.getInt(index, this.f1053m);
                } else if (index == R$styleable.MotionLabel_android_textColor) {
                    this.f1045c = typedArrayObtainStyledAttributes.getColor(index, this.f1045c);
                } else if (index == R$styleable.MotionLabel_borderRound) {
                    float dimension = typedArrayObtainStyledAttributes.getDimension(index, this.f1048g);
                    this.f1048g = dimension;
                    setRound(dimension);
                } else if (index == R$styleable.MotionLabel_borderRoundPercent) {
                    float f2 = typedArrayObtainStyledAttributes.getFloat(index, this.f1047f);
                    this.f1047f = f2;
                    setRoundPercent(f2);
                } else if (index == R$styleable.MotionLabel_android_gravity) {
                    setGravity(typedArrayObtainStyledAttributes.getInt(index, -1));
                } else if (index == R$styleable.MotionLabel_android_autoSizeTextType) {
                    this.f1064x = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R$styleable.MotionLabel_textOutlineColor) {
                    this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
                    this.f1046e = true;
                } else if (index == R$styleable.MotionLabel_textOutlineThickness) {
                    this.f1054n = typedArrayObtainStyledAttributes.getDimension(index, this.f1054n);
                    this.f1046e = true;
                } else if (index == R$styleable.MotionLabel_textBackground) {
                    this.C = typedArrayObtainStyledAttributes.getDrawable(index);
                    this.f1046e = true;
                } else if (index == R$styleable.MotionLabel_textBackgroundPanX) {
                    this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                } else if (index == R$styleable.MotionLabel_textBackgroundPanY) {
                    this.R = typedArrayObtainStyledAttributes.getFloat(index, this.R);
                } else if (index == R$styleable.MotionLabel_textPanX) {
                    this.J = typedArrayObtainStyledAttributes.getFloat(index, this.J);
                } else if (index == R$styleable.MotionLabel_textPanY) {
                    this.K = typedArrayObtainStyledAttributes.getFloat(index, this.K);
                } else if (index == R$styleable.MotionLabel_textBackgroundRotate) {
                    this.T = typedArrayObtainStyledAttributes.getFloat(index, this.T);
                } else if (index == R$styleable.MotionLabel_textBackgroundZoom) {
                    this.S = typedArrayObtainStyledAttributes.getFloat(index, this.S);
                } else if (index == R$styleable.MotionLabel_textureHeight) {
                    this.H = typedArrayObtainStyledAttributes.getDimension(index, this.H);
                } else if (index == R$styleable.MotionLabel_textureWidth) {
                    this.I = typedArrayObtainStyledAttributes.getDimension(index, this.I);
                } else if (index == R$styleable.MotionLabel_textureEffect) {
                    this.M = typedArrayObtainStyledAttributes.getInt(index, this.M);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.C != null) {
            this.G = new Matrix();
            int intrinsicWidth = this.C.getIntrinsicWidth();
            int intrinsicHeight = this.C.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.I) ? 128 : (int) this.I;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.H) ? 128 : (int) this.H;
            }
            if (this.M != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.E = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.E);
            this.C.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.C.setFilterBitmap(true);
            this.C.draw(canvas);
            if (this.M != 0) {
                Bitmap bitmap = this.E;
                System.nanoTime();
                int width = bitmap.getWidth() / 2;
                int height = bitmap.getHeight() / 2;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                for (int i11 = 0; i11 < 4 && width >= 32 && height >= 32; i11++) {
                    width /= 2;
                    height /= 2;
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, width, height, true);
                }
                this.E = bitmapCreateScaledBitmap;
            }
            Bitmap bitmap2 = this.E;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.F = new BitmapShader(bitmap2, tileMode, tileMode);
        }
        this.f1058r = getPaddingLeft();
        this.f1059s = getPaddingRight();
        this.f1060t = getPaddingTop();
        this.f1061u = getPaddingBottom();
        String str = this.f1062v;
        int i12 = this.f1053m;
        int i13 = this.f1052l;
        if (str != null) {
            typefaceCreate = Typeface.create(str, i13);
            if (typefaceCreate != null) {
                setTypeface(typefaceCreate);
            }
            textPaint.setColor(this.f1045c);
            textPaint.setStrokeWidth(this.f1054n);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            textPaint.setFlags(128);
            setTextSize(this.j);
            textPaint.setAntiAlias(true);
        }
        typefaceCreate = null;
        if (i12 == 1) {
            typefaceCreate = Typeface.SANS_SERIF;
        } else if (i12 == 2) {
            typefaceCreate = Typeface.SERIF;
        } else if (i12 == 3) {
            typefaceCreate = Typeface.MONOSPACE;
        }
        if (i13 > 0) {
            Typeface typefaceDefaultFromStyle = typefaceCreate == null ? Typeface.defaultFromStyle(i13) : Typeface.create(typefaceCreate, i13);
            setTypeface(typefaceDefaultFromStyle);
            int i14 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i13;
            textPaint.setFakeBoldText((i14 & 1) != 0);
            textPaint.setTextSkewX((i14 & 2) != 0 ? -0.25f : 0.0f);
        } else {
            textPaint.setFakeBoldText(false);
            textPaint.setTextSkewX(0.0f);
            setTypeface(typefaceCreate);
        }
        textPaint.setColor(this.f1045c);
        textPaint.setStrokeWidth(this.f1054n);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setFlags(128);
        setTextSize(this.j);
        textPaint.setAntiAlias(true);
    }

    public final void c(float f2, float f10, float f11, float f12) {
        int i7 = (int) (f2 + 0.5f);
        this.f1066z = f2 - i7;
        int i10 = (int) (f11 + 0.5f);
        int i11 = i10 - i7;
        int i12 = (int) (f12 + 0.5f);
        int i13 = (int) (0.5f + f10);
        int i14 = i12 - i13;
        float f13 = f11 - f2;
        this.A = f13;
        float f14 = f12 - f10;
        this.B = f14;
        if (this.G != null) {
            this.A = f13;
            this.B = f14;
            d();
        }
        if (getMeasuredHeight() == i14 && getMeasuredWidth() == i11) {
            super.layout(i7, i13, i10, i12);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), View.MeasureSpec.makeMeasureSpec(i14, 1073741824));
            super.layout(i7, i13, i10, i12);
        }
        if (this.f1065y) {
            Rect rect = this.N;
            TextPaint textPaint = this.f1043a;
            if (rect == null) {
                this.O = new Paint();
                this.N = new Rect();
                this.O.set(textPaint);
                this.P = this.O.getTextSize();
            }
            this.A = f13;
            this.B = f14;
            Paint paint = this.O;
            String str = this.f1055o;
            paint.getTextBounds(str, 0, str.length(), this.N);
            int iWidth = this.N.width();
            float fHeight = this.N.height() * 1.3f;
            float f15 = (f13 - this.f1059s) - this.f1058r;
            float f16 = (f14 - this.f1061u) - this.f1060t;
            float f17 = iWidth;
            if (f17 * f16 > fHeight * f15) {
                textPaint.setTextSize((this.P * f15) / f17);
            } else {
                textPaint.setTextSize((this.P * f16) / fHeight);
            }
            if (this.f1046e || !Float.isNaN(this.f1051k)) {
                a(Float.isNaN(this.f1051k) ? 1.0f : this.j / this.f1051k);
            }
        }
    }

    public final void d() {
        float f2 = Float.isNaN(this.Q) ? 0.0f : this.Q;
        float f10 = Float.isNaN(this.R) ? 0.0f : this.R;
        float f11 = Float.isNaN(this.S) ? 1.0f : this.S;
        float f12 = Float.isNaN(this.T) ? 0.0f : this.T;
        this.G.reset();
        float width = this.E.getWidth();
        float height = this.E.getHeight();
        float f13 = Float.isNaN(this.I) ? this.A : this.I;
        float f14 = Float.isNaN(this.H) ? this.B : this.H;
        float f15 = f11 * (width * f14 < height * f13 ? f13 / width : f14 / height);
        this.G.postScale(f15, f15);
        float f16 = width * f15;
        float f17 = f13 - f16;
        float f18 = f15 * height;
        float f19 = f14 - f18;
        if (!Float.isNaN(this.H)) {
            f19 = this.H / 2.0f;
        }
        if (!Float.isNaN(this.I)) {
            f17 = this.I / 2.0f;
        }
        this.G.postTranslate((((f2 * f17) + f13) - f16) * 0.5f, (((f10 * f19) + f14) - f18) * 0.5f);
        this.G.postRotate(f12, f13 / 2.0f, f14 / 2.0f);
        this.F.setLocalMatrix(this.G);
    }

    public float getRound() {
        return this.f1048g;
    }

    public float getRoundPercent() {
        return this.f1047f;
    }

    public float getScaleFromTextSize() {
        return this.f1051k;
    }

    public float getTextBackgroundPanX() {
        return this.Q;
    }

    public float getTextBackgroundPanY() {
        return this.R;
    }

    public float getTextBackgroundRotate() {
        return this.T;
    }

    public float getTextBackgroundZoom() {
        return this.S;
    }

    public int getTextOutlineColor() {
        return this.d;
    }

    public float getTextPanX() {
        return this.J;
    }

    public float getTextPanY() {
        return this.K;
    }

    public float getTextureHeight() {
        return this.H;
    }

    public float getTextureWidth() {
        return this.I;
    }

    public Typeface getTypeface() {
        return this.f1043a.getTypeface();
    }

    @Override // android.view.View
    public final void layout(int i7, int i10, int i11, int i12) {
        super.layout(i7, i10, i11, i12);
        boolean zIsNaN = Float.isNaN(this.f1051k);
        float f2 = zIsNaN ? 1.0f : this.j / this.f1051k;
        this.A = i11 - i7;
        this.B = i12 - i10;
        if (this.f1065y) {
            Rect rect = this.N;
            TextPaint textPaint = this.f1043a;
            if (rect == null) {
                this.O = new Paint();
                this.N = new Rect();
                this.O.set(textPaint);
                this.P = this.O.getTextSize();
            }
            Paint paint = this.O;
            String str = this.f1055o;
            paint.getTextBounds(str, 0, str.length(), this.N);
            int iWidth = this.N.width();
            int iHeight = (int) (this.N.height() * 1.3f);
            float f10 = (this.A - this.f1059s) - this.f1058r;
            float f11 = (this.B - this.f1061u) - this.f1060t;
            if (zIsNaN) {
                float f12 = iWidth;
                float f13 = iHeight;
                if (f12 * f11 > f13 * f10) {
                    textPaint.setTextSize((this.P * f10) / f12);
                } else {
                    textPaint.setTextSize((this.P * f11) / f13);
                }
            } else {
                float f14 = iWidth;
                float f15 = iHeight;
                f2 = f14 * f11 > f15 * f10 ? f10 / f14 : f11 / f15;
            }
        }
        if (this.f1046e || !zIsNaN) {
            float f16 = i7;
            float f17 = i10;
            float f18 = i11;
            float f19 = i12;
            if (this.G != null) {
                this.A = f18 - f16;
                this.B = f19 - f17;
                d();
            }
            a(f2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f2 = Float.isNaN(this.f1051k) ? 1.0f : this.j / this.f1051k;
        super.onDraw(canvas);
        boolean z10 = this.f1046e;
        TextPaint textPaint = this.f1043a;
        if (!z10 && f2 == 1.0f) {
            canvas.drawText(this.f1055o, this.f1066z + this.f1058r + getHorizontalOffset(), this.f1060t + getVerticalOffset(), textPaint);
            return;
        }
        if (this.f1056p) {
            a(f2);
        }
        if (this.D == null) {
            this.D = new Matrix();
        }
        if (!this.f1046e) {
            float horizontalOffset = this.f1058r + getHorizontalOffset();
            float verticalOffset = this.f1060t + getVerticalOffset();
            this.D.reset();
            this.D.preTranslate(horizontalOffset, verticalOffset);
            this.f1044b.transform(this.D);
            textPaint.setColor(this.f1045c);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            textPaint.setStrokeWidth(this.f1054n);
            canvas.drawPath(this.f1044b, textPaint);
            this.D.reset();
            this.D.preTranslate(-horizontalOffset, -verticalOffset);
            this.f1044b.transform(this.D);
            return;
        }
        Paint paint = this.L;
        paint.set(textPaint);
        this.D.reset();
        float horizontalOffset2 = this.f1058r + getHorizontalOffset();
        float verticalOffset2 = this.f1060t + getVerticalOffset();
        this.D.postTranslate(horizontalOffset2, verticalOffset2);
        this.D.preScale(f2, f2);
        this.f1044b.transform(this.D);
        if (this.F != null) {
            textPaint.setFilterBitmap(true);
            textPaint.setShader(this.F);
        } else {
            textPaint.setColor(this.f1045c);
        }
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setStrokeWidth(this.f1054n);
        canvas.drawPath(this.f1044b, textPaint);
        if (this.F != null) {
            textPaint.setShader(null);
        }
        textPaint.setColor(this.d);
        textPaint.setStyle(Paint.Style.STROKE);
        textPaint.setStrokeWidth(this.f1054n);
        canvas.drawPath(this.f1044b, textPaint);
        this.D.reset();
        this.D.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.f1044b.transform(this.D);
        textPaint.set(paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        int mode = View.MeasureSpec.getMode(i7);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i7);
        int size2 = View.MeasureSpec.getSize(i10);
        this.f1065y = false;
        this.f1058r = getPaddingLeft();
        this.f1059s = getPaddingRight();
        this.f1060t = getPaddingTop();
        this.f1061u = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            String str = this.f1055o;
            int length = str.length();
            TextPaint textPaint = this.f1043a;
            Rect rect = this.f1057q;
            textPaint.getTextBounds(str, 0, length, rect);
            if (mode != 1073741824) {
                size = (int) (rect.width() + 0.99999f);
            }
            size += this.f1058r + this.f1059s;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (textPaint.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f1060t + this.f1061u + fontMetricsInt;
            }
        } else if (this.f1064x != 0) {
            this.f1065y = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i7) {
        if ((i7 & 8388615) == 0) {
            i7 |= 8388611;
        }
        if ((i7 & 112) == 0) {
            i7 |= 48;
        }
        if (i7 != this.f1063w) {
            invalidate();
        }
        this.f1063w = i7;
        int i10 = i7 & 112;
        if (i10 == 48) {
            this.K = -1.0f;
        } else if (i10 != 80) {
            this.K = 0.0f;
        } else {
            this.K = 1.0f;
        }
        int i11 = i7 & 8388615;
        if (i11 != 3) {
            if (i11 != 5) {
                if (i11 != 8388611) {
                    if (i11 != 8388613) {
                        this.J = 0.0f;
                        return;
                    }
                }
            }
            this.J = 1.0f;
            return;
        }
        this.J = -1.0f;
    }

    public void setRound(float f2) {
        if (Float.isNaN(f2)) {
            this.f1048g = f2;
            float f10 = this.f1047f;
            this.f1047f = -1.0f;
            setRoundPercent(f10);
            return;
        }
        boolean z10 = this.f1048g != f2;
        this.f1048g = f2;
        if (f2 != 0.0f) {
            if (this.f1044b == null) {
                this.f1044b = new Path();
            }
            if (this.f1050i == null) {
                this.f1050i = new RectF();
            }
            if (this.f1049h == null) {
                e eVar = new e(this, 1);
                this.f1049h = eVar;
                setOutlineProvider(eVar);
            }
            setClipToOutline(true);
            this.f1050i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1044b.reset();
            Path path = this.f1044b;
            RectF rectF = this.f1050i;
            float f11 = this.f1048g;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f2) {
        boolean z10 = this.f1047f != f2;
        this.f1047f = f2;
        if (f2 != 0.0f) {
            if (this.f1044b == null) {
                this.f1044b = new Path();
            }
            if (this.f1050i == null) {
                this.f1050i = new RectF();
            }
            if (this.f1049h == null) {
                e eVar = new e(this, 0);
                this.f1049h = eVar;
                setOutlineProvider(eVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f1047f) / 2.0f;
            this.f1050i.set(0.0f, 0.0f, width, height);
            this.f1044b.reset();
            this.f1044b.addRoundRect(this.f1050i, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f2) {
        this.f1051k = f2;
    }

    public void setText(CharSequence charSequence) {
        this.f1055o = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f2) {
        this.Q = f2;
        d();
        invalidate();
    }

    public void setTextBackgroundPanY(float f2) {
        this.R = f2;
        d();
        invalidate();
    }

    public void setTextBackgroundRotate(float f2) {
        this.T = f2;
        d();
        invalidate();
    }

    public void setTextBackgroundZoom(float f2) {
        this.S = f2;
        d();
        invalidate();
    }

    public void setTextFillColor(int i7) {
        this.f1045c = i7;
        invalidate();
    }

    public void setTextOutlineColor(int i7) {
        this.d = i7;
        this.f1046e = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f2) {
        this.f1054n = f2;
        this.f1046e = true;
        if (Float.isNaN(f2)) {
            this.f1054n = 1.0f;
            this.f1046e = false;
        }
        invalidate();
    }

    public void setTextPanX(float f2) {
        this.J = f2;
        invalidate();
    }

    public void setTextPanY(float f2) {
        this.K = f2;
        invalidate();
    }

    public void setTextSize(float f2) {
        this.j = f2;
        Log.v("MotionLabel", d.h() + "  " + f2 + " / " + this.f1051k);
        if (!Float.isNaN(this.f1051k)) {
            f2 = this.f1051k;
        }
        this.f1043a.setTextSize(f2);
        a(Float.isNaN(this.f1051k) ? 1.0f : this.j / this.f1051k);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f2) {
        this.H = f2;
        d();
        invalidate();
    }

    public void setTextureWidth(float f2) {
        this.I = f2;
        d();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        TextPaint textPaint = this.f1043a;
        if (textPaint.getTypeface() != typeface) {
            textPaint.setTypeface(typeface);
        }
    }

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1043a = new TextPaint();
        this.f1044b = new Path();
        this.f1045c = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.d = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1046e = false;
        this.f1047f = 0.0f;
        this.f1048g = Float.NaN;
        this.j = 48.0f;
        this.f1051k = Float.NaN;
        this.f1054n = 0.0f;
        this.f1055o = "Hello World";
        this.f1056p = true;
        this.f1057q = new Rect();
        this.f1058r = 1;
        this.f1059s = 1;
        this.f1060t = 1;
        this.f1061u = 1;
        this.f1063w = 8388659;
        this.f1064x = 0;
        this.f1065y = false;
        this.H = Float.NaN;
        this.I = Float.NaN;
        this.J = 0.0f;
        this.K = 0.0f;
        this.L = new Paint();
        this.M = 0;
        this.Q = Float.NaN;
        this.R = Float.NaN;
        this.S = Float.NaN;
        this.T = Float.NaN;
        b(context, attributeSet);
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1043a = new TextPaint();
        this.f1044b = new Path();
        this.f1045c = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.d = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        this.f1046e = false;
        this.f1047f = 0.0f;
        this.f1048g = Float.NaN;
        this.j = 48.0f;
        this.f1051k = Float.NaN;
        this.f1054n = 0.0f;
        this.f1055o = "Hello World";
        this.f1056p = true;
        this.f1057q = new Rect();
        this.f1058r = 1;
        this.f1059s = 1;
        this.f1060t = 1;
        this.f1061u = 1;
        this.f1063w = 8388659;
        this.f1064x = 0;
        this.f1065y = false;
        this.H = Float.NaN;
        this.I = Float.NaN;
        this.J = 0.0f;
        this.K = 0.0f;
        this.L = new Paint();
        this.M = 0;
        this.Q = Float.NaN;
        this.R = Float.NaN;
        this.S = Float.NaN;
        this.T = Float.NaN;
        b(context, attributeSet);
    }
}
