package z5;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class j implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f13746a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f13747b = new float[9];
    public final Matrix c = new Matrix();
    public final /* synthetic */ o d;

    public j(o oVar) {
        this.d = oVar;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f3, Object obj, Object obj2) {
        this.d.f13772p = f3;
        float[] fArr = this.f13746a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f13747b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i9 = 0; i9 < 9; i9++) {
            float f10 = fArr2[i9];
            float f11 = fArr[i9];
            fArr2[i9] = androidx.view.e.a(f10, f11, f3, f11);
        }
        Matrix matrix = this.c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
