package k2;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public interface d {
    float a();

    void abortAnimation();

    int b();

    int c();

    boolean computeScrollOffset();

    void d(Interpolator interpolator);

    void e(float f3);

    float f();

    void fling(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    boolean g();

    int h();

    int i();

    void j(float f3);

    void notifyHorizontalEdgeReached(int i9, int i10, int i11);

    void notifyVerticalEdgeReached(int i9, int i10, int i11);

    void setFinalX(int i9);

    void startScroll(int i9, int i10, int i11, int i12, int i13);
}
