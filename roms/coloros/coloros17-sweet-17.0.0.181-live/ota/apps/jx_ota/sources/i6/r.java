package i6;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f9853h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9854b;
    public final float c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9857g;

    public r(float f3, float f10, float f11, float f12) {
        this.f9854b = f3;
        this.c = f10;
        this.d = f11;
        this.f9855e = f12;
    }

    @Override // i6.t
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f9859a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f9853h;
        rectF.set(this.f9854b, this.c, this.d, this.f9855e);
        path.arcTo(rectF, this.f9856f, this.f9857g, false);
        path.transform(matrix);
    }
}
