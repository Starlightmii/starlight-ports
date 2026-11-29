package w1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import com.coui.appcompat.button.COUIButton;

/* JADX INFO: loaded from: classes.dex */
public final class m extends COUIButton {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public TextPaint f13513g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public TextPaint f13514h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f13515i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f13516j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f13517k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f13518l0;

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f13513g0 == null) {
            this.f13513g0 = new TextPaint(getPaint());
        }
        if (this.f13514h0 == null) {
            this.f13514h0 = new TextPaint(getPaint());
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        t(canvas, this.f13517k0, this.f13513g0, this.f13516j0);
        t(canvas, this.f13518l0, this.f13514h0, this.f13515i0);
        canvas.restoreToCount(iSave);
    }

    public final void t(Canvas canvas, String str, TextPaint textPaint, float f3) {
        int width = getWidth();
        String str2 = (String) TextUtils.ellipsize(str, textPaint, (width - getPaddingStart()) - getPaddingEnd(), TextUtils.TruncateAt.END);
        float fMeasureText = ((width - textPaint.measureText(str2)) / 2.0f) - ((getPaddingEnd() - getPaddingStart()) / 2.0f);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float measuredHeight = (((getMeasuredHeight() + (fontMetrics.bottom - fontMetrics.top)) / 2.0f) - fontMetrics.bottom) - ((getPaddingBottom() - getPaddingTop()) / 2.0f);
        textPaint.setAlpha((int) (f3 * 255.0f));
        canvas.drawText(str2, fMeasureText, measuredHeight, textPaint);
    }
}
