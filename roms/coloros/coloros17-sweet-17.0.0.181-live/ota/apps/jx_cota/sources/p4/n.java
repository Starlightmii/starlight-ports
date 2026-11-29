package p4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import com.coui.appcompat.button.COUIButton;

/* JADX INFO: loaded from: classes.dex */
public final class n extends COUIButton {
    public TextPaint U;
    public TextPaint V;
    public float W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f8182a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f8183b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f8184c0;

    public final void k(Canvas canvas, String str, TextPaint textPaint, float f2) {
        int width = getWidth();
        String str2 = (String) TextUtils.ellipsize(str, textPaint, (width - getPaddingStart()) - getPaddingEnd(), TextUtils.TruncateAt.END);
        float fMeasureText = ((width - textPaint.measureText(str2)) / 2.0f) - ((getPaddingEnd() - getPaddingStart()) / 2.0f);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float measuredHeight = (((getMeasuredHeight() + (fontMetrics.bottom - fontMetrics.top)) / 2.0f) - fontMetrics.bottom) - ((getPaddingBottom() - getPaddingTop()) / 2.0f);
        textPaint.setAlpha((int) (f2 * 255.0f));
        canvas.drawText(str2, fMeasureText, measuredHeight, textPaint);
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.U == null) {
            this.U = new TextPaint(getPaint());
        }
        if (this.V == null) {
            this.V = new TextPaint(getPaint());
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        k(canvas, this.f8183b0, this.U, this.f8182a0);
        k(canvas, this.f8184c0, this.V, this.W);
        canvas.restoreToCount(iSave);
    }
}
