package m1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.x;
import h1.r;

/* JADX INFO: loaded from: classes.dex */
public final class h extends b {
    public final RectF C;
    public final f1.a D;
    public final float[] E;
    public final Path F;
    public final e G;
    public r H;
    public r I;

    public h(x xVar, e eVar) {
        super(xVar, eVar);
        this.C = new RectF();
        f1.a aVar = new f1.a(0);
        this.D = aVar;
        this.E = new float[8];
        this.F = new Path();
        this.G = eVar;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(eVar.f7128l);
    }

    @Override // m1.b, g1.f
    public final void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        RectF rectF2 = this.C;
        e eVar = this.G;
        rectF2.set(0.0f, 0.0f, eVar.j, eVar.f7127k);
        this.f7106n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // m1.b, j1.f
    public final void g(ColorFilter colorFilter, q8.b bVar) {
        super.g(colorFilter, bVar);
        if (colorFilter == a0.F) {
            this.H = new r(bVar, null);
        } else if (colorFilter == 1) {
            this.I = new r(bVar, null);
        }
    }

    @Override // m1.b
    public final void j(Canvas canvas, Matrix matrix, int i7) {
        e eVar = this.G;
        int iAlpha = Color.alpha(eVar.f7128l);
        if (iAlpha == 0) {
            return;
        }
        r rVar = this.I;
        Integer num = rVar == null ? null : (Integer) rVar.e();
        f1.a aVar = this.D;
        if (num != null) {
            aVar.setColor(num.intValue());
        } else {
            aVar.setColor(eVar.f7128l);
        }
        h1.d dVar = this.f7115w.j;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (dVar == null ? 100 : ((Integer) dVar.e()).intValue())) / 100.0f) * (i7 / 255.0f) * 255.0f);
        aVar.setAlpha(iIntValue);
        r rVar2 = this.H;
        if (rVar2 != null) {
            aVar.setColorFilter((ColorFilter) rVar2.e());
        }
        if (iIntValue > 0) {
            float[] fArr = this.E;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f2 = eVar.j;
            fArr[2] = f2;
            fArr[3] = 0.0f;
            fArr[4] = f2;
            float f10 = eVar.f7127k;
            fArr[5] = f10;
            fArr[6] = 0.0f;
            fArr[7] = f10;
            matrix.mapPoints(fArr);
            Path path = this.F;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, aVar);
        }
    }
}
