package i6;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class s extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9858b;
    public float c;

    @Override // i6.t
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f9859a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f9858b, this.c);
        path.transform(matrix);
    }
}
