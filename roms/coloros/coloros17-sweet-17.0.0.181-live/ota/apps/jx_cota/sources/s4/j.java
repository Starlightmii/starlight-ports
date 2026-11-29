package s4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class j extends GradientDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f8929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f8930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8931c;

    public j() {
        Paint paint = new Paint(1);
        this.f8929a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f8930b = new RectF();
    }

    public final void a(float f2, float f10, float f11, float f12) {
        RectF rectF = this.f8930b;
        if (f2 == rectF.left && f10 == rectF.top && f11 == rectF.right && f12 == rectF.bottom) {
            return;
        }
        rectF.set(f2, f10, f11, f12);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ((View) callback).setLayerType(2, null);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.f8931c = canvas2.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }
        super.draw(canvas2);
        canvas2.drawRect(this.f8930b, this.f8929a);
        if (getCallback() instanceof View) {
            return;
        }
        canvas2.restoreToCount(this.f8931c);
    }
}
