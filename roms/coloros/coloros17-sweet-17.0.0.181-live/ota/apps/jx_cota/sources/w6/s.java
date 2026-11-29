package w6;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class s extends u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f10125h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10127c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10130g;

    public s(float f2, float f10, float f11, float f12) {
        this.f10126b = f2;
        this.f10127c = f10;
        this.d = f11;
        this.f10128e = f12;
    }

    @Override // w6.u
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f10133a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f10125h;
        rectF.set(this.f10126b, this.f10127c, this.d, this.f10128e);
        path.arcTo(rectF, this.f10129f, this.f10130g, false);
        path.transform(matrix);
    }
}
