package e6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class e extends l {
    public int c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8643f;

    public e(h hVar) {
        super(hVar);
        this.c = 1;
    }

    @Override // e6.l
    public final void a(Canvas canvas, float f3) {
        d dVar = this.f8678a;
        float f10 = (((h) dVar).f8658g / 2.0f) + ((h) dVar).f8659h;
        canvas.translate(f10, f10);
        canvas.rotate(-90.0f);
        float f11 = -f10;
        canvas.clipRect(f11, f11, f10, f10);
        this.c = ((h) dVar).f8660i == 0 ? 1 : -1;
        this.d = ((h) dVar).f8638a * f3;
        this.f8642e = ((h) dVar).f8639b * f3;
        this.f8643f = (((h) dVar).f8658g - ((h) dVar).f8638a) / 2.0f;
        if ((this.f8679b.d() && ((h) dVar).f8640e == 2) || (this.f8679b.c() && ((h) dVar).f8641f == 1)) {
            this.f8643f = (((1.0f - f3) * ((h) dVar).f8638a) / 2.0f) + this.f8643f;
        } else if ((this.f8679b.d() && ((h) dVar).f8640e == 1) || (this.f8679b.c() && ((h) dVar).f8641f == 2)) {
            this.f8643f -= ((1.0f - f3) * ((h) dVar).f8638a) / 2.0f;
        }
    }

    @Override // e6.l
    public final void b(Canvas canvas, Paint paint, float f3, float f10, int i9) {
        if (f3 == f10) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i9);
        paint.setStrokeWidth(this.d);
        float f11 = this.c;
        float f12 = f3 * 360.0f * f11;
        float f13 = (f10 >= f3 ? f10 - f3 : (1.0f + f10) - f3) * 360.0f * f11;
        float f14 = this.f8643f;
        float f15 = -f14;
        canvas.drawArc(new RectF(f15, f15, f14, f14), f12, f13, false, paint);
        if (this.f8642e <= 0.0f || Math.abs(f13) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        f(canvas, paint, this.d, this.f8642e, f12);
        f(canvas, paint, this.d, this.f8642e, f12 + f13);
    }

    @Override // e6.l
    public final void c(Canvas canvas, Paint paint) {
        int iG = e9.a.g(((h) this.f8678a).d, this.f8679b.f8677j);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iG);
        paint.setStrokeWidth(this.d);
        float f3 = this.f8643f;
        canvas.drawArc(new RectF(-f3, -f3, f3, f3), 0.0f, 360.0f, false, paint);
    }

    @Override // e6.l
    public final int d() {
        h hVar = (h) this.f8678a;
        return (hVar.f8659h * 2) + hVar.f8658g;
    }

    @Override // e6.l
    public final int e() {
        h hVar = (h) this.f8678a;
        return (hVar.f8659h * 2) + hVar.f8658g;
    }

    public final void f(Canvas canvas, Paint paint, float f3, float f10, float f11) {
        canvas.save();
        canvas.rotate(f11);
        float f12 = this.f8643f;
        float f13 = f3 / 2.0f;
        canvas.drawRoundRect(new RectF(f12 - f13, f10, f12 + f13, -f10), f10, f10, paint);
        canvas.restore();
    }
}
