package z4;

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
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import y.b;
import y8.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11057c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11062i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f11065m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextPaint f11066n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f11067o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f11068p;

    public a(Context context, AttributeSet attributeSet, int[] iArr, int i7, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, i10);
        this.f11055a = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIHintRedDot_couiHintRedDotColor, 0);
        this.f11056b = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIHintRedDot_couiHintRedDotTextColor, 0);
        this.f11057c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiHintTextSize, 0);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiSmallWidth, 0);
        this.f11058e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiMediumWidth, 0);
        this.f11059f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiLargeWidth, 0);
        this.f11061h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiHeight, 0);
        this.f11062i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiCornerRadius, 0);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiDotDiameter, 0);
        this.f11063k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIHintRedDot_couiEllipsisDiameter, 0);
        typedArrayObtainStyledAttributes.recycle();
        context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_rect_radius);
        this.f11060g = context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_navi_small_width);
        this.f11064l = context.getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_ellipsis_spacing);
        this.f11065m = context.getResources().getDimensionPixelSize(R$dimen.coui_dot_stroke_width);
        int iA = b.a(context, R$color.coui_color_white);
        TextPaint textPaint = new TextPaint();
        this.f11066n = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setColor(this.f11056b);
        textPaint.setTextSize(this.f11057c);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        Paint paint = new Paint();
        this.f11067o = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f11055a);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f11068p = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(iA);
        paint2.setStyle(style);
    }

    public final void a(Canvas canvas, int i7, RectF rectF, boolean z10) {
        if (i7 <= 0) {
            return;
        }
        TextPaint textPaint = this.f11066n;
        if (z10) {
            textPaint.setAlpha(Math.max(0, Math.min(255, 255)));
        }
        if (i7 < 1000) {
            String strValueOf = String.valueOf(i7);
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            int iMeasureText = (int) textPaint.measureText(strValueOf);
            float f2 = rectF.left;
            canvas.drawText(strValueOf, (((rectF.right - f2) - iMeasureText) / 2.0f) + f2, (((rectF.top + rectF.bottom) - fontMetricsInt.ascent) - fontMetricsInt.descent) / 2.0f, textPaint);
        } else {
            float f10 = (rectF.left + rectF.right) / 2.0f;
            float f11 = (rectF.top + rectF.bottom) / 2.0f;
            for (int i10 = -1; i10 <= 1; i10++) {
                int i11 = this.f11063k;
                canvas.drawCircle(((this.f11064l + i11) * i10) + f10, f11, i11 / 2.0f, textPaint);
            }
        }
        textPaint.setColor(this.f11056b);
    }

    public final void b(Canvas canvas, int i7, Object obj, RectF rectF) {
        Path path;
        Paint paint = this.f11067o;
        if (i7 == 1) {
            float f2 = rectF.bottom;
            float f10 = rectF.top;
            float f11 = (f2 - f10) / 2.0f;
            canvas.drawCircle(rectF.left + f11, f10 + f11, f11, paint);
            return;
        }
        if (i7 == 2 || i7 == 3) {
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
            int i10 = this.f11062i;
            if (fMin < i10 * 2) {
                int iMin = ((int) Math.min(rectF.right - rectF.left, rectF.bottom - rectF.top)) / 2;
                path = (Path) b5.a.f2621a.f10811b;
                b5.b.a(path, rectF, iMin);
            } else {
                Path path2 = (Path) b5.a.f2621a.f10811b;
                b5.b.a(path2, rectF, i10);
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
        int i11 = this.f11065m;
        if (i7 == 4) {
            float f12 = rectF.bottom;
            float f13 = rectF.top;
            float f14 = (f12 - f13) / 2.0f;
            canvas.drawCircle(rectF.left + f14, f13 + f14, f14 - i11, paint);
            return;
        }
        if (i7 != 5) {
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
        c cVar = b5.a.f2621a;
        float f18 = this.f11062i;
        Path path3 = (Path) cVar.f10811b;
        b5.b.a(path3, rectF, f18);
        canvas.drawPath(path3, this.f11068p);
        canvas.save();
        float f19 = i11;
        canvas.translate(f19, f19);
        Path path4 = (Path) cVar.f10811b;
        b5.b.a(path4, rectF2, iMin2);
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
        TextPaint textPaint = this.f11066n;
        float fMeasureText = textPaint.measureText(str);
        if (fMeasureText < textPaint.measureText(String.valueOf(TarArchiveEntry.MILLIS_PER_SECOND))) {
            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
            float f2 = rectF.left;
            canvas.drawText(str, (((rectF.right - f2) - fMeasureText) / 2.0f) + f2, (((rectF.top + rectF.bottom) - fontMetricsInt.ascent) - fontMetricsInt.descent) / 2.0f, textPaint);
            return;
        }
        float f10 = (rectF.left + rectF.right) / 2.0f;
        float f11 = (rectF.top + rectF.bottom) / 2.0f;
        for (int i7 = -1; i7 <= 1; i7++) {
            int i10 = this.f11063k;
            canvas.drawCircle(((this.f11064l + i10) * i7) + f10, f11, i10 / 2.0f, textPaint);
        }
    }

    public final int d(int i7) {
        if (i7 < 10) {
            return Math.max(this.d, this.f11061h);
        }
        if (i7 >= 100 && i7 < 1000) {
            return Math.max(this.f11059f, this.f11061h);
        }
        return Math.max(this.f11058e, this.f11061h);
    }
}
