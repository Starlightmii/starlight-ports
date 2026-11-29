package g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.support.appcompat.R$color;
import com.support.reddot.R$dimen;
import com.support.reddot.R$styleable;
import nd.b;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9065b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9071j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9072k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9074m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextPaint f9075n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f9076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f9077p;

    public a(Context context, AttributeSet attributeSet, int[] iArr, int i9, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, i10);
        this.f9064a = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIHintRedDot_couiHintRedDotColor, 0);
        this.f9065b = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIHintRedDot_couiHintRedDotTextColor, 0);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiHintTextSize, 0);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiSmallWidth, 0);
        this.f9066e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiMediumWidth, 0);
        this.f9067f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiLargeWidth, 0);
        this.f9069h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiHeight, 0);
        this.f9070i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiCornerRadius, 0);
        this.f9071j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiDotDiameter, 0);
        this.f9072k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiEllipsisDiameter, 0);
        typedArrayObtainStyledAttributes.recycle();
        context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_rect_radius);
        this.f9068g = context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_navi_small_width);
        this.f9073l = context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_ellipsis_spacing);
        this.f9074m = context.getResources().getDimensionPixelSize(R$dimen.coui_dot_stroke_width);
        int iA = d.a(context, R$color.coui_color_white);
        TextPaint textPaint = new TextPaint();
        this.f9075n = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setColor(this.f9065b);
        textPaint.setTextSize(this.c);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        Paint paint = new Paint();
        this.f9076o = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f9064a);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f9077p = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(iA);
        paint2.setStyle(style);
    }

    public final void a(Canvas canvas, int i9, RectF rectF, boolean z10) {
        if (i9 <= 0) {
            return;
        }
        TextPaint textPaint = this.f9075n;
        if (z10) {
            textPaint.setAlpha(Math.max(0, Math.min(255, 255)));
        }
        if (i9 < 1000) {
            String strValueOf = String.valueOf(i9);
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            int iMeasureText = (int) textPaint.measureText(strValueOf);
            float f3 = rectF.left;
            canvas.drawText(strValueOf, (((rectF.right - f3) - iMeasureText) / 2.0f) + f3, (((rectF.top + rectF.bottom) - fontMetricsInt.ascent) - fontMetricsInt.descent) / 2.0f, textPaint);
        } else {
            float f10 = (rectF.left + rectF.right) / 2.0f;
            float f11 = (rectF.top + rectF.bottom) / 2.0f;
            for (int i10 = -1; i10 <= 1; i10++) {
                int i11 = this.f9072k;
                canvas.drawCircle(((this.f9073l + i11) * i10) + f10, f11, i11 / 2.0f, textPaint);
            }
        }
        textPaint.setColor(this.f9065b);
    }

    public final void b(Canvas canvas, int i9, Object obj, RectF rectF) {
        Path path;
        Paint paint = this.f9076o;
        if (i9 == 1) {
            float f3 = rectF.bottom;
            float f10 = rectF.top;
            float f11 = (f3 - f10) / 2.0f;
            canvas.drawCircle(rectF.left + f11, f10 + f11, f11, paint);
            return;
        }
        if (i9 == 2 || i9 == 3) {
            boolean z10 = obj instanceof String;
            if (z10) {
                if (TextUtils.isEmpty((CharSequence) obj)) {
                    return;
                }
            } else {
                if (!(obj instanceof Integer)) {
                    throw new IllegalArgumentException("params 'number' must be String or Integer!");
                }
                if (((Integer) obj).intValue() <= 0) {
                    return;
                }
            }
            float fMin = Math.min(rectF.right - rectF.left, rectF.bottom - rectF.top);
            int i10 = this.f9070i;
            if (fMin < i10 * 2) {
                int iMin = ((int) Math.min(rectF.right - rectF.left, rectF.bottom - rectF.top)) / 2;
                path = (Path) i2.a.f9742a.f11912a;
                u4.d.H(path, rectF, iMin);
            } else {
                Path path2 = (Path) i2.a.f9742a.f11912a;
                u4.d.H(path2, rectF, i10);
                path = path2;
            }
            canvas.drawPath(path, paint);
            if (z10) {
                c(canvas, (String) obj, rectF);
                return;
            } else {
                a(canvas, ((Integer) obj).intValue(), rectF, false);
                return;
            }
        }
        int i11 = this.f9074m;
        if (i9 == 4) {
            float f12 = rectF.bottom;
            float f13 = rectF.top;
            float f14 = (f12 - f13) / 2.0f;
            canvas.drawCircle(rectF.left + f14, f13 + f14, f14 - i11, paint);
            return;
        }
        if (i9 != 5) {
            return;
        }
        boolean z11 = obj instanceof String;
        if (z11) {
            if (TextUtils.isEmpty((CharSequence) obj)) {
                return;
            }
        } else {
            if (!(obj instanceof Integer)) {
                throw new IllegalArgumentException("params 'number' must be String or Integer!");
            }
            if (((Integer) obj).intValue() <= 0) {
                return;
            }
        }
        RectF rectF2 = new RectF();
        rectF2.left = 0.0f;
        float f15 = i11 * 2;
        float f16 = rectF.right - f15;
        rectF2.right = f16;
        rectF2.top = 0.0f;
        float f17 = rectF.bottom - f15;
        rectF2.bottom = f17;
        int iMin2 = ((int) Math.min(f16 - 0.0f, f17 - 0.0f)) / 2;
        b bVar = i2.a.f9742a;
        float f18 = this.f9070i;
        Path path3 = (Path) bVar.f11912a;
        u4.d.H(path3, rectF, f18);
        canvas.drawPath(path3, this.f9077p);
        canvas.save();
        float f19 = i11;
        canvas.translate(f19, f19);
        Path path4 = (Path) bVar.f11912a;
        u4.d.H(path4, rectF2, iMin2);
        canvas.drawPath(path4, paint);
        canvas.restore();
        if (z11) {
            c(canvas, (String) obj, rectF);
        } else {
            a(canvas, ((Integer) obj).intValue(), rectF, false);
        }
    }

    public final void c(Canvas canvas, String str, RectF rectF) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextPaint textPaint = this.f9075n;
        float fMeasureText = textPaint.measureText(str);
        if (fMeasureText < textPaint.measureText(String.valueOf(1000))) {
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            float f3 = rectF.left;
            canvas.drawText(str, (((rectF.right - f3) - fMeasureText) / 2.0f) + f3, (((rectF.top + rectF.bottom) - fontMetricsInt.ascent) - fontMetricsInt.descent) / 2.0f, textPaint);
            return;
        }
        float f10 = (rectF.left + rectF.right) / 2.0f;
        float f11 = (rectF.top + rectF.bottom) / 2.0f;
        for (int i9 = -1; i9 <= 1; i9++) {
            int i10 = this.f9072k;
            canvas.drawCircle(((this.f9073l + i10) * i9) + f10, f11, i10 / 2.0f, textPaint);
        }
    }

    public final int d(int i9) {
        if (i9 < 10) {
            return Math.max(this.d, this.f9069h);
        }
        if (i9 >= 100 && i9 < 1000) {
            return Math.max(this.f9067f, this.f9069h);
        }
        return Math.max(this.f9066e, this.f9069h);
    }
}
