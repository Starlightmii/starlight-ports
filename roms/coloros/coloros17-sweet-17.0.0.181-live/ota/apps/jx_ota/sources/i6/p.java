package i6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class p extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f9851b;

    public p(r rVar) {
        this.f9851b = rVar;
    }

    @Override // i6.u
    public final void a(Matrix matrix, h6.a aVar, int i9, Canvas canvas) {
        r rVar = this.f9851b;
        float f3 = rVar.f9856f;
        float f10 = rVar.f9857g;
        RectF rectF = new RectF(rVar.f9854b, rVar.c, rVar.d, rVar.f9855e);
        aVar.getClass();
        boolean z10 = f10 < 0.0f;
        Path path = aVar.f9502g;
        int[] iArr = h6.a.f9496k;
        if (z10) {
            iArr[0] = 0;
            iArr[1] = aVar.f9501f;
            iArr[2] = aVar.f9500e;
            iArr[3] = aVar.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f3, f10);
            path.close();
            float f11 = -i9;
            rectF.inset(f11, f11);
            iArr[0] = 0;
            iArr[1] = aVar.d;
            iArr[2] = aVar.f9500e;
            iArr[3] = aVar.f9501f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f12 = 1.0f - (i9 / fWidth);
        float[] fArr = h6.a.f9497l;
        fArr[1] = f12;
        fArr[2] = ((1.0f - f12) / 2.0f) + f12;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = aVar.f9499b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f9503h);
        }
        canvas.drawArc(rectF, f3, f10, true, paint);
        canvas.restore();
    }
}
