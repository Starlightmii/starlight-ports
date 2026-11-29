package l5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f6979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f6980c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f6981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f6982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6985i;

    public d(Context context) {
        super("COUIStrokeDrawable");
        Paint paint = new Paint(1);
        this.f6979b = paint;
        this.f6980c = new Path();
        this.f6985i = true;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(context.getResources().getDimensionPixelOffset(R$dimen.default_focus_stroke_radius) * 2);
        h hVar = new h(this, null, "focus", j.d(context, R$attr.couiColorFocusOutline));
        this.d = hVar;
        hVar.d();
        hVar.e();
    }

    @Override // l5.g
    public final void a(Context context) {
        this.d.d = j.d(context, R$attr.couiColorFocusOutline);
    }

    @Override // l5.g
    public final void b(boolean z10) {
        this.f6985i = z10;
    }

    @Override // l5.f
    public final void c(int i7, boolean z10, boolean z11, boolean z12) {
        this.f7001a.c(i7, z10, z11, z12);
        if (i7 == 16842908) {
            this.d.a(z11 ? 10000.0f : 0.0f, z12);
        }
    }

    @Override // l5.f
    public final void d(int i7) {
        h hVar = this.d;
        e eVar = this.f7001a;
        if (i7 == 16842910 && !eVar.g()) {
            hVar.a(0.0f, false);
        } else if (eVar.g() && i7 == 16842908) {
            hVar.a(eVar.h() ? 10000.0f : 0.0f, this.f6985i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i7;
        if (!this.f7001a.f6990f || (i7 = this.d.f6995c) == 0) {
            return;
        }
        Paint paint = this.f6979b;
        paint.setColor(i7);
        canvas.save();
        Path path = this.f6982f;
        if (path != null) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(this.f6982f, paint);
        } else {
            RectF rectF = this.f6981e;
            Path path2 = this.f6980c;
            if (rectF != null) {
                path2.reset();
                path2.addRoundRect(this.f6981e, this.f6983g, this.f6984h, Path.Direction.CCW);
                canvas.clipPath(path2, Region.Op.DIFFERENCE);
                canvas.drawPath(path2, paint);
            } else {
                Rect bounds = getBounds();
                float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
                path2.reset();
                path2.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
                canvas.clipPath(path2, Region.Op.DIFFERENCE);
                canvas.drawPath(path2, paint);
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // l5.g
    public final void reset() {
        this.d.a(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
