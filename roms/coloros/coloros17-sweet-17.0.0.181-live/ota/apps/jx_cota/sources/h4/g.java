package h4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextPaint f6197c;
    public TextPaint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6201h;

    public static String a(String str, int i7, TextPaint textPaint) {
        return (TextUtils.isEmpty(str) || i7 < 0) ? "" : StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i7).setMaxLines(1).setEllipsize(TextUtils.TruncateAt.END).build().getText().toString();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i10, float f2, int i11, int i12, int i13, Paint paint) {
        Paint.FontMetricsInt fontMetricsInt = this.d.getFontMetricsInt();
        TextPaint textPaint = this.f6197c;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint.getFontMetricsInt();
        int i14 = fontMetricsInt.descent;
        int i15 = fontMetricsInt.ascent;
        int i16 = fontMetricsInt.leading;
        int i17 = i12 - ((((i14 - i15) + i16) + this.f6200g) / 2);
        int iAbs = Math.abs(i15) + fontMetricsInt2.bottom + i17 + i16 + this.f6200g;
        int iMeasureText = ((int) textPaint.measureText(StringUtils.SPACE)) / 2;
        int iAbs2 = Math.abs(this.f6198e - this.f6199f) / 2;
        if (this.f6201h) {
            iMeasureText = -iMeasureText;
        }
        float f10 = f2 - iMeasureText;
        if (this.f6198e > this.f6199f) {
            canvas.drawText(this.f6195a, f10, i17, textPaint);
            canvas.drawText(this.f6196b, f10 + iAbs2, iAbs, this.d);
        } else {
            canvas.drawText(this.f6195a, iAbs2 + f10, i17, textPaint);
            canvas.drawText(this.f6196b, f10, iAbs, this.d);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i10, Paint.FontMetricsInt fontMetricsInt) {
        if (TextUtils.isEmpty(this.f6196b) || TextUtils.isEmpty(this.f6195a)) {
            return 0;
        }
        return Math.max(this.f6199f, this.f6198e);
    }
}
