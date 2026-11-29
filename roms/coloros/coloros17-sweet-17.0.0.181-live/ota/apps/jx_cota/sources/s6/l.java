package s6;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f9019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f9020b;

    public l(d dVar) {
        this.f9019a = dVar;
    }

    public abstract void a(Canvas canvas, float f2);

    public abstract void b(Canvas canvas, Paint paint, float f2, float f10, int i7);

    public abstract void c(Canvas canvas, Paint paint);

    public abstract int d();

    public abstract int e();
}
