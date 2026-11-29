package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class Io extends ReplacementSpan {
    public final G9 b;
    public final Paint.FontMetricsInt a = new Paint.FontMetricsInt();
    public float c = 1.0f;

    public Io(G9 g9) {
        AbstractC0510rc.e(g9, "metadata cannot be null");
        this.b = g9;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        C0675x9.a().getClass();
        G9 g9 = this.b;
        R7 r7 = g9.b;
        Typeface typeface = (Typeface) r7.d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) r7.b, g9.a * 2, 2, f, i4, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        G9 g9 = this.b;
        Bg bgB = g9.b();
        int iA = bgB.a(14);
        this.c = fAbs / (iA != 0 ? ((ByteBuffer) bgB.e).getShort(iA + bgB.b) : (short) 0);
        Bg bgB2 = g9.b();
        int iA2 = bgB2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) bgB2.e).getShort(iA2 + bgB2.b);
        }
        Bg bgB3 = g9.b();
        int iA3 = bgB3.a(12);
        short s = (short) ((iA3 != 0 ? ((ByteBuffer) bgB3.e).getShort(iA3 + bgB3.b) : (short) 0) * this.c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
