package s6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class e extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8983c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8985f;

    public e(h hVar) {
        super(hVar);
        this.f8983c = 1;
    }

    @Override // s6.l
    public final void a(Canvas canvas, float f2) {
        h hVar = (h) this.f9019a;
        float f10 = (hVar.f8999g / 2.0f) + hVar.f9000h;
        canvas.translate(f10, f10);
        canvas.rotate(-90.0f);
        float f11 = -f10;
        canvas.clipRect(f11, f11, f10, f10);
        this.f8983c = hVar.f9001i == 0 ? 1 : -1;
        int i7 = hVar.f8978a;
        this.d = i7 * f2;
        this.f8984e = hVar.f8979b * f2;
        this.f8985f = (hVar.f8999g - i7) / 2.0f;
        if ((this.f9020b.d() && hVar.f8981e == 2) || (this.f9020b.c() && hVar.f8982f == 1)) {
            this.f8985f = (((1.0f - f2) * hVar.f8978a) / 2.0f) + this.f8985f;
        } else if ((this.f9020b.d() && hVar.f8981e == 1) || (this.f9020b.c() && hVar.f8982f == 2)) {
            this.f8985f -= ((1.0f - f2) * hVar.f8978a) / 2.0f;
        }
    }

    @Override // s6.l
    public final void b(Canvas canvas, Paint paint, float f2, float f10, int i7) {
        if (f2 == f10) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i7);
        paint.setStrokeWidth(this.d);
        float f11 = this.f8983c;
        float f12 = f2 * 360.0f * f11;
        float f13 = (f10 >= f2 ? f10 - f2 : (1.0f + f10) - f2) * 360.0f * f11;
        float f14 = this.f8985f;
        float f15 = -f14;
        canvas.drawArc(new RectF(f15, f15, f14, f14), f12, f13, false, paint);
        if (this.f8984e <= 0.0f || Math.abs(f13) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        f(canvas, paint, this.d, this.f8984e, f12);
        f(canvas, paint, this.d, this.f8984e, f12 + f13);
    }

    @Override // s6.l
    public final void c(Canvas canvas, Paint paint) {
        int iC = pa.e.c(((h) this.f9019a).d, this.f9020b.j);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iC);
        paint.setStrokeWidth(this.d);
        float f2 = this.f8985f;
        float f10 = -f2;
        canvas.drawArc(new RectF(f10, f10, f2, f2), 0.0f, 360.0f, false, paint);
    }

    @Override // s6.l
    public final int d() {
        h hVar = (h) this.f9019a;
        return (hVar.f9000h * 2) + hVar.f8999g;
    }

    @Override // s6.l
    public final int e() {
        h hVar = (h) this.f9019a;
        return (hVar.f9000h * 2) + hVar.f8999g;
    }

    public final void f(Canvas canvas, Paint paint, float f2, float f10, float f11) {
        canvas.save();
        canvas.rotate(f11);
        float f12 = this.f8985f;
        float f13 = f2 / 2.0f;
        canvas.drawRoundRect(new RectF(f12 - f13, f10, f12 + f13, -f10), f10, f10, paint);
        canvas.restore();
    }
}
