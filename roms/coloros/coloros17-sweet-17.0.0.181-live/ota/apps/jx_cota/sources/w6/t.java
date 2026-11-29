package w6;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class t extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10132c;

    @Override // w6.u
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f10133a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f10131b, this.f10132c);
        path.transform(matrix);
    }
}
