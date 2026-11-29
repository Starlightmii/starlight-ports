package b7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import com.google.android.material.internal.TextDrawableHelper;
import w6.f;
import w6.h;
import w6.i;
import w6.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h implements TextDrawableHelper.TextDrawableDelegate {
    public final Paint.FontMetrics A;
    public final TextDrawableHelper B;
    public final a C;
    public final Rect D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public float K;
    public float L;
    public float M;
    public float N;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f2632y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Context f2633z;

    public b(Context context, int i7) {
        super(context, null, 0, i7);
        this.A = new Paint.FontMetrics();
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.B = textDrawableHelper;
        this.C = new a(0, this);
        this.D = new Rect();
        this.K = 1.0f;
        this.L = 1.0f;
        this.M = 0.5f;
        this.N = 1.0f;
        this.f2633z = context;
        textDrawableHelper.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        textDrawableHelper.getTextPaint().setTextAlign(Paint.Align.CENTER);
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        float fU = u();
        float f2 = (float) (-((Math.sqrt(2.0d) * ((double) this.I)) - ((double) this.I)));
        canvas.scale(this.K, this.L, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.M) + getBounds().top);
        canvas.translate(fU, f2);
        super.draw(canvas);
        if (this.f2632y == null) {
            canvas2 = canvas;
        } else {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            TextDrawableHelper textDrawableHelper = this.B;
            TextPaint textPaint = textDrawableHelper.getTextPaint();
            Paint.FontMetrics fontMetrics = this.A;
            textPaint.getFontMetrics(fontMetrics);
            int i7 = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            if (textDrawableHelper.getTextAppearance() != null) {
                textDrawableHelper.getTextPaint().drawableState = getState();
                textDrawableHelper.updateTextPaintDrawState(this.f2633z);
                textDrawableHelper.getTextPaint().setAlpha((int) (this.N * 255.0f));
            }
            CharSequence charSequence = this.f2632y;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i7, textDrawableHelper.getTextPaint());
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.B.getTextPaint().getTextSize(), this.G);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f2 = this.E * 2;
        CharSequence charSequence = this.f2632y;
        return (int) Math.max(f2 + (charSequence == null ? 0.0f : this.B.getTextWidth(charSequence.toString())), this.F);
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        l lVarF = this.f10065a.f10048a.f();
        lVarF.f10096k = v();
        setShapeAppearanceModel(lVarF.a());
    }

    public final float u() {
        int i7;
        Rect rect = this.D;
        if (((rect.right - getBounds().right) - this.J) - this.H < 0) {
            i7 = ((rect.right - getBounds().right) - this.J) - this.H;
        } else {
            if (((rect.left - getBounds().left) - this.J) + this.H <= 0) {
                return 0.0f;
            }
            i7 = ((rect.left - getBounds().left) - this.J) + this.H;
        }
        return i7;
    }

    public final i v() {
        float f2 = -u();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.I)))) / 2.0f;
        return new i(new f(this.I), Math.min(Math.max(f2, -fWidth), fWidth));
    }
}
