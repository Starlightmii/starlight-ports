package com.oplus.systemui.plugins.r8;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.i4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0252i4 {
    float a();

    void abortAnimation();

    int b();

    int c();

    boolean computeScrollOffset();

    void d(Interpolator interpolator);

    void e(float f);

    float f();

    void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    boolean g();

    int h();

    int i();

    void j(float f);

    void notifyHorizontalEdgeReached(int i, int i2, int i3);

    void notifyVerticalEdgeReached(int i, int i2, int i3);

    void setFinalX(int i);

    void startScroll(int i, int i2, int i3, int i4, int i5);
}
