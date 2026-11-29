package i6;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class q extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f9852b;
    public final float c;
    public final float d;

    public q(s sVar, float f3, float f10) {
        this.f9852b = sVar;
        this.c = f3;
        this.d = f10;
    }

    @Override // i6.u
    public final void a(Matrix matrix, h6.a aVar, int i9, Canvas canvas) {
        s sVar = this.f9852b;
        float f3 = sVar.c;
        float f10 = this.d;
        float f11 = sVar.f9858b;
        float f12 = this.c;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f3 - f10, f11 - f12), 0.0f);
        Matrix matrix2 = new Matrix(matrix);
        matrix2.preTranslate(f12, f10);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i9;
        rectF.offset(0.0f, -i9);
        int[] iArr = h6.a.f9494i;
        iArr[0] = aVar.f9501f;
        iArr[1] = aVar.f9500e;
        iArr[2] = aVar.d;
        Paint paint = aVar.c;
        float f13 = rectF.left;
        paint.setShader(new LinearGradient(f13, rectF.top, f13, rectF.bottom, iArr, h6.a.f9495j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        s sVar = this.f9852b;
        return (float) Math.toDegrees(Math.atan((sVar.c - this.d) / (sVar.f9858b - this.c)));
    }
}
