package w6;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class r extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f10123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10124c;
    public final float d;

    public r(t tVar, float f2, float f10) {
        this.f10123b = tVar;
        this.f10124c = f2;
        this.d = f10;
    }

    @Override // w6.v
    public final void a(Matrix matrix, v6.a aVar, int i7, Canvas canvas) {
        t tVar = this.f10123b;
        float f2 = tVar.f10132c;
        float f10 = this.d;
        float f11 = tVar.f10131b;
        float f12 = this.f10124c;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f2 - f10, f11 - f12), 0.0f);
        Matrix matrix2 = new Matrix(matrix);
        matrix2.preTranslate(f12, f10);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i7;
        rectF.offset(0.0f, -i7);
        int[] iArr = v6.a.f9847i;
        iArr[0] = aVar.f9854f;
        iArr[1] = aVar.f9853e;
        iArr[2] = aVar.d;
        Paint paint = aVar.f9852c;
        float f13 = rectF.left;
        paint.setShader(new LinearGradient(f13, rectF.top, f13, rectF.bottom, iArr, v6.a.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        t tVar = this.f10123b;
        return (float) Math.toDegrees(Math.atan((tVar.f10132c - this.d) / (tVar.f10131b - this.f10124c)));
    }
}
