package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class v extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f1589b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f1588a = new Paint.FontMetricsInt();
    public float c = 1.0f;

    public v(o oVar) {
        v6.a.h(oVar, "metadata cannot be null");
        this.f1589b = oVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i9, int i10, float f3, int i11, int i12, int i13, Paint paint) {
        j.a().getClass();
        o oVar = this.f1589b;
        cb.a aVar = oVar.f1571b;
        Typeface typeface = (Typeface) aVar.d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) aVar.f2887b, oVar.f1570a * 2, 2, f3, i12, paint);
        paint.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i9, int i10, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f1588a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        o oVar = this.f1589b;
        androidx.emoji2.text.flatbuffer.a aVarC = oVar.c();
        int iA = aVarC.a(14);
        this.c = fAbs / (iA != 0 ? ((ByteBuffer) aVarC.d).getShort(iA + aVarC.f1381a) : (short) 0);
        androidx.emoji2.text.flatbuffer.a aVarC2 = oVar.c();
        int iA2 = aVarC2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) aVarC2.d).getShort(iA2 + aVarC2.f1381a);
        }
        androidx.emoji2.text.flatbuffer.a aVarC3 = oVar.c();
        int iA3 = aVarC3.a(12);
        short s3 = (short) ((iA3 != 0 ? ((ByteBuffer) aVarC3.d).getShort(iA3 + aVarC3.f1381a) : (short) 0) * this.c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }
}
