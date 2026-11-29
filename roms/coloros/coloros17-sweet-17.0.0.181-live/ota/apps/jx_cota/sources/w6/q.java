package w6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class q extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f10122b;

    public q(s sVar) {
        this.f10122b = sVar;
    }

    @Override // w6.v
    public final void a(Matrix matrix, v6.a aVar, int i7, Canvas canvas) {
        s sVar = this.f10122b;
        float f2 = sVar.f10129f;
        float f10 = sVar.f10130g;
        RectF rectF = new RectF(sVar.f10126b, sVar.f10127c, sVar.d, sVar.f10128e);
        aVar.getClass();
        boolean z10 = f10 < 0.0f;
        Path path = aVar.f9855g;
        int[] iArr = v6.a.f9848k;
        if (z10) {
            iArr[0] = 0;
            iArr[1] = aVar.f9854f;
            iArr[2] = aVar.f9853e;
            iArr[3] = aVar.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f2, f10);
            path.close();
            float f11 = -i7;
            rectF.inset(f11, f11);
            iArr[0] = 0;
            iArr[1] = aVar.d;
            iArr[2] = aVar.f9853e;
            iArr[3] = aVar.f9854f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f12 = 1.0f - (i7 / fWidth);
        float[] fArr = v6.a.f9849l;
        fArr[1] = f12;
        fArr[2] = ((1.0f - f12) / 2.0f) + f12;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = aVar.f9851b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f9856h);
        }
        canvas.drawArc(rectF, f2, f10, true, paint);
        canvas.restore();
    }
}
