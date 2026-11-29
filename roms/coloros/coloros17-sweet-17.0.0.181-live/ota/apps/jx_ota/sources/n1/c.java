package n1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11768b;
    public TextPaint c;
    public TextPaint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11772h;

    public static String a(String str, int i9, TextPaint textPaint) {
        return (TextUtils.isEmpty(str) || i9 < 0) ? "" : StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i9).setMaxLines(1).setEllipsize(TextUtils.TruncateAt.END).build().getText().toString();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i9, int i10, float f3, int i11, int i12, int i13, Paint paint) {
        Paint.FontMetricsInt fontMetricsInt = this.d.getFontMetricsInt();
        TextPaint textPaint = this.c;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint.getFontMetricsInt();
        int i14 = fontMetricsInt.descent;
        int i15 = fontMetricsInt.ascent;
        int i16 = fontMetricsInt.leading;
        int i17 = i12 - ((((i14 - i15) + i16) + this.f11771g) / 2);
        int iAbs = Math.abs(i15) + fontMetricsInt2.bottom + i17 + i16 + this.f11771g;
        int iMeasureText = ((int) textPaint.measureText(" ")) / 2;
        int iAbs2 = Math.abs(this.f11769e - this.f11770f) / 2;
        if (this.f11772h) {
            iMeasureText = -iMeasureText;
        }
        float f10 = f3 - iMeasureText;
        if (this.f11769e > this.f11770f) {
            canvas.drawText(this.f11767a, f10, i17, textPaint);
            canvas.drawText(this.f11768b, f10 + iAbs2, iAbs, this.d);
        } else {
            canvas.drawText(this.f11767a, iAbs2 + f10, i17, textPaint);
            canvas.drawText(this.f11768b, f10, iAbs, this.d);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i9, int i10, Paint.FontMetricsInt fontMetricsInt) {
        if (TextUtils.isEmpty(this.f11768b) || TextUtils.isEmpty(this.f11767a)) {
            return 0;
        }
        return Math.max(this.f11770f, this.f11769e);
    }
}
