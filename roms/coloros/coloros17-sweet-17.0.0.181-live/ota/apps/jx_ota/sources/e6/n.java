package e6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class n extends l {
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8682e;

    public n(r rVar) {
        super(rVar);
        this.c = 300.0f;
    }

    @Override // e6.l
    public final void a(Canvas canvas, float f3) {
        Rect clipBounds = canvas.getClipBounds();
        this.c = clipBounds.width();
        d dVar = this.f8678a;
        float f10 = ((r) dVar).f8638a;
        canvas.translate((clipBounds.width() / 2.0f) + clipBounds.left, Math.max(0.0f, (clipBounds.height() - ((r) dVar).f8638a) / 2.0f) + (clipBounds.height() / 2.0f) + clipBounds.top);
        if (((r) dVar).f8703i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f8679b.d() && ((r) dVar).f8640e == 1) || (this.f8679b.c() && ((r) dVar).f8641f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f8679b.d() || this.f8679b.c()) {
            canvas.translate(0.0f, ((f3 - 1.0f) * ((r) dVar).f8638a) / 2.0f);
        }
        float f11 = this.c;
        canvas.clipRect((-f11) / 2.0f, (-f10) / 2.0f, f11 / 2.0f, f10 / 2.0f);
        this.d = ((r) dVar).f8638a * f3;
        this.f8682e = ((r) dVar).f8639b * f3;
    }

    @Override // e6.l
    public final void b(Canvas canvas, Paint paint, float f3, float f10, int i9) {
        if (f3 == f10) {
            return;
        }
        float f11 = this.c;
        float f12 = (-f11) / 2.0f;
        float f13 = this.f8682e * 2.0f;
        float f14 = f11 - f13;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i9);
        float f15 = this.d;
        RectF rectF = new RectF((f3 * f14) + f12, (-f15) / 2.0f, (f14 * f10) + f12 + f13, f15 / 2.0f);
        float f16 = this.f8682e;
        canvas.drawRoundRect(rectF, f16, f16, paint);
    }

    @Override // e6.l
    public final void c(Canvas canvas, Paint paint) {
        int iG = e9.a.g(((r) this.f8678a).d, this.f8679b.f8677j);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iG);
        float f3 = this.c;
        float f10 = this.d;
        RectF rectF = new RectF((-f3) / 2.0f, (-f10) / 2.0f, f3 / 2.0f, f10 / 2.0f);
        float f11 = this.f8682e;
        canvas.drawRoundRect(rectF, f11, f11, paint);
    }

    @Override // e6.l
    public final int d() {
        return ((r) this.f8678a).f8638a;
    }

    @Override // e6.l
    public final int e() {
        return -1;
    }
}
