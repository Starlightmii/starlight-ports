package s6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class n extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9023c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9024e;

    public n(r rVar) {
        super(rVar);
        this.f9023c = 300.0f;
    }

    @Override // s6.l
    public final void a(Canvas canvas, float f2) {
        Rect clipBounds = canvas.getClipBounds();
        this.f9023c = clipBounds.width();
        r rVar = (r) this.f9019a;
        float f10 = rVar.f8978a;
        canvas.translate((clipBounds.width() / 2.0f) + clipBounds.left, Math.max(0.0f, (clipBounds.height() - rVar.f8978a) / 2.0f) + (clipBounds.height() / 2.0f) + clipBounds.top);
        if (rVar.f9043i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f9020b.d() && rVar.f8981e == 1) || (this.f9020b.c() && rVar.f8982f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f9020b.d() || this.f9020b.c()) {
            canvas.translate(0.0f, ((f2 - 1.0f) * rVar.f8978a) / 2.0f);
        }
        float f11 = this.f9023c;
        canvas.clipRect((-f11) / 2.0f, (-f10) / 2.0f, f11 / 2.0f, f10 / 2.0f);
        this.d = rVar.f8978a * f2;
        this.f9024e = rVar.f8979b * f2;
    }

    @Override // s6.l
    public final void b(Canvas canvas, Paint paint, float f2, float f10, int i7) {
        if (f2 == f10) {
            return;
        }
        float f11 = this.f9023c;
        float f12 = (-f11) / 2.0f;
        float f13 = this.f9024e * 2.0f;
        float f14 = f11 - f13;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i7);
        float f15 = this.d;
        RectF rectF = new RectF((f2 * f14) + f12, (-f15) / 2.0f, (f14 * f10) + f12 + f13, f15 / 2.0f);
        float f16 = this.f9024e;
        canvas.drawRoundRect(rectF, f16, f16, paint);
    }

    @Override // s6.l
    public final void c(Canvas canvas, Paint paint) {
        int iC = pa.e.c(((r) this.f9019a).d, this.f9020b.j);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iC);
        float f2 = this.f9023c;
        float f10 = this.d;
        RectF rectF = new RectF((-f2) / 2.0f, (-f10) / 2.0f, f2 / 2.0f, f10 / 2.0f);
        float f11 = this.f9024e;
        canvas.drawRoundRect(rectF, f11, f11, paint);
    }

    @Override // s6.l
    public final int d() {
        return ((r) this.f9019a).f8978a;
    }

    @Override // s6.l
    public final int e() {
        return -1;
    }
}
