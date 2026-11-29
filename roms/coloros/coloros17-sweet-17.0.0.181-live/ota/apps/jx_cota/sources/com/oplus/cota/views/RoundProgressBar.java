package com.oplus.cota.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.cota.R;
import w8.a;

/* JADX INFO: loaded from: classes.dex */
public class RoundProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f5292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5294c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5299i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5302m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f5303n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f5304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f5306q;

    public RoundProgressBar(Context context) {
        this(context, null);
    }

    public int getCricleBgColor() {
        return this.f5293b;
    }

    public int getCricleErrorColor() {
        return this.f5295e;
    }

    public int getCricleFinishColor() {
        return this.d;
    }

    public int getCricleProgressColor() {
        return this.f5294c;
    }

    public synchronized int getMax() {
        return this.j;
    }

    public synchronized int getProgress() {
        return this.f5300k;
    }

    public float getRoundWidth() {
        return this.f5299i;
    }

    public int getTextColor() {
        return this.f5296f;
    }

    public float getTextSize() {
        return this.f5297g;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        char c5;
        char c10;
        char c11;
        char c12;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f2 = width;
        int i7 = (int) ((f2 - (this.f5299i / 2.0f)) - this.f5304o);
        a aVar = this.f5306q;
        a aVar2 = a.f10204c;
        Paint paint2 = this.f5292a;
        if (aVar == aVar2) {
            paint2.setColor(this.f5295e);
        } else if (this.f5300k == 100 && this.f5305p) {
            paint2.setColor(this.d);
        } else {
            paint2.setColor(this.f5293b);
        }
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(this.f5299i);
        paint2.setAntiAlias(true);
        canvas2.drawCircle(f2, f2, i7, paint2);
        if (this.f5306q == aVar2) {
            paint2.setColor(this.f5295e);
            paint2.setStrokeCap(Paint.Cap.SQUARE);
            Path path = new Path();
            double d = width;
            float f10 = (float) (d * 0.75d);
            float f11 = (float) (d * 1.25d);
            float[] fArr = {f10, f10, f11, f11, f11, f10, f10, f11};
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.moveTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            canvas2.drawPath(path, paint2);
            return;
        }
        if (this.f5300k > 100 || this.f5305p) {
            paint = paint2;
            c5 = 0;
            c10 = 4;
            c11 = 5;
            c12 = 2;
        } else {
            float f12 = this.f5298h;
            paint2.setTextSize(f12);
            float fMeasureText = paint2.measureText("%");
            c5 = 0;
            paint2.setStyle(Paint.Style.FILL);
            paint2.setStrokeWidth(0.0f);
            paint2.setColor(this.f5296f);
            String str = this.f5303n;
            if (str != null) {
                paint2.setTypeface(Typeface.create(str, 1));
            } else {
                paint2.setTypeface(Typeface.DEFAULT);
            }
            paint2.setTextSize(this.f5297g);
            paint2.setTextAlign(Paint.Align.CENTER);
            c10 = 4;
            int i10 = (int) ((this.f5300k / this.j) * 100.0f);
            StringBuilder sb = new StringBuilder();
            sb.append(i10);
            c11 = 5;
            sb.append("");
            float fMeasureText2 = paint2.measureText(sb.toString());
            c12 = 2;
            float fAbs = (Math.abs(paint2.descent() + paint2.ascent()) / 2.0f) + (getHeight() / 2);
            boolean z10 = this.f5301l;
            int i11 = this.f5302m;
            if (z10 && i11 == 0) {
                canvas2.drawText(i10 + "", f2 - (fMeasureText / 2.0f), fAbs, paint2);
            }
            paint2.setTextSize(f12);
            if (z10 && i11 == 0) {
                canvas2.drawText("%", (fMeasureText2 / 2.0f) + f2, fAbs, paint2);
            }
            paint2.setStrokeWidth(this.f5299i);
            paint2.setColor(this.f5294c);
            float f13 = width - i7;
            float f14 = i7 + width;
            RectF rectF = new RectF(f13, f13, f14, f14);
            if (i11 == 0) {
                paint = paint2;
                paint.setStyle(style);
                canvas2 = canvas;
                canvas2.drawArc(rectF, -90.0f, (this.f5300k * 360) / this.j, false, paint);
            } else if (i11 != 1) {
                paint = paint2;
            } else {
                paint2.setStyle(Paint.Style.FILL_AND_STROKE);
                int i12 = this.f5300k;
                if (i12 != 0) {
                    paint = paint2;
                    canvas2.drawArc(rectF, -90.0f, (i12 * 360) / this.j, true, paint);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    paint = paint2;
                }
            }
        }
        if (this.f5300k == 100 && this.f5305p) {
            paint.setColor(this.d);
            paint.setStrokeCap(Paint.Cap.SQUARE);
            Path path2 = new Path();
            double d2 = width;
            float[] fArr2 = new float[6];
            fArr2[c5] = (float) (d2 * 0.75d);
            fArr2[1] = f2;
            fArr2[c12] = (float) (0.95d * d2);
            fArr2[3] = (float) (1.2d * d2);
            fArr2[c10] = ((width * 2) / 3) * 2;
            fArr2[c11] = (float) (d2 * 0.8d);
            path2.moveTo(fArr2[c5], fArr2[1]);
            path2.lineTo(fArr2[c12], fArr2[3]);
            path2.lineTo(fArr2[c10], fArr2[c11]);
            canvas2.drawPath(path2, paint);
        }
    }

    public void setCricleBgColor(int i7) {
        this.f5293b = i7;
    }

    public void setCricleErrorColor(int i7) {
        this.f5295e = i7;
    }

    public void setCricleFinishColor(int i7) {
        this.d = i7;
    }

    public void setCricleProgressColor(int i7) {
        this.f5294c = i7;
    }

    public synchronized void setIsFinished(boolean z10) {
        this.f5305p = z10;
    }

    public synchronized void setMax(int i7) {
        try {
            if (i7 < 0) {
                throw new IllegalArgumentException("max not less than 0");
            }
            this.j = i7;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setProgress(int i7) {
        try {
            if (i7 < 0) {
                throw new IllegalArgumentException("progress not less than 0");
            }
            int i10 = this.j;
            if (i7 > i10) {
                i7 = i10;
            }
            if (i7 <= i10) {
                this.f5300k = i7;
                postInvalidate();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setRoundWidth(float f2) {
        this.f5299i = f2;
    }

    public void setStatus(a aVar) {
        this.f5306q = aVar;
        postInvalidate();
    }

    public void setTextColor(int i7) {
        this.f5296f = i7;
    }

    public void setTextSize(float f2) {
        this.f5297g = f2;
    }

    public RoundProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundProgressBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f5306q = a.f10202a;
        this.f5292a = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundProgressBar);
        this.f5293b = typedArrayObtainStyledAttributes.getColor(5, -3355444);
        this.f5294c = typedArrayObtainStyledAttributes.getColor(8, -16776961);
        this.d = typedArrayObtainStyledAttributes.getColor(7, -16711936);
        this.f5295e = typedArrayObtainStyledAttributes.getColor(6, -65536);
        this.f5296f = typedArrayObtainStyledAttributes.getColor(11, -16776961);
        this.f5297g = typedArrayObtainStyledAttributes.getDimension(13, 15.0f);
        this.f5298h = typedArrayObtainStyledAttributes.getDimension(3, 15.0f);
        this.f5299i = typedArrayObtainStyledAttributes.getDimension(9, 5.0f);
        this.j = typedArrayObtainStyledAttributes.getInteger(1, 100);
        this.f5300k = typedArrayObtainStyledAttributes.getInteger(4, 0);
        this.f5301l = typedArrayObtainStyledAttributes.getBoolean(12, true);
        this.f5302m = typedArrayObtainStyledAttributes.getInt(10, 0);
        this.f5303n = typedArrayObtainStyledAttributes.getString(0);
        this.f5304o = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }
}
