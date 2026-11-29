package e6;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f8679b;

    public l(d dVar) {
        this.f8678a = dVar;
    }

    public abstract void a(Canvas canvas, float f3);

    public abstract void b(Canvas canvas, Paint paint, float f3, float f10, int i9);

    public abstract void c(Canvas canvas, Paint paint);

    public abstract int d();

    public abstract int e();
}
