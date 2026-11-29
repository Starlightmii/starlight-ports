package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f1937c = RecyclerView.sQuinticInterpolator;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1938e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ COUIRecyclerView f1939f;

    public h(COUIRecyclerView cOUIRecyclerView) {
        this.f1939f = cOUIRecyclerView;
    }

    public final void a() {
        if (this.d) {
            this.f1938e = true;
            return;
        }
        COUIRecyclerView cOUIRecyclerView = this.f1939f;
        cOUIRecyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        cOUIRecyclerView.postOnAnimation(this);
    }

    public final void b(int i7, int i10, Interpolator interpolator, int i11) {
        int iRound;
        COUIRecyclerView cOUIRecyclerView = this.f1939f;
        if (i11 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i7);
            int iAbs2 = Math.abs(i10);
            boolean z10 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0);
            int iSqrt2 = (int) Math.sqrt((i10 * i10) + (i7 * i7));
            int width = z10 ? cOUIRecyclerView.getWidth() : cOUIRecyclerView.getHeight();
            int i12 = width / 2;
            float f2 = width;
            float f10 = i12;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f10) + f10;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z10) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f2) + 1.0f) * 300.0f);
            }
            i11 = Math.min(iRound, 2000);
        }
        int i13 = i11;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.f1937c != interpolator) {
            this.f1937c = interpolator;
            if (cOUIRecyclerView.mOverScroller != null) {
                cOUIRecyclerView.mOverScroller.e(interpolator);
            }
        }
        this.f1936b = 0;
        this.f1935a = 0;
        cOUIRecyclerView.setScrollState(2);
        if (cOUIRecyclerView.mOverScroller != null) {
            cOUIRecyclerView.mOverScroller.startScroll(0, 0, i7, i10, i13);
        }
        a();
    }

    public final void c() {
        COUIRecyclerView cOUIRecyclerView = this.f1939f;
        cOUIRecyclerView.removeCallbacks(this);
        cOUIRecyclerView.p(cOUIRecyclerView.getContext());
        float f2 = 0.0f;
        cOUIRecyclerView.mAbortVelocityX = (cOUIRecyclerView.mOverScroller == null || cOUIRecyclerView.mOverScroller.b() == 0.0f) ? 0.0f : cOUIRecyclerView.mFlingVelocityX;
        if (cOUIRecyclerView.mOverScroller != null && cOUIRecyclerView.mOverScroller.g() != 0.0f) {
            f2 = cOUIRecyclerView.mFlingVelocityY;
        }
        cOUIRecyclerView.mAbortVelocityY = f2;
        if (cOUIRecyclerView.mOverScroller != null) {
            cOUIRecyclerView.mOverScroller.abortAnimation();
        }
        if (cOUIRecyclerView.mSpringOverScroller != null) {
            cOUIRecyclerView.mSpringOverScroller.abortAnimation();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        COUIRecyclerView cOUIRecyclerView = this.f1939f;
        if (cOUIRecyclerView.mLayout == null) {
            c();
            return;
        }
        this.f1938e = false;
        this.d = true;
        cOUIRecyclerView.consumePendingUpdateOperations();
        d5.c cVar = cOUIRecyclerView.mOverScroller;
        if (cVar != null && cVar.computeScrollOffset()) {
            int iC = cVar.c();
            int iJ = cVar.j();
            int i18 = iC - this.f1935a;
            int i19 = iJ - this.f1936b;
            this.f1935a = iC;
            this.f1936b = iJ;
            int i20 = i18;
            int[] iArr = cOUIRecyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (cOUIRecyclerView.dispatchNestedPreScroll(i20, i19, iArr, null, 1)) {
                int[] iArr2 = cOUIRecyclerView.mReusableIntPair;
                i20 -= iArr2[0];
                i7 = i19 - iArr2[1];
            } else {
                i7 = i19;
            }
            int i21 = i20;
            if (cOUIRecyclerView.mAdapter != null) {
                int[] iArr3 = cOUIRecyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                cOUIRecyclerView.scrollStep(i21, i7, iArr3);
                int[] iArr4 = cOUIRecyclerView.mReusableIntPair;
                int i22 = iArr4[0];
                int i23 = iArr4[1];
                i21 -= i22;
                i7 -= i23;
                o1 o1Var = cOUIRecyclerView.mLayout.f1845e;
                if (o1Var != null && !o1Var.f() && o1Var.g()) {
                    int iB = cOUIRecyclerView.mState.b();
                    if (iB == 0) {
                        o1Var.o();
                    } else if (o1Var.e() >= iB) {
                        o1Var.m(iB - 1);
                        o1Var.h(i22, i23);
                    } else {
                        o1Var.h(i22, i23);
                    }
                }
                i11 = i23;
                i10 = i22;
            } else {
                i10 = 0;
                i11 = 0;
            }
            if (!cOUIRecyclerView.mItemDecorations.isEmpty()) {
                cOUIRecyclerView.invalidate();
            }
            int[] iArr5 = cOUIRecyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            cOUIRecyclerView.dispatchNestedScroll(i10, i11, i21, i7, null, 1, iArr5);
            int i24 = i10;
            int i25 = i11;
            int[] iArr6 = cOUIRecyclerView.mReusableIntPair;
            int i26 = i21 - iArr6[0];
            int i27 = i7 - iArr6[1];
            if (i24 != 0 || i25 != 0) {
                cOUIRecyclerView.dispatchOnScrolled(i24, i25);
            }
            if (!cOUIRecyclerView.mSmoothScrollFlag || (i26 == 0 && i27 == 0)) {
                i12 = i26;
                i13 = i27;
            } else {
                cVar.abortAnimation();
                cOUIRecyclerView.mSmoothScrollFlag = false;
                i13 = 0;
                i12 = 0;
            }
            if (i13 == 0 || !cOUIRecyclerView.mOverScrollEnable) {
                i14 = i25;
                i15 = i13;
            } else {
                cOUIRecyclerView.mScrollType = 3;
                COUIRecyclerView.access$300(cOUIRecyclerView);
                i14 = i25;
                cOUIRecyclerView.overScrollBy(0, i13, 0, cOUIRecyclerView.getScrollY(), 0, 0, 0, cOUIRecyclerView.mOverflingDistance, false);
                i15 = i13;
                if (cOUIRecyclerView.mIsUseNativeOverScroll) {
                    if (cOUIRecyclerView.mSpringOverScroller != null) {
                        cOUIRecyclerView.mSpringOverScroller.k(cVar.g());
                        cOUIRecyclerView.mSpringOverScroller.notifyVerticalEdgeReached(i15, 0, cOUIRecyclerView.mOverflingDistance);
                    }
                } else if (cOUIRecyclerView.mOverScroller != null) {
                    cOUIRecyclerView.mOverScroller.notifyVerticalEdgeReached(i15, 0, cOUIRecyclerView.mOverflingDistance);
                }
            }
            if (i12 == 0 || !cOUIRecyclerView.mOverScrollEnable) {
                int i28 = i12;
                i16 = i15;
                i17 = i28;
            } else {
                cOUIRecyclerView.mScrollType = 3;
                COUIRecyclerView.access$300(cOUIRecyclerView);
                int i29 = i12;
                i16 = i15;
                i17 = i29;
                cOUIRecyclerView.overScrollBy(i17, 0, cOUIRecyclerView.getScrollX(), 0, 0, 0, cOUIRecyclerView.mOverflingDistance, 0, false);
                if (cOUIRecyclerView.mIsUseNativeOverScroll) {
                    if (cOUIRecyclerView.mSpringOverScroller != null) {
                        cOUIRecyclerView.mSpringOverScroller.f(cVar.b());
                        cOUIRecyclerView.mSpringOverScroller.notifyHorizontalEdgeReached(i17, 0, cOUIRecyclerView.mOverflingDistance);
                    }
                } else if (cOUIRecyclerView.mOverScroller != null) {
                    cOUIRecyclerView.mOverScroller.notifyHorizontalEdgeReached(i17, 0, cOUIRecyclerView.mOverflingDistance);
                }
            }
            if (!cOUIRecyclerView.awakenScrollBars()) {
                cOUIRecyclerView.invalidate();
            }
            boolean z10 = cVar.h() || (((cVar.c() == cVar.i()) || i17 != 0) && ((cVar.j() == cVar.d()) || i16 != 0));
            o1 o1Var2 = cOUIRecyclerView.mLayout.f1845e;
            if ((o1Var2 != null && o1Var2.f()) || !z10) {
                a();
                x xVar = cOUIRecyclerView.mGapWorker;
                if (xVar != null) {
                    xVar.a(cOUIRecyclerView, i24, i14);
                }
            } else if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                v vVar = cOUIRecyclerView.mPrefetchRegistry;
                int[] iArr7 = vVar.f2069c;
                if (iArr7 != null) {
                    Arrays.fill(iArr7, -1);
                }
                vVar.d = 0;
            }
        }
        o1 o1Var3 = cOUIRecyclerView.mLayout.f1845e;
        if (o1Var3 != null && o1Var3.f()) {
            o1Var3.h(0, 0);
        }
        this.d = false;
        if (this.f1938e) {
            cOUIRecyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = i0.o0.f6329a;
            cOUIRecyclerView.postOnAnimation(this);
        } else {
            if (cOUIRecyclerView.mScrollType == 3 && cOUIRecyclerView.mOverScrollEnable) {
                return;
            }
            cOUIRecyclerView.setScrollState(0);
            cOUIRecyclerView.stopNestedScroll(1);
        }
    }
}
