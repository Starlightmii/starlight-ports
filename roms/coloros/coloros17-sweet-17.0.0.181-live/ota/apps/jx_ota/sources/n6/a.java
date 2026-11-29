package n6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import com.google.android.material.internal.TextDrawableHelper;
import i6.f;
import i6.h;
import i6.i;
import i6.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements TextDrawableHelper.TextDrawableDelegate {
    public CharSequence E;
    public final Context F;
    public final Paint.FontMetrics G;
    public final TextDrawableHelper H;
    public final com.coui.appcompat.poplist.h I;
    public final Rect J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public float S;
    public float T;

    public a(Context context, int i9) {
        super(context, null, 0, i9);
        this.G = new Paint.FontMetrics();
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.H = textDrawableHelper;
        this.I = new com.coui.appcompat.poplist.h(this, 2);
        this.J = new Rect();
        this.Q = 1.0f;
        this.R = 1.0f;
        this.S = 0.5f;
        this.T = 1.0f;
        this.F = context;
        textDrawableHelper.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        textDrawableHelper.getTextPaint().setTextAlign(Paint.Align.CENTER);
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        float fV = v();
        float f3 = (float) (-((Math.sqrt(2.0d) * ((double) this.O)) - ((double) this.O)));
        canvas.scale(this.Q, this.R, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.S) + getBounds().top);
        canvas.translate(fV, f3);
        super.draw(canvas);
        if (this.E != null) {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            TextDrawableHelper textDrawableHelper = this.H;
            TextPaint textPaint = textDrawableHelper.getTextPaint();
            Paint.FontMetrics fontMetrics = this.G;
            textPaint.getFontMetrics(fontMetrics);
            int i9 = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            if (textDrawableHelper.getTextAppearance() != null) {
                textDrawableHelper.getTextPaint().drawableState = getState();
                textDrawableHelper.updateTextPaintDrawState(this.F);
                textDrawableHelper.getTextPaint().setAlpha((int) (this.T * 255.0f));
            }
            CharSequence charSequence = this.E;
            canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i9, textDrawableHelper.getTextPaint());
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.H.getTextPaint().getTextSize(), this.M);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f3 = this.K * 2;
        CharSequence charSequence = this.E;
        return (int) Math.max(f3 + (charSequence == null ? 0.0f : this.H.getTextWidth(charSequence.toString())), this.L);
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        l lVarF = this.f9808a.f9792a.f();
        lVarF.f9836k = w();
        setShapeAppearanceModel(lVarF.a());
    }

    public final float v() {
        int i9;
        Rect rect = this.J;
        if (((rect.right - getBounds().right) - this.P) - this.N < 0) {
            i9 = ((rect.right - getBounds().right) - this.P) - this.N;
        } else {
            if (((rect.left - getBounds().left) - this.P) + this.N <= 0) {
                return 0.0f;
            }
            i9 = ((rect.left - getBounds().left) - this.P) + this.N;
        }
        return i9;
    }

    public final i w() {
        float f3 = -v();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.O)))) / 2.0f;
        return new i(new f(this.O), Math.min(Math.max(f3, -fWidth), fWidth));
    }
}
