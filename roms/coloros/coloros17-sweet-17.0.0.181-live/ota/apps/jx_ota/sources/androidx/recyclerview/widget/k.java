package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2143b;
    public Interpolator c = RecyclerView.sQuinticInterpolator;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2144e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ COUIRecyclerView f2145f;

    public k(COUIRecyclerView cOUIRecyclerView) {
        this.f2145f = cOUIRecyclerView;
    }

    public final void a() {
        if (this.d) {
            this.f2144e = true;
            return;
        }
        COUIRecyclerView cOUIRecyclerView = this.f2145f;
        cOUIRecyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.m(cOUIRecyclerView, this);
    }

    public final void b(int i9, int i10, Interpolator interpolator, int i11) {
        int iRound;
        COUIRecyclerView cOUIRecyclerView = this.f2145f;
        if (i11 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i9);
            int iAbs2 = Math.abs(i10);
            boolean z10 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0);
            int iSqrt2 = (int) Math.sqrt((i10 * i10) + (i9 * i9));
            int width = z10 ? cOUIRecyclerView.getWidth() : cOUIRecyclerView.getHeight();
            int i12 = width / 2;
            float f3 = width;
            float f10 = i12;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f3) - 0.5f) * 0.47123894f)) * f10) + f10;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z10) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f3) + 1.0f) * 300.0f);
            }
            i11 = Math.min(iRound, 2000);
        }
        int i13 = i11;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.c != interpolator) {
            this.c = interpolator;
            if (cOUIRecyclerView.mOverScroller != null) {
                cOUIRecyclerView.mOverScroller.d(interpolator);
            }
        }
        this.f2143b = 0;
        this.f2142a = 0;
        cOUIRecyclerView.setScrollState(2);
        if (cOUIRecyclerView.mOverScroller != null) {
            cOUIRecyclerView.mOverScroller.startScroll(0, 0, i9, i10, i13);
        }
        a();
    }

    public final void c() {
        COUIRecyclerView cOUIRecyclerView = this.f2145f;
        cOUIRecyclerView.removeCallbacks(this);
        cOUIRecyclerView.q(cOUIRecyclerView.getContext());
        float f3 = 0.0f;
        cOUIRecyclerView.mAbortVelocityX = (cOUIRecyclerView.mOverScroller == null || cOUIRecyclerView.mOverScroller.a() == 0.0f) ? 0.0f : cOUIRecyclerView.mFlingVelocityX;
        if (cOUIRecyclerView.mOverScroller != null && cOUIRecyclerView.mOverScroller.f() != 0.0f) {
            f3 = cOUIRecyclerView.mFlingVelocityY;
        }
        cOUIRecyclerView.mAbortVelocityY = f3;
        if (cOUIRecyclerView.mOverScroller != null) {
            cOUIRecyclerView.mOverScroller.abortAnimation();
        }
        if (cOUIRecyclerView.mSpringOverScroller != null) {
            cOUIRecyclerView.mSpringOverScroller.abortAnimation();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        COUIRecyclerView cOUIRecyclerView = this.f2145f;
        if (cOUIRecyclerView.mLayout == null) {
            c();
            return;
        }
        this.f2144e = false;
        this.d = true;
        cOUIRecyclerView.consumePendingUpdateOperations();
        k2.d dVar = cOUIRecyclerView.mOverScroller;
        if (dVar != null && dVar.computeScrollOffset()) {
            int iB = dVar.b();
            int i19 = dVar.i();
            int i20 = iB - this.f2142a;
            int i21 = i19 - this.f2143b;
            this.f2142a = iB;
            this.f2143b = i19;
            int[] iArr = cOUIRecyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (cOUIRecyclerView.dispatchNestedPreScroll(i20, i21, iArr, null, 1)) {
                int[] iArr2 = cOUIRecyclerView.mReusableIntPair;
                i20 -= iArr2[0];
                i21 -= iArr2[1];
            }
            if (cOUIRecyclerView.mAdapter != null) {
                int[] iArr3 = cOUIRecyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                cOUIRecyclerView.scrollStep(i20, i21, iArr3);
                int[] iArr4 = cOUIRecyclerView.mReusableIntPair;
                int i22 = iArr4[0];
                int i23 = iArr4[1];
                int i24 = i20 - i22;
                int i25 = i21 - i23;
                s1 s1Var = cOUIRecyclerView.mLayout.f2082e;
                if (s1Var != null && !s1Var.f() && s1Var.g()) {
                    int iB2 = cOUIRecyclerView.mState.b();
                    if (iB2 == 0) {
                        s1Var.o();
                    } else if (s1Var.e() >= iB2) {
                        s1Var.m(iB2 - 1);
                        s1Var.h(i22, i23);
                    } else {
                        s1Var.h(i22, i23);
                    }
                }
                i12 = i23;
                i11 = i22;
                i9 = i24;
                i10 = i25;
            } else {
                i9 = i20;
                i10 = i21;
                i11 = 0;
                i12 = 0;
            }
            if (!cOUIRecyclerView.mItemDecorations.isEmpty()) {
                cOUIRecyclerView.invalidate();
            }
            int[] iArr5 = cOUIRecyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            cOUIRecyclerView.dispatchNestedScroll(i11, i12, i9, i10, null, 1, iArr5);
            int[] iArr6 = cOUIRecyclerView.mReusableIntPair;
            int i26 = i9 - iArr6[0];
            int i27 = i10 - iArr6[1];
            if (i11 != 0 || i12 != 0) {
                cOUIRecyclerView.dispatchOnScrolled(i11, i12);
            }
            if (!cOUIRecyclerView.mSmoothScrollFlag || (i26 == 0 && i27 == 0)) {
                i13 = i26;
                i14 = i27;
            } else {
                dVar.abortAnimation();
                cOUIRecyclerView.mSmoothScrollFlag = false;
                i14 = 0;
                i13 = 0;
            }
            if (i14 == 0 || !cOUIRecyclerView.mOverScrollEnable) {
                i15 = i14;
                i16 = i13;
                i17 = i11;
                i18 = i12;
            } else {
                cOUIRecyclerView.mScrollType = 3;
                COUIRecyclerView.access$300(cOUIRecyclerView);
                i15 = i14;
                i16 = i13;
                i17 = i11;
                i18 = i12;
                cOUIRecyclerView.overScrollBy(0, i14, 0, cOUIRecyclerView.getScrollY(), 0, 0, 0, cOUIRecyclerView.mOverflingDistance, false);
                if (cOUIRecyclerView.mIsUseNativeOverScroll) {
                    if (cOUIRecyclerView.mSpringOverScroller != null) {
                        cOUIRecyclerView.mSpringOverScroller.j(dVar.f());
                        cOUIRecyclerView.mSpringOverScroller.notifyVerticalEdgeReached(i15, 0, cOUIRecyclerView.mOverflingDistance);
                    }
                } else if (cOUIRecyclerView.mOverScroller != null) {
                    cOUIRecyclerView.mOverScroller.notifyVerticalEdgeReached(i15, 0, cOUIRecyclerView.mOverflingDistance);
                }
            }
            if (i16 != 0 && cOUIRecyclerView.mOverScrollEnable) {
                cOUIRecyclerView.mScrollType = 3;
                COUIRecyclerView.access$300(cOUIRecyclerView);
                cOUIRecyclerView.overScrollBy(i16, 0, cOUIRecyclerView.getScrollX(), 0, 0, 0, cOUIRecyclerView.mOverflingDistance, 0, false);
                if (cOUIRecyclerView.mIsUseNativeOverScroll) {
                    if (cOUIRecyclerView.mSpringOverScroller != null) {
                        cOUIRecyclerView.mSpringOverScroller.e(dVar.a());
                        cOUIRecyclerView.mSpringOverScroller.notifyHorizontalEdgeReached(i16, 0, cOUIRecyclerView.mOverflingDistance);
                    }
                } else if (cOUIRecyclerView.mOverScroller != null) {
                    cOUIRecyclerView.mOverScroller.notifyHorizontalEdgeReached(i16, 0, cOUIRecyclerView.mOverflingDistance);
                }
            }
            if (!cOUIRecyclerView.awakenScrollBars()) {
                cOUIRecyclerView.invalidate();
            }
            boolean z10 = dVar.g() || (((dVar.b() == dVar.h()) || i16 != 0) && ((dVar.i() == dVar.c()) || i15 != 0));
            s1 s1Var2 = cOUIRecyclerView.mLayout.f2082e;
            if ((s1Var2 != null && s1Var2.f()) || !z10) {
                a();
                b0 b0Var = cOUIRecyclerView.mGapWorker;
                if (b0Var != null) {
                    b0Var.a(cOUIRecyclerView, i17, i18);
                }
            } else if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                z zVar = cOUIRecyclerView.mPrefetchRegistry;
                int[] iArr7 = zVar.c;
                if (iArr7 != null) {
                    Arrays.fill(iArr7, -1);
                }
                zVar.d = 0;
            }
        }
        s1 s1Var3 = cOUIRecyclerView.mLayout.f2082e;
        if (s1Var3 != null && s1Var3.f()) {
            s1Var3.h(0, 0);
        }
        this.d = false;
        if (this.f2144e) {
            cOUIRecyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.m(cOUIRecyclerView, this);
        } else {
            if (cOUIRecyclerView.mScrollType == 3 && cOUIRecyclerView.mOverScrollEnable) {
                return;
            }
            cOUIRecyclerView.setScrollState(0);
            cOUIRecyclerView.stopNestedScroll(1);
        }
    }
}
