package d5;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    void a(int i7);

    void abortAnimation();

    float b();

    int c();

    boolean computeScrollOffset();

    int d();

    void e(Interpolator interpolator);

    void f(float f2);

    void fling(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    float g();

    boolean h();

    int i();

    int j();

    void k(float f2);

    void notifyHorizontalEdgeReached(int i7, int i10, int i11);

    void notifyVerticalEdgeReached(int i7, int i10, int i11);

    void startScroll(int i7, int i10, int i11, int i12, int i13);
}
