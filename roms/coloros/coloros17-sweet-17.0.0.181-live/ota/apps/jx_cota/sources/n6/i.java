package n6;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class i implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f7271a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f7272b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f7273c = new Matrix();
    public final /* synthetic */ o d;

    public i(o oVar) {
        this.d = oVar;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f2, Object obj, Object obj2) {
        this.d.f7302p = f2;
        float[] fArr = this.f7271a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f7272b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i7 = 0; i7 < 9; i7++) {
            float f10 = fArr2[i7];
            float f11 = fArr[i7];
            fArr2[i7] = okio.a.c(f10, f11, f2, f11);
        }
        Matrix matrix = this.f7273c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
