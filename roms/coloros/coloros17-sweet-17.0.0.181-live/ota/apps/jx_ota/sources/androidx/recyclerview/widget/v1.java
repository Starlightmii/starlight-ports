package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2235b;
    public OverScroller c;
    public Interpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2238g;

    public v1(RecyclerView recyclerView) {
        this.f2238g = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.d = interpolator;
        this.f2236e = false;
        this.f2237f = false;
        this.c = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final void a() {
        if (this.f2236e) {
            this.f2237f = true;
            return;
        }
        RecyclerView recyclerView = this.f2238g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.m(recyclerView, this);
    }

    public final void b(int i9, int i10, Interpolator interpolator, int i11) {
        RecyclerView recyclerView = this.f2238g;
        if (i11 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i9);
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
            this.c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f2235b = 0;
        this.f2234a = 0;
        recyclerView.setScrollState(2);
        this.c.startScroll(0, 0, i9, i10, i12);
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        RecyclerView recyclerView = this.f2238g;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.c.abortAnimation();
            return;
        }
        this.f2237f = false;
        this.f2236e = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i14 = currX - this.f2234a;
            int i15 = currY - this.f2235b;
            this.f2234a = currX;
            this.f2235b = currY;
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(i14, i15, iArr, null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                i14 -= iArr2[0];
                i15 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(i14, i15);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(i14, i15, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i16 = iArr4[0];
                int i17 = iArr4[1];
                int i18 = i14 - i16;
                int i19 = i15 - i17;
                s1 s1Var = recyclerView.mLayout.f2082e;
                if (s1Var != null && !s1Var.f() && s1Var.g()) {
                    int iB = recyclerView.mState.b();
                    if (iB == 0) {
                        s1Var.o();
                    } else if (s1Var.e() >= iB) {
                        s1Var.m(iB - 1);
                        s1Var.h(i16, i17);
                    } else {
                        s1Var.h(i16, i17);
                    }
                }
                i11 = i17;
                i12 = i16;
                i9 = i18;
                i10 = i19;
            } else {
                i9 = i14;
                i10 = i15;
                i11 = 0;
                i12 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i12, i11, i9, i10, null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i20 = i9 - iArr6[0];
            int i21 = i10 - iArr6[1];
            if (i12 != 0 || i11 != 0) {
                recyclerView.dispatchOnScrolled(i12, i11);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i20 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i21 != 0));
            s1 s1Var2 = recyclerView.mLayout.f2082e;
            if ((s1Var2 == null || !s1Var2.f()) && z10) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i20 < 0) {
                        i13 = -currVelocity;
                    } else {
                        i13 = i20 > 0 ? currVelocity : 0;
                    }
                    if (i21 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i21 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i13, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    z zVar = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = zVar.c;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    zVar.d = 0;
                }
            } else {
                a();
                b0 b0Var = recyclerView.mGapWorker;
                if (b0Var != null) {
                    b0Var.a(recyclerView, i12, i11);
                }
            }
        }
        s1 s1Var3 = recyclerView.mLayout.f2082e;
        if (s1Var3 != null && s1Var3.f()) {
            s1Var3.h(0, 0);
        }
        this.f2236e = false;
        if (!this.f2237f) {
            recyclerView.setScrollState(0);
            recyclerView.stopNestedScroll(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.m(recyclerView, this);
        }
    }
}
