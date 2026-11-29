package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OverScroller f2036c;
    public Interpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2039g;

    public r1(RecyclerView recyclerView) {
        this.f2039g = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.d = interpolator;
        this.f2037e = false;
        this.f2038f = false;
        this.f2036c = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final void a() {
        if (this.f2037e) {
            this.f2038f = true;
            return;
        }
        RecyclerView recyclerView = this.f2039g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = i0.o0.f6329a;
        recyclerView.postOnAnimation(this);
    }

    public final void b(int i7, int i10, Interpolator interpolator, int i11) {
        RecyclerView recyclerView = this.f2039g;
        if (i11 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i7);
            int iAbs2 = Math.abs(i10);
            boolean z10 = iAbs > iAbs2;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            i11 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i12 = i11;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.d != interpolator) {
            this.d = interpolator;
            this.f2036c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f2035b = 0;
        this.f2034a = 0;
        recyclerView.setScrollState(2);
        this.f2036c.startScroll(0, 0, i7, i10, i12);
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7;
        int i10;
        int i11;
        int i12;
        RecyclerView recyclerView = this.f2039g;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.f2036c.abortAnimation();
            return;
        }
        this.f2038f = false;
        this.f2037e = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.f2036c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i13 = currX - this.f2034a;
            int i14 = currY - this.f2035b;
            this.f2034a = currX;
            this.f2035b = currY;
            int i15 = i13;
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(i15, i14, iArr, null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                i15 -= iArr2[0];
                i7 = i14 - iArr2[1];
            } else {
                i7 = i14;
            }
            int i16 = i15;
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(i16, i7);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(i16, i7, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i17 = iArr4[0];
                int i18 = iArr4[1];
                i16 -= i17;
                i7 -= i18;
                o1 o1Var = recyclerView.mLayout.f1845e;
                if (o1Var != null && !o1Var.f() && o1Var.g()) {
                    int iB = recyclerView.mState.b();
                    if (iB == 0) {
                        o1Var.o();
                    } else if (o1Var.e() >= iB) {
                        o1Var.m(iB - 1);
                        o1Var.h(i17, i18);
                    } else {
                        o1Var.h(i17, i18);
                    }
                }
                i11 = i18;
                i10 = i17;
            } else {
                i10 = 0;
                i11 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i10, i11, i16, i7, null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i19 = i16 - iArr6[0];
            int i20 = i7 - iArr6[1];
            if (i10 != 0 || i11 != 0) {
                recyclerView.dispatchOnScrolled(i10, i11);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
            o1 o1Var2 = recyclerView.mLayout.f1845e;
            if ((o1Var2 == null || !o1Var2.f()) && z10) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i19 < 0) {
                        i12 = -currVelocity;
                    } else {
                        i12 = i19 > 0 ? currVelocity : 0;
                    }
                    if (i20 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i20 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i12, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    v vVar = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = vVar.f2069c;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    vVar.d = 0;
                }
            } else {
                a();
                x xVar = recyclerView.mGapWorker;
                if (xVar != null) {
                    xVar.a(recyclerView, i10, i11);
                }
            }
        }
        o1 o1Var3 = recyclerView.mLayout.f1845e;
        if (o1Var3 != null && o1Var3.f()) {
            o1Var3.h(0, 0);
        }
        this.f2037e = false;
        if (!this.f2038f) {
            recyclerView.setScrollState(0);
            recyclerView.stopNestedScroll(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = i0.o0.f6329a;
            recyclerView.postOnAnimation(this);
        }
    }
}
