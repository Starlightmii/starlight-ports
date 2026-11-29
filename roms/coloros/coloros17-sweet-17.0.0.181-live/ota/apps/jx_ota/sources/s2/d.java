package s2;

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

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f12947b;
    public final Path c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f12948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f12949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12952i;

    public d(Context context) {
        super("COUIStrokeDrawable");
        Paint paint = new Paint(1);
        this.f12947b = paint;
        this.c = new Path();
        this.f12952i = true;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(context.getResources().getDimensionPixelOffset(R$dimen.default_focus_stroke_radius) * 2);
        h hVar = new h(this, null, "focus", a8.e.v(R$attr.couiColorFocusOutline, context));
        this.d = hVar;
        hVar.d();
        hVar.e();
    }

    @Override // s2.g
    public final void a(Context context) {
        this.d.d = a8.e.v(R$attr.couiColorFocusOutline, context);
    }

    @Override // s2.g
    public final void b(boolean z10) {
        this.f12952i = z10;
    }

    @Override // s2.f
    public final void c(int i9, boolean z10, boolean z11, boolean z12) {
        this.f12967a.c(i9, z10, z11, z12);
        if (i9 == 16842908) {
            this.d.a(z11 ? 10000.0f : 0.0f, z12);
        }
    }

    @Override // s2.f
    public final void d(int i9) {
        h hVar = this.d;
        e eVar = this.f12967a;
        if (i9 == 16842910 && !eVar.g()) {
            hVar.a(0.0f, false);
        } else if (eVar.g() && i9 == 16842908) {
            hVar.a(eVar.h() ? 10000.0f : 0.0f, this.f12952i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i9;
        if (!this.f12967a.f12956f || (i9 = this.d.c) == 0) {
            return;
        }
        Paint paint = this.f12947b;
        paint.setColor(i9);
        canvas.save();
        Path path = this.f12949f;
        if (path != null) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(this.f12949f, paint);
        } else {
            RectF rectF = this.f12948e;
            Path path2 = this.c;
            if (rectF != null) {
                path2.reset();
                path2.addRoundRect(this.f12948e, this.f12950g, this.f12951h, Path.Direction.CCW);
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

    @Override // s2.g
    public final void g() {
        this.d.a(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
